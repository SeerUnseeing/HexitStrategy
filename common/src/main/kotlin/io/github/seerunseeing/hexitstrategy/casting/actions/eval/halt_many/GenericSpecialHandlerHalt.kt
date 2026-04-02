package io.github.seerunseeing.hexitstrategy.casting.actions.eval.halt_many

import at.petrak.hexcasting.api.casting.castables.Action
import at.petrak.hexcasting.api.casting.castables.SpecialHandler
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.eval.OperationResult
import at.petrak.hexcasting.api.casting.eval.vm.CastingImage
import at.petrak.hexcasting.api.casting.eval.vm.ContinuationFrame
import at.petrak.hexcasting.api.casting.eval.vm.FrameFinishEval
import at.petrak.hexcasting.api.casting.eval.vm.SpellContinuation
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.math.HexAngle
import at.petrak.hexcasting.api.casting.math.HexPattern
import at.petrak.hexcasting.api.HexAPI
import at.petrak.hexcasting.api.utils.asTranslatedComponent
import at.petrak.hexcasting.api.utils.lightPurple
import at.petrak.hexcasting.common.lib.hex.HexEvalSounds
import io.github.seerunseeing.hexitstrategy.Hexitstrategy
import io.github.seerunseeing.hexitstrategy.casting.mishaps.MishapHaltTooDeep
import it.unimi.dsi.fastutil.booleans.BooleanArrayList
import it.unimi.dsi.fastutil.booleans.BooleanList
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceKey

interface HaltBehavior {
    val prefix : List<HexAngle>
    val suffix : List<HexAngle>
    val key: Lazy<ResourceKey<SpecialHandler.Factory<*>>>

    fun processRemovedBlock(
        included: ArrayDeque<ContinuationFrame>,
        toRemove:ArrayList<ContinuationFrame>,
        atTop:Boolean,
        stack: List<Iota>
    ) : Pair<ArrayDeque<ContinuationFrame>,List<Iota>>
}

class GenericSpecialHandlerHalt(private val mask: BooleanList, private val behavior: HaltBehavior) : SpecialHandler {

    class InnerAction(private val mask:BooleanList, private val behavior: HaltBehavior) : Action {

        override fun operate(
            env: CastingEnvironment,
            image: CastingImage,
            continuation: SpellContinuation
        ): OperationResult {
                var retainedFrames = ArrayDeque<ContinuationFrame>()

                // Grab all the frames we're going to retain
                var newCont = continuation
                var blockNumber = 0
                var atTop = true
                var stack = image.stack
                while (blockNumber < mask.size) {
                    Hexitstrategy.LOGGER.info("$blockNumber | $newCont")
                    if (newCont is SpellContinuation.Done) throw MishapHaltTooDeep(mask.size,blockNumber)
                    if (mask.getBoolean(blockNumber)) {
                        atTop = false
                        while (newCont is SpellContinuation.NotDone) {
                            retainedFrames.add(newCont.frame)
                            val to_break = newCont.frame is FrameFinishEval;
                            newCont = newCont.next
                            if (to_break) break
                        }
                    }
                    else {
                        val blockFrames = ArrayList<ContinuationFrame>()
                        while (newCont is SpellContinuation.NotDone) {
                            blockFrames.add(newCont.frame)
                            val to_break = newCont.frame is FrameFinishEval;
                            newCont = newCont.next
                            if (to_break) break
                        }
                        val result = behavior.processRemovedBlock(retainedFrames,blockFrames,atTop,stack)
                        retainedFrames = result.first
                        stack = result.second
                    }
                    blockNumber++
                }

                // Build the continuation stack back up
                var cont : SpellContinuation = SpellContinuation.Done
                while (retainedFrames.isNotEmpty()) cont = cont.pushFrame(retainedFrames.removeLast())

                return OperationResult(image.withUsedOp().copy(stack = stack),listOf(),cont,HexEvalSounds.SPELL)
            }
        }

    override fun act(): Action {return InnerAction(mask,behavior)}
    override fun getName(): Component {
        val fingerprint = mask.map { if (it) '-' else '^' }.joinToString("")
        return HexAPI.instance().getSpecialHandlerI18nKey(behavior.key.value)
            .asTranslatedComponent(fingerprint)
            .lightPurple
    }

    class Factory(private val behavior: HaltBehavior) : SpecialHandler.Factory<GenericSpecialHandlerHalt>{
        override fun tryMatch(pattern: HexPattern?, env: CastingEnvironment?): GenericSpecialHandlerHalt? {
            // Make sure it's big enough
            // The +1 is because we require at least one drop/keep element
            if (pattern == null) return null
            if (pattern.angles.size < behavior.prefix.size + behavior.suffix.size + 1) return null

            // Validate prefixes and suffixes
            val patternPrefix = pattern.angles.subList(0, behavior.prefix.size)
            val patternSuffix = pattern.angles.subList(pattern.angles.size-behavior.suffix.size,pattern.angles.size)
            if(patternPrefix != behavior.prefix || patternSuffix != behavior.suffix) return null

            //Validate and construct the mask
            val mask = BooleanArrayList()
            val comparisonDir = behavior.prefix.fold(pattern.startDir) {acc, a -> acc.rotatedBy(a)}
            val directions = pattern.directions().subList(behavior.prefix.size+1,pattern.angles.size-behavior.suffix.size+1)
            var i = 0
            while (i < directions.size) {
                val angle = directions[i].angleFrom(comparisonDir)
                if (angle == HexAngle.FORWARD) {
                    mask.add(true)
                    i++
                    continue
                }
                //We can't possibly complete the pattern if we run out of angles here
                if (i >= directions.size-1) return null
                val angle2 = directions[i+1].angleFrom(comparisonDir)
                if(angle == HexAngle.LEFT && angle2 == HexAngle.RIGHT) {
                    mask.add(false)
                    i+=2
                    continue
                }
                else if(angle == HexAngle.RIGHT_BACK && angle2 == HexAngle.BACK) {
                    i+=2
                    break
                }
                else {
                    return null
                }
            }
            // We just need to make sure the tail is long enough to get back.
            val angles = pattern.angles.subList(behavior.prefix.size + i,pattern.angles.size-behavior.suffix.size)
            return if (angles.size == mask.size - 1 && angles.all { x -> x == HexAngle.FORWARD }) GenericSpecialHandlerHalt(mask,behavior) //we need exactly N-1 forwards
            else null
        }
    }
}
package io.github.seerunseeing.hexitstrategy.casting.actions

import at.petrak.hexcasting.api.casting.castables.Action
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.eval.OperationResult
import at.petrak.hexcasting.api.casting.eval.sideeffects.OperatorSideEffect
import at.petrak.hexcasting.api.casting.eval.vm.CastingImage
import at.petrak.hexcasting.api.casting.eval.vm.SpellContinuation
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.mishaps.MishapNotEnoughArgs
import at.petrak.hexcasting.api.casting.mishaps.MishapNotEnoughMedia
import at.petrak.hexcasting.common.lib.hex.HexEvalSounds
import io.github.seerunseeing.hexitstrategy.Hexitstrategy
import io.github.seerunseeing.hexitstrategy.casting.ContinuationBlock
import io.github.seerunseeing.hexitstrategy.casting.HexitStrategyUtil
import io.github.seerunseeing.hexitstrategy.casting.mishaps.MishapHaltTooDeep

interface MetaAction : Action {
    val mediaCost: Long get() = 0
    val stackArgc: Int
    val blockArgc: Int
    fun execute(stack:List<Iota>,blocks: List<ContinuationBlock>, env: CastingEnvironment) : MetaActionResult
    override fun operate(
        env: CastingEnvironment,
        image: CastingImage,
        continuation: SpellContinuation
    ): OperationResult {
        val stack = image.stack.toMutableList()
        if (stack.size < stackArgc) throw MishapNotEnoughArgs(stackArgc,stack.size)
        val stackArgs = stack.takeLast(stackArgc)
        val blockArgs = ArrayList<ContinuationBlock>()
        var cont = continuation
        Hexitstrategy.LOGGER.info("Starting stack: ${HexitStrategyUtil.displayStack(cont)}")
        for (i in 0..<blockArgc) {
            val block = HexitStrategyUtil.readBlock(cont)
            if (block.first.empty()) throw MishapHaltTooDeep(blockArgc,i)
            blockArgs.add(block.first)
            cont = block.second
        }

        val action = execute(stackArgs,blockArgs,env)
        if (env.extractMedia(mediaCost,true)>0) throw MishapNotEnoughMedia(this.mediaCost)

        for (i in action.outputBlocks.asReversed()) cont = i.extend(cont)
        Hexitstrategy.LOGGER.info("Ending stack: ${HexitStrategyUtil.displayStack(cont)}")

        return OperationResult(image.withUsedOps(action.opCount).copy(stack = stack.dropLast(stackArgc).plus(action.outputValues)),
                               listOf(OperatorSideEffect.ConsumeMedia(mediaCost)),
                               cont,
                               HexEvalSounds.SPELL)
    }
    data class MetaActionResult(val outputValues : List<Iota>, val outputBlocks: List<ContinuationBlock>,val opCount: Long = 1)
}
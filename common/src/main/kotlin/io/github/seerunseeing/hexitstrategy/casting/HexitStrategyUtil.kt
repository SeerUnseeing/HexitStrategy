package io.github.seerunseeing.hexitstrategy.casting

import at.petrak.hexcasting.api.casting.eval.vm.ContinuationFrame
import at.petrak.hexcasting.api.casting.eval.vm.FrameFinishEval
import at.petrak.hexcasting.api.casting.eval.vm.FrameForEach
import at.petrak.hexcasting.api.casting.eval.vm.SpellContinuation
import at.petrak.hexcasting.api.utils.isOfTag
import at.petrak.hexcasting.common.lib.HexRegistries
import at.petrak.hexcasting.xplat.IXplatAbstractions
import io.github.seerunseeing.hexitstrategy.Hexitstrategy
import io.github.seerunseeing.hexitstrategy.casting.eval.vm.FrameValue
import io.github.seerunseeing.hexitstrategy.registry.HexitStrategyTags
import java.util.function.Supplier

object HexitStrategyUtil {
    fun readBlock(cont: SpellContinuation) : Pair<ContinuationBlock,SpellContinuation> {
        var newCont = cont
        var terminated: ContinuationFrame? = null
        val blockFrames = ArrayList<ContinuationFrame>()
        while (newCont is SpellContinuation.NotDone) {
            val frame = newCont.frame
            newCont = newCont.next
            if (!isOfTag(IXplatAbstractions.INSTANCE.continuationTypeRegistry,
                    IXplatAbstractions.INSTANCE.continuationTypeRegistry.getKey(frame.type)!!,
                HexitStrategyTags.Frames.NON_HALT_FRAME)) {terminated = frame;break}
            blockFrames.add(frame)
        }
        val out = ContinuationBlock(blockFrames,terminated)
        Hexitstrategy.LOGGER.info("Block: $out")
        return out to newCont
    }
    fun displayStack(cont:SpellContinuation) : String {
        var newCont = cont
        val out = StringBuilder()
        while (newCont is SpellContinuation.NotDone) {
            val frame = newCont.frame
            newCont = newCont.next
            out.append(frame.javaClass.simpleName.removePrefix("Frame"))
            if (newCont is SpellContinuation.NotDone)out.append('|')
        }
        return out.toString()
    }
}
//dup, +Y, Project, sub
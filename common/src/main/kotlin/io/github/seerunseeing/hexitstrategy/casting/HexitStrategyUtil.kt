package io.github.seerunseeing.hexitstrategy.casting

import at.petrak.hexcasting.api.casting.eval.vm.ContinuationFrame
import at.petrak.hexcasting.api.casting.eval.vm.FrameFinishEval
import at.petrak.hexcasting.api.casting.eval.vm.SpellContinuation
import at.petrak.hexcasting.api.utils.isOfTag
import at.petrak.hexcasting.common.lib.HexRegistries

object HexitStrategyUtil {
    fun readBlock(cont: SpellContinuation) : Pair<ContinuationBlock,SpellContinuation> {
        var newCont = cont
        var terminated: ContinuationFrame? = null
        val blockFrames = ArrayList<ContinuationFrame>()
        while (newCont is SpellContinuation.NotDone) {
            val frame = newCont.frame
            newCont = newCont.next
            //TODO: Convert this into a tag lookup
            if (frame is FrameFinishEval) {terminated = frame;break}
            blockFrames.add(frame)
        }
        return ContinuationBlock(blockFrames,terminated) to newCont
    }
}
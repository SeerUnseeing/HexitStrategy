package io.github.seerunseeing.hexitstrategy.casting.actions.eval

import at.petrak.hexcasting.api.casting.castables.Action
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.eval.OperationResult
import at.petrak.hexcasting.api.casting.eval.vm.CastingImage
import at.petrak.hexcasting.api.casting.eval.vm.ContinuationFrame
import at.petrak.hexcasting.api.casting.eval.vm.FrameFinishEval
import at.petrak.hexcasting.api.casting.eval.vm.SpellContinuation
import at.petrak.hexcasting.common.lib.hex.HexEvalSounds

object OpReverseHalt : Action {
    override fun operate(
        env: CastingEnvironment,
        image: CastingImage,
        continuation: SpellContinuation
    ): OperationResult {
        val currentBlockFrames = ArrayDeque<ContinuationFrame>();
        // Grab all the frames we're going to retain
        var newCont = continuation;
        while (newCont is SpellContinuation.NotDone) {
            currentBlockFrames.addFirst(newCont.frame);
            if (newCont.frame is FrameFinishEval ) {break;}
            newCont = newCont.next
        }
        // Build the continuation stack back up
        var cont : SpellContinuation = SpellContinuation.Done;
        for(i in currentBlockFrames) {
            cont = cont.pushFrame(i);
        }

        val image2 = image.withUsedOp();
        return OperationResult(image2,listOf(),cont,HexEvalSounds.SPELL)
    }
}
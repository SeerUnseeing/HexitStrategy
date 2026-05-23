package io.github.seerunseeing.hexitstrategy.casting

import at.petrak.hexcasting.api.casting.eval.vm.ContinuationFrame
import at.petrak.hexcasting.api.casting.eval.vm.FrameEvaluate
import at.petrak.hexcasting.api.casting.eval.vm.FrameFinishEval
import at.petrak.hexcasting.api.casting.eval.vm.SpellContinuation
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.utils.isOfTag
import at.petrak.hexcasting.xplat.IXplatAbstractions
import io.github.seerunseeing.hexitstrategy.casting.eval.vm.FrameHalt
import io.github.seerunseeing.hexitstrategy.casting.eval.vm.FrameValue
import io.github.seerunseeing.hexitstrategy.registry.HexitStrategyTags

class ContinuationBlock(private val _frames:ArrayList<ContinuationFrame>, private val terminator:ContinuationFrame?) {
    fun empty() = this._frames.isEmpty() && this.terminator == null
    val frames = this._frames
    val terminatorFrame = this.terminator
    fun extend(base:SpellContinuation) : SpellContinuation {
        var cont = base
        //We omit a standard FrameFinishEval if we're at the very bottom of the continuation stack, since it'd be irrelevant
        if (! (cont is SpellContinuation.Done && this.terminatorFrame.let { it is FrameFinishEval })) cont = cont.pushFrame(this.terminatorFrame?:FrameFinishEval);
        for (i in this._frames) cont = cont.pushFrame(i)
        return cont
    }

    private fun frameHasTerminate(frame: ContinuationFrame) = !isOfTag(
                                                                IXplatAbstractions.INSTANCE.continuationTypeRegistry,
                                                                IXplatAbstractions.INSTANCE.continuationTypeRegistry.getKey(frame.type)!!,
                                                                HexitStrategyTags.Frames.NO_CLEANUP)
    fun hasTerminationBehavior() : Boolean = this._frames.any { frameHasTerminate(it) } || this.terminatorFrame?.let{frameHasTerminate(it)} == true
    fun breakDownwards(stack: List<Iota>): List<Iota> {
        var newStack = frames.fold(stack) { newStack, frame -> frame.breakDownwards(newStack).second }
        if (terminatorFrame != null) newStack = terminatorFrame.breakDownwards(newStack).second
        return newStack
    }

    override fun toString(): String {
        val out = StringBuilder("Block(")
        if (this.frames.size >0) {
            out.append(this.frames[0].javaClass.simpleName)
            for (i in 1..<this.frames.size) {
                out.append('|')
                out.append(this.frames[i].javaClass.simpleName)
            }
        }
        this.terminatorFrame?.let { out.append("->");out.append(it.javaClass.simpleName.removePrefix("Frame")) }
        out.append(')')
        return out.toString()
    }
}
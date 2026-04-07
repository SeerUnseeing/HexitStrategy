package io.github.seerunseeing.hexitstrategy.casting

import at.petrak.hexcasting.api.casting.eval.vm.ContinuationFrame
import at.petrak.hexcasting.api.casting.eval.vm.FrameEvaluate
import at.petrak.hexcasting.api.casting.eval.vm.SpellContinuation
import at.petrak.hexcasting.api.casting.iota.Iota

class ContinuationBlock(private val _frames:ArrayList<ContinuationFrame>, private val terminator:ContinuationFrame?) {
    fun empty() = this._frames.isEmpty() && this.terminator == null
    val frames = this._frames
    val terminatorFrame = this.terminator
    fun extend(base:SpellContinuation) : SpellContinuation {
        var cont = base
        for (i in this._frames) {
            cont = cont.pushFrame(i)
        }
        return cont
    }
    //TODO: Convert this into a tag lookup
    fun hasTerminationBehavior() : Boolean = this._frames.any { i -> i !is FrameEvaluate}
    fun breakDownwards(stack: List<Iota>): List<Iota> {
        var newStack = frames.fold(stack) { newStack, frame -> frame.breakDownwards(newStack).second }
        if (terminatorFrame != null) newStack = terminatorFrame.breakDownwards(newStack).second
        return newStack
    }
}
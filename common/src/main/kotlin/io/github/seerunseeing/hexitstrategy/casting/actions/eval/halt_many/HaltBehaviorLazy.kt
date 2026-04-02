package io.github.seerunseeing.hexitstrategy.casting.actions.eval.halt_many

import at.petrak.hexcasting.api.casting.castables.SpecialHandler
import at.petrak.hexcasting.api.casting.eval.vm.ContinuationFrame
import at.petrak.hexcasting.api.casting.eval.vm.FrameEvaluate
import at.petrak.hexcasting.api.casting.eval.vm.FrameFinishEval
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.math.HexAngle
import io.github.seerunseeing.hexitstrategy.casting.eval.vm.FrameHalt
import io.github.seerunseeing.hexitstrategy.registry.HexitStrategySpecialHandlers
import it.unimi.dsi.fastutil.booleans.BooleanList

object HaltBehaviorLazy : HaltBehavior {
    override val prefix = listOf(HexAngle.LEFT_BACK);
    override val suffix : List<HexAngle> = listOf();
    override val key = lazy {HexitStrategySpecialHandlers.HALT_LAZY.key}

    override fun processRemovedBlock(
        included: ArrayDeque<ContinuationFrame>,
        toRemove: ArrayList<ContinuationFrame>,
        atTop: Boolean,
        stack: List<Iota>
    ): Pair<ArrayDeque<ContinuationFrame>, List<Iota>> {
        //we can discard any that are only execution frames
        if (toRemove.all { x -> x is FrameEvaluate || x is FrameFinishEval }) return included to stack
        if (atTop) {
            var newStack = stack;
            for (i in toRemove) {
                val o = i.breakDownwards(newStack)
                newStack = o.second
            }
            return included to stack
        }
        else {
            included.add(FrameHalt)
            included.addAll(toRemove)
            return included to stack
        }
    }
}
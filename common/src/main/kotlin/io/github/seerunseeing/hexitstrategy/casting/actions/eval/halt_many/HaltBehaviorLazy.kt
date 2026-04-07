package io.github.seerunseeing.hexitstrategy.casting.actions.eval.halt_many

import at.petrak.hexcasting.api.casting.eval.vm.ContinuationFrame
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.math.HexAngle
import io.github.seerunseeing.hexitstrategy.casting.ContinuationBlock
import io.github.seerunseeing.hexitstrategy.casting.eval.vm.FrameHalt
import io.github.seerunseeing.hexitstrategy.registry.HexitStrategySpecialHandlers

object HaltBehaviorLazy : HaltBehavior {
    override val prefix = listOf(HexAngle.LEFT_BACK)
    override val suffix : List<HexAngle> = listOf()
    override val key = lazy {HexitStrategySpecialHandlers.HALT_LAZY.key}

    override fun processRemovedBlock(
        included: ArrayDeque<ContinuationFrame>,
        toRemove: ContinuationBlock,
        atTop: Boolean,
        stack: List<Iota>
    ): Pair<ArrayDeque<ContinuationFrame>, List<Iota>> {
        //we can discard any blocks have no termination behavior
        if (!toRemove.hasTerminationBehavior()) return included to stack
        if (atTop) {
            return included to toRemove.breakDownwards(stack)
        }
        else {
            included.add(FrameHalt)
            included.addAll(toRemove.frames)
            toRemove.terminatorFrame?.let { included.add(it) }
            return included to stack
        }
    }
}
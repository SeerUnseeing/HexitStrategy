package io.github.seerunseeing.hexitstrategy.casting.actions.eval.halt_many

import at.petrak.hexcasting.api.casting.eval.vm.ContinuationFrame
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.math.HexAngle
import io.github.seerunseeing.hexitstrategy.casting.ContinuationBlock
import io.github.seerunseeing.hexitstrategy.registry.HexitStrategySpecialHandlers

object HaltBehaviorImmediate: HaltBehavior {
    override val prefix: List<HexAngle> = listOf(HexAngle.LEFT_BACK,HexAngle.RIGHT,
                                                 HexAngle.LEFT_BACK,HexAngle.RIGHT,
                                                 HexAngle.LEFT_BACK,HexAngle.LEFT,
                                                 HexAngle.FORWARD,HexAngle.RIGHT)
    override val suffix = listOf(HexAngle.LEFT,HexAngle.LEFT_BACK)
    override val key = lazy {HexitStrategySpecialHandlers.HALT_IMMEDIATE.key}

    override fun processRemovedBlock(
        included: ArrayDeque<ContinuationFrame>,
        toRemove: ContinuationBlock,
        atTop: Boolean,
        stack: List<Iota>
    ): Pair<ArrayDeque<ContinuationFrame>, List<Iota>> = included to toRemove.breakDownwards(stack)
}
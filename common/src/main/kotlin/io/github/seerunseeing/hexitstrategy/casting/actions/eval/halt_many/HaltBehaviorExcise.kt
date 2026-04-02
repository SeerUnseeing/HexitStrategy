package io.github.seerunseeing.hexitstrategy.casting.actions.eval.halt_many

import at.petrak.hexcasting.api.casting.castables.SpecialHandler
import at.petrak.hexcasting.api.casting.eval.vm.ContinuationFrame
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.math.HexAngle
import io.github.seerunseeing.hexitstrategy.registry.HexitStrategySpecialHandlers
import it.unimi.dsi.fastutil.booleans.BooleanList

object HaltBehaviorExcise : HaltBehavior {
    override val prefix = listOf(HexAngle.RIGHT);
    override val suffix = listOf(HexAngle.LEFT_BACK,HexAngle.LEFT);
    override val key = lazy {HexitStrategySpecialHandlers.HALT_IMMEDIATE.key}

    override fun processRemovedBlock(
        included: ArrayDeque<ContinuationFrame>,
        toRemove: ArrayList<ContinuationFrame>,
        atTop: Boolean,
        stack: List<Iota>
    ): Pair<ArrayDeque<ContinuationFrame>, List<Iota>> {
        return included to stack
    }
}
package io.github.seerunseeing.hexitstrategy.casting.eval

import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.Iota
import io.github.seerunseeing.hexitstrategy.casting.ContinuationBlock
import io.github.seerunseeing.hexitstrategy.casting.actions.MetaAction

object OpBlockDup : MetaAction {
    override val stackArgc: Int = 0
    override val blockArgc: Int = 2

    override fun execute(
        stack: List<Iota>,
        blocks: List<ContinuationBlock>,
        env: CastingEnvironment
    ): MetaAction.MetaActionResult {
        val blocksMut = blocks.toMutableList()
        blocksMut.add(blocksMut.last())
        return MetaAction.MetaActionResult(stack,blocksMut.toList())
    }
}
package io.github.seerunseeing.hexitstrategy.casting.actions.eval

import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.Iota
import io.github.seerunseeing.hexitstrategy.casting.ContinuationBlock
import io.github.seerunseeing.hexitstrategy.casting.actions.MetaAction

object OpBlockRotateDown : MetaAction {
    override val stackArgc = 0
    override val blockArgc = 4
    override fun execute(
        stack: List<Iota>,
        blocks: List<ContinuationBlock>,
        env: CastingEnvironment
    ): MetaAction.MetaActionResult {
        val blocksMut = blocks.toMutableList()
        blocksMut.add(blocksMut.removeAt(1))
        return MetaAction.MetaActionResult(stack,blocksMut)
    }
}
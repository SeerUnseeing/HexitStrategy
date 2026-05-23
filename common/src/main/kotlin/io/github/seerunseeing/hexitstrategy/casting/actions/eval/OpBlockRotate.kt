package io.github.seerunseeing.hexitstrategy.casting.actions.eval

import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.Iota
import io.github.seerunseeing.hexitstrategy.casting.ContinuationBlock
import io.github.seerunseeing.hexitstrategy.casting.actions.MetaAction

object OpBlockRotate : MetaAction {
    override val stackArgc = 0
    override val blockArgc = 4
    override fun execute(
        stack: List<Iota>,
        blocks: List<ContinuationBlock>,
        env: CastingEnvironment
    ): MetaAction.MetaActionResult {
        val blocksMut = blocks.toMutableList()
        blocksMut.add(1,blocksMut.removeLast())
        return MetaAction.MetaActionResult(stack,blocksMut)
    }
}
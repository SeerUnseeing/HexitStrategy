package io.github.seerunseeing.hexitstrategy.casting.actions.eval

import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.Iota
import io.github.seerunseeing.hexitstrategy.Hexitstrategy
import io.github.seerunseeing.hexitstrategy.casting.ContinuationBlock
import io.github.seerunseeing.hexitstrategy.casting.actions.MetaAction
import java.util.Collections

object OpBlockSwap : MetaAction {
    override val stackArgc: Int = 0
    override val blockArgc: Int = 3

    override fun execute(
        stack: List<Iota>,
        blocks: List<ContinuationBlock>,
        env: CastingEnvironment
    ): MetaAction.MetaActionResult {
        Hexitstrategy.LOGGER.info("Input: $blocks")
        Collections.swap(blocks,1,2)
        return MetaAction.MetaActionResult(stack,blocks)
    }
}
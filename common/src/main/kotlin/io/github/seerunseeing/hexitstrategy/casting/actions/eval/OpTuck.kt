package io.github.seerunseeing.hexitstrategy.casting.actions.eval

import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.Iota
import io.github.seerunseeing.hexitstrategy.casting.ContinuationBlock
import io.github.seerunseeing.hexitstrategy.casting.actions.MetaAction
import io.github.seerunseeing.hexitstrategy.casting.eval.vm.FrameValue

object OpTuck : MetaAction {
    override val stackArgc: Int = 1
    override val blockArgc: Int = 1

    override fun execute(
        stack: List<Iota>,
        blocks: List<ContinuationBlock>,
        env: CastingEnvironment
    ): MetaAction.MetaActionResult {
        val blockMut = blocks.toMutableList()
        blockMut.add(ContinuationBlock(arrayListOf(),FrameValue(stack.first())))
        return MetaAction.MetaActionResult(listOf(), blockMut)
    }
}
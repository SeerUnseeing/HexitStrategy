package io.github.seerunseeing.hexitstrategy.casting.actions.eval

import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.common.lib.hex.HexContinuationTypes
import io.github.seerunseeing.hexitstrategy.casting.ContinuationBlock
import io.github.seerunseeing.hexitstrategy.casting.actions.MetaAction
import io.github.seerunseeing.hexitstrategy.casting.eval.vm.FrameValue
import io.github.seerunseeing.hexitstrategy.casting.mishaps.MishapCantUnpackFrame
import io.github.seerunseeing.hexitstrategy.casting.mishaps.MishapInvalidFrame

object OpUntuck : MetaAction {
    override val stackArgc = 0
    override val blockArgc = 2

    override fun execute(
        stack: List<Iota>,
        blocks: List<ContinuationBlock>,
        env: CastingEnvironment
    ): MetaAction.MetaActionResult {
        val valueBlock = blocks.last()
        if (valueBlock.frames.isNotEmpty()) throw MishapCantUnpackFrame(valueBlock.frames.first().type);
        if (valueBlock.terminatorFrame is FrameValue) {
            return MetaAction.MetaActionResult(listOf(valueBlock.terminatorFrame.iota), listOf(blocks.first()))
        }
        throw MishapCantUnpackFrame(valueBlock.terminatorFrame!!.type);

    }
}
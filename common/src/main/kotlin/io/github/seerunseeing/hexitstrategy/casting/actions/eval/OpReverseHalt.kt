package io.github.seerunseeing.hexitstrategy.casting.actions.eval

import at.petrak.hexcasting.api.casting.castables.Action
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.eval.OperationResult
import at.petrak.hexcasting.api.casting.eval.vm.CastingImage
import at.petrak.hexcasting.api.casting.eval.vm.SpellContinuation
import at.petrak.hexcasting.common.lib.hex.HexEvalSounds
import io.github.seerunseeing.hexitstrategy.casting.HexitStrategyUtil
import io.github.seerunseeing.hexitstrategy.casting.mishaps.MishapHaltTooDeep

object OpReverseHalt : Action {
    override fun operate(
        env: CastingEnvironment,
        image: CastingImage,
        continuation: SpellContinuation
    ): OperationResult {
        val topBlock = HexitStrategyUtil.readBlock(continuation).first
        if (topBlock.empty()) throw MishapHaltTooDeep(1,0)
        return OperationResult(image.withUsedOp(),
                               listOf(),
                               topBlock.extend(SpellContinuation.Done),
                               HexEvalSounds.SPELL)
    }
}
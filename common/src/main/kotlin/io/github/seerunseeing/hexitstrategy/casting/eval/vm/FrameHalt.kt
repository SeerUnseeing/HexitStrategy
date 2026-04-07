package io.github.seerunseeing.hexitstrategy.casting.eval.vm

import at.petrak.hexcasting.api.casting.eval.CastResult
import at.petrak.hexcasting.api.casting.eval.ResolvedPatternType
import at.petrak.hexcasting.api.casting.eval.vm.CastingVM
import at.petrak.hexcasting.api.casting.eval.vm.ContinuationFrame
import at.petrak.hexcasting.api.casting.eval.vm.SpellContinuation
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.NullIota
import at.petrak.hexcasting.common.lib.hex.HexEvalSounds
import io.github.seerunseeing.hexitstrategy.casting.HexitStrategyUtil
import net.minecraft.nbt.CompoundTag
import net.minecraft.server.level.ServerLevel

object FrameHalt : ContinuationFrame {
    override val type: ContinuationFrame.Type<*> = object : ContinuationFrame.Type<FrameHalt> {
        override fun deserializeFromNBT(tag: CompoundTag, world: ServerLevel)=FrameHalt
    }

    override fun breakDownwards(stack: List<Iota>): Pair<Boolean, List<Iota>> {return false to stack}

    override fun evaluate(continuation: SpellContinuation, level: ServerLevel, harness: CastingVM): CastResult {
        val (block,frame) = HexitStrategyUtil.readBlock(continuation)

        val image2 = harness.image.copy(stack = block.breakDownwards(harness.image.stack))

        return CastResult(
                NullIota(),
                frame,
                image2,
                listOf(),
                ResolvedPatternType.EVALUATED,
                HexEvalSounds.NOTHING,
            )
    }

    override fun serializeToNBT() = CompoundTag()

    override fun size() = 0

}
package io.github.seerunseeing.hexitstrategy.casting.eval.vm

import at.petrak.hexcasting.api.casting.eval.CastResult
import at.petrak.hexcasting.api.casting.eval.vm.CastingVM
import at.petrak.hexcasting.api.casting.eval.vm.ContinuationFrame
import at.petrak.hexcasting.api.casting.eval.vm.SpellContinuation
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.IotaType
import net.minecraft.nbt.CompoundTag
import net.minecraft.server.level.ServerLevel

class FrameValue(val iota: Iota) : ContinuationFrame {

    companion object {
        val TYPE: ContinuationFrame.Type<FrameValue> = object : ContinuationFrame.Type<FrameValue> {
            override fun deserializeFromNBT(tag: CompoundTag, world: ServerLevel)=FrameValue(IotaType.deserialize(tag.getCompound("iota"),world))
        }
    }

    override val type: ContinuationFrame.Type<FrameValue> = FrameValue.TYPE

    override fun breakDownwards(stack: List<Iota>): Pair<Boolean, List<Iota>> {
        return true to stack
    }

    //We force a mishap here by passing in a special iota type, since we can't throw it directly
    override fun evaluate(continuation: SpellContinuation, level: ServerLevel, harness: CastingVM): CastResult = harness.executeInner(
        InvalidFrameIota(iota),level,continuation)

    override fun serializeToNBT(): CompoundTag {
        val tag = CompoundTag()
        tag.put("iota",iota.serialize())
        return tag
    }

    override fun size(): Int  = iota.size()

}
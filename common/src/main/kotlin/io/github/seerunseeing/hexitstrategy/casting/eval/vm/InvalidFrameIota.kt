package io.github.seerunseeing.hexitstrategy.casting.eval.vm

import at.petrak.hexcasting.api.casting.eval.CastResult
import at.petrak.hexcasting.api.casting.eval.ResolvedPatternType
import at.petrak.hexcasting.api.casting.eval.sideeffects.OperatorSideEffect
import at.petrak.hexcasting.api.casting.eval.vm.CastingVM
import at.petrak.hexcasting.api.casting.eval.vm.SpellContinuation
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.IotaType
import at.petrak.hexcasting.api.casting.mishaps.Mishap
import at.petrak.hexcasting.api.utils.asCompound
import at.petrak.hexcasting.api.utils.darkPurple
import at.petrak.hexcasting.api.utils.darkRed
import at.petrak.hexcasting.common.lib.hex.HexEvalSounds
import io.github.seerunseeing.hexitstrategy.casting.mishaps.MishapInvalidFrame
import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.Tag
import net.minecraft.network.chat.Component
import net.minecraft.server.level.ServerLevel


///This exists to allow FrameValue frames to mishap when executed, and has no other use.
class InvalidFrameIota(private val iota: Iota) : Iota(TYPE,this) {
    override fun isTruthy(): Boolean = false

    override fun toleratesOther(that: Iota?): Boolean = that is InvalidFrameIota && this.iota==that.iota

    override fun execute(vm: CastingVM, world: ServerLevel, continuation: SpellContinuation): CastResult =
        CastResult(iota,
            continuation,
            null,
            listOf(OperatorSideEffect.DoMishap(MishapInvalidFrame(iota), Mishap.Context(null, Component.translatable("hexitstrategy.special.metastack").darkPurple))),
            ResolvedPatternType.ERRORED,
            HexEvalSounds.MISHAP)


    override fun serialize(): Tag = CompoundTag().also { it.put("iota",iota.serialize()) }

    companion object {
        var TYPE: IotaType<InvalidFrameIota> = object : IotaType<InvalidFrameIota>() {
            override fun color() = 0xff_7d0202.toInt()
            override fun deserialize(tag: Tag?, world: ServerLevel?): InvalidFrameIota = InvalidFrameIota(IotaType.deserialize(tag?.asCompound?.get("iota")?.asCompound,world))
            override fun display(tag: Tag): Component {
                val inner = tag.asCompound.get("iota");
                return Component.translatable("hexitstrategy.tooltip.invalid_frame_iota",IotaType.getDisplay(inner?.asCompound)).darkRed
            }
        }
    }
}
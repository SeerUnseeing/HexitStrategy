package io.github.seerunseeing.hexitstrategy.registry

import at.petrak.hexcasting.api.casting.iota.IotaType
import at.petrak.hexcasting.common.lib.HexRegistries
import at.petrak.hexcasting.xplat.IXplatAbstractions
import io.github.seerunseeing.hexitstrategy.casting.eval.vm.InvalidFrameIota

object HexitstrategyIotaTypes : HexitstrategyRegistrar<IotaType<*>>(
    HexRegistries.IOTA_TYPE,
    { IXplatAbstractions.INSTANCE.iotaTypeRegistry },
) {
    val HALT_FRAME = register("invalid_frame") { InvalidFrameIota.TYPE}
}
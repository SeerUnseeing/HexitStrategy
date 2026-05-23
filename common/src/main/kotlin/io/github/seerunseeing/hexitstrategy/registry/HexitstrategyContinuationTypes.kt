package io.github.seerunseeing.hexitstrategy.registry

import at.petrak.hexcasting.api.casting.eval.vm.ContinuationFrame
import at.petrak.hexcasting.common.lib.HexRegistries
import at.petrak.hexcasting.xplat.IXplatAbstractions
import io.github.seerunseeing.hexitstrategy.casting.eval.vm.FrameHalt
import io.github.seerunseeing.hexitstrategy.casting.eval.vm.FrameValue

object HexitstrategyContinuationTypes : HexitstrategyRegistrar<ContinuationFrame.Type<*>>(
    HexRegistries.CONTINUATION_TYPE,
    { IXplatAbstractions.INSTANCE.continuationTypeRegistry },
) {
    val HALT_FRAME = register("halt") {FrameHalt.type}
    val VALUE_FRAME = register("value") {FrameValue.TYPE}
}
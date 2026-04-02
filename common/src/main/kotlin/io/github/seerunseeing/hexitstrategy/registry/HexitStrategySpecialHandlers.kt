package io.github.seerunseeing.hexitstrategy.registry

import at.petrak.hexcasting.api.casting.castables.SpecialHandler
import at.petrak.hexcasting.common.lib.HexRegistries
import at.petrak.hexcasting.xplat.IXplatAbstractions
import io.github.seerunseeing.hexitstrategy.casting.actions.eval.halt_many.HaltBehaviorExcise
import io.github.seerunseeing.hexitstrategy.casting.actions.eval.halt_many.HaltBehaviorImmediate
import io.github.seerunseeing.hexitstrategy.casting.actions.eval.halt_many.GenericSpecialHandlerHalt
import io.github.seerunseeing.hexitstrategy.casting.actions.eval.halt_many.HaltBehaviorLazy


object HexitStrategySpecialHandlers : HexitstrategyRegistrar<SpecialHandler.Factory<*>>(
    HexRegistries.SPECIAL_HANDLER,
    { IXplatAbstractions.INSTANCE.specialHandlerRegistry },
) {
    val HALT_EXCISE = make("halt/excise", GenericSpecialHandlerHalt.Factory(HaltBehaviorExcise))
    val HALT_IMMEDIATE = make("halt/immediate", GenericSpecialHandlerHalt.Factory(HaltBehaviorImmediate))
    val HALT_LAZY = make("halt/lazy", GenericSpecialHandlerHalt.Factory(HaltBehaviorLazy))

    private fun make(name: String, factory: SpecialHandler.Factory<*>) = make(name) { factory }

    private fun make(name: String, getFactory: () -> SpecialHandler.Factory<*>) = register(name) {
        getFactory()
    }
}

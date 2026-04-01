@file:JvmName("HexitstrategyAbstractionsImpl")

package io.github.seerunseeing.hexitstrategy.forge

import io.github.seerunseeing.hexitstrategy.registry.HexitstrategyRegistrar
import net.minecraftforge.registries.RegisterEvent
import thedarkcolour.kotlinforforge.forge.MOD_BUS

fun <T : Any> initRegistry(registrar: HexitstrategyRegistrar<T>) {
    MOD_BUS.addListener { event: RegisterEvent ->
        event.register(registrar.registryKey) { helper ->
            registrar.init(helper::register)
        }
    }
}

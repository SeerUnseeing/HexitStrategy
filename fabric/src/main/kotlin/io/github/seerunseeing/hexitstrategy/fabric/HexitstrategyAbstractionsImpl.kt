@file:JvmName("HexitstrategyAbstractionsImpl")

package io.github.seerunseeing.hexitstrategy.fabric

import io.github.seerunseeing.hexitstrategy.registry.HexitstrategyRegistrar
import net.minecraft.core.Registry

fun <T : Any> initRegistry(registrar: HexitstrategyRegistrar<T>) {
    val registry = registrar.registry
    registrar.init { id, value -> Registry.register(registry, id, value) }
}

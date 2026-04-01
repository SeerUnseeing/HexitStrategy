@file:JvmName("HexitstrategyAbstractions")

package io.github.seerunseeing.hexitstrategy

import dev.architectury.injectables.annotations.ExpectPlatform
import io.github.seerunseeing.hexitstrategy.registry.HexitstrategyRegistrar

fun initRegistries(vararg registries: HexitstrategyRegistrar<*>) {
    for (registry in registries) {
        initRegistry(registry)
    }
}

@ExpectPlatform
fun <T : Any> initRegistry(registrar: HexitstrategyRegistrar<T>) {
    throw AssertionError()
}

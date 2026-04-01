package io.github.seerunseeing.hexitstrategy.fabric

import io.github.seerunseeing.hexitstrategy.Hexitstrategy
import net.fabricmc.api.ModInitializer

object FabricHexitstrategy : ModInitializer {
    override fun onInitialize() {
        Hexitstrategy.init()
    }
}

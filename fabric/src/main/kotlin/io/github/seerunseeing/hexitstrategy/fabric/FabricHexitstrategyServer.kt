package io.github.seerunseeing.hexitstrategy.fabric

import io.github.seerunseeing.hexitstrategy.Hexitstrategy
import net.fabricmc.api.DedicatedServerModInitializer

object FabricHexitstrategyServer : DedicatedServerModInitializer {
    override fun onInitializeServer() {
        Hexitstrategy.initServer()
    }
}

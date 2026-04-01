package io.github.seerunseeing.hexitstrategy.fabric

import io.github.seerunseeing.hexitstrategy.HexitstrategyClient
import net.fabricmc.api.ClientModInitializer

object FabricHexitstrategyClient : ClientModInitializer {
    override fun onInitializeClient() {
        HexitstrategyClient.init()
    }
}

package io.github.seerunseeing.hexitstrategy.forge

import io.github.seerunseeing.hexitstrategy.Hexitstrategy
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent

object ForgeHexitstrategyServer {
    @Suppress("UNUSED_PARAMETER")
    fun init(event: FMLDedicatedServerSetupEvent) {
        Hexitstrategy.initServer()
    }
}

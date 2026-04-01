package io.github.seerunseeing.hexitstrategy.forge

import dev.architectury.platform.forge.EventBuses
import io.github.seerunseeing.hexitstrategy.Hexitstrategy
import io.github.seerunseeing.hexitstrategy.forge.datagen.ForgeHexitstrategyDatagen
import net.minecraftforge.fml.common.Mod
import thedarkcolour.kotlinforforge.forge.MOD_BUS

@Mod(Hexitstrategy.MODID)
class ForgeHexitstrategy {
    init {
        MOD_BUS.apply {
            EventBuses.registerModEventBus(Hexitstrategy.MODID, this)
            addListener(ForgeHexitstrategyClient::init)
            addListener(ForgeHexitstrategyDatagen::init)
            addListener(ForgeHexitstrategyServer::init)
        }
        Hexitstrategy.init()
    }
}

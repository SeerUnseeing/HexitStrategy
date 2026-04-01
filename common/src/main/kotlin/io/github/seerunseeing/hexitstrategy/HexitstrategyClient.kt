package io.github.seerunseeing.hexitstrategy

import io.github.seerunseeing.hexitstrategy.config.HexitstrategyClientConfig
import me.shedaniel.autoconfig.AutoConfig
import net.minecraft.client.gui.screens.Screen

object HexitstrategyClient {
    fun init() {
        HexitstrategyClientConfig.init()
    }

    fun getConfigScreen(parent: Screen): Screen {
        return AutoConfig.getConfigScreen(HexitstrategyClientConfig.GlobalConfig::class.java, parent).get()
    }
}

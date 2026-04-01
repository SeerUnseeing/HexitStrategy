package io.github.seerunseeing.hexitstrategy.fabric

import com.terraformersmc.modmenu.api.ConfigScreenFactory
import com.terraformersmc.modmenu.api.ModMenuApi
import io.github.seerunseeing.hexitstrategy.HexitstrategyClient

object FabricHexitstrategyModMenu : ModMenuApi {
    override fun getModConfigScreenFactory() = ConfigScreenFactory(HexitstrategyClient::getConfigScreen)
}

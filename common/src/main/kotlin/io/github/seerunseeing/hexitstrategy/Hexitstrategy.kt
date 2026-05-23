package io.github.seerunseeing.hexitstrategy

import net.minecraft.resources.ResourceLocation
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger
import io.github.seerunseeing.hexitstrategy.config.HexitstrategyServerConfig
import io.github.seerunseeing.hexitstrategy.networking.HexitstrategyNetworking
import io.github.seerunseeing.hexitstrategy.registry.HexitStrategySpecialHandlers
import io.github.seerunseeing.hexitstrategy.registry.HexitstrategyActions
import io.github.seerunseeing.hexitstrategy.registry.HexitstrategyContinuationTypes
import io.github.seerunseeing.hexitstrategy.registry.HexitstrategyIotaTypes

object Hexitstrategy {
    const val MODID = "hexitstrategy"

    @JvmField
    val LOGGER: Logger = LogManager.getLogger(MODID)

    @JvmStatic
    fun id(path: String) = ResourceLocation(MODID, path)

    fun init() {
        HexitstrategyServerConfig.init()
        initRegistries(
            HexitstrategyActions,
            HexitstrategyIotaTypes,
            HexitStrategySpecialHandlers,
            HexitstrategyContinuationTypes
        )
        HexitstrategyNetworking.init()
    }

    fun initServer() {
        HexitstrategyServerConfig.initServer()
    }
}

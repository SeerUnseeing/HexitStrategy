package io.github.seerunseeing.hexitstrategy.networking.handler

import dev.architectury.networking.NetworkManager.PacketContext
import io.github.seerunseeing.hexitstrategy.config.HexitstrategyServerConfig
import io.github.seerunseeing.hexitstrategy.networking.msg.*

fun HexitstrategyMessageS2C.applyOnClient(ctx: PacketContext) = ctx.queue {
    when (this) {
        is MsgSyncConfigS2C -> {
            HexitstrategyServerConfig.onSyncConfig(serverConfig)
        }

        // add more client-side message handlers here
    }
}

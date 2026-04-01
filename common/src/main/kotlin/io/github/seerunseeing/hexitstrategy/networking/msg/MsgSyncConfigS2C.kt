package io.github.seerunseeing.hexitstrategy.networking.msg

import io.github.seerunseeing.hexitstrategy.config.HexitstrategyServerConfig
import net.minecraft.network.FriendlyByteBuf

data class MsgSyncConfigS2C(val serverConfig: HexitstrategyServerConfig.ServerConfig) : HexitstrategyMessageS2C {
    companion object : HexitstrategyMessageCompanion<MsgSyncConfigS2C> {
        override val type = MsgSyncConfigS2C::class.java

        override fun decode(buf: FriendlyByteBuf) = MsgSyncConfigS2C(
            serverConfig = HexitstrategyServerConfig.ServerConfig().decode(buf),
        )

        override fun MsgSyncConfigS2C.encode(buf: FriendlyByteBuf) {
            serverConfig.encode(buf)
        }
    }
}

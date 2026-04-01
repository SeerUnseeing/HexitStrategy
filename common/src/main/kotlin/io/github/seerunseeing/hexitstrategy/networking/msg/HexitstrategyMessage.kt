package io.github.seerunseeing.hexitstrategy.networking.msg

import dev.architectury.networking.NetworkChannel
import dev.architectury.networking.NetworkManager.PacketContext
import io.github.seerunseeing.hexitstrategy.Hexitstrategy
import io.github.seerunseeing.hexitstrategy.networking.HexitstrategyNetworking
import io.github.seerunseeing.hexitstrategy.networking.handler.applyOnClient
import io.github.seerunseeing.hexitstrategy.networking.handler.applyOnServer
import net.fabricmc.api.EnvType
import net.minecraft.network.FriendlyByteBuf
import net.minecraft.server.level.ServerPlayer
import java.util.function.Supplier

sealed interface HexitstrategyMessage

sealed interface HexitstrategyMessageC2S : HexitstrategyMessage {
    fun sendToServer() {
        HexitstrategyNetworking.CHANNEL.sendToServer(this)
    }
}

sealed interface HexitstrategyMessageS2C : HexitstrategyMessage {
    fun sendToPlayer(player: ServerPlayer) {
        HexitstrategyNetworking.CHANNEL.sendToPlayer(player, this)
    }

    fun sendToPlayers(players: Iterable<ServerPlayer>) {
        HexitstrategyNetworking.CHANNEL.sendToPlayers(players, this)
    }
}

sealed interface HexitstrategyMessageCompanion<T : HexitstrategyMessage> {
    val type: Class<T>

    fun decode(buf: FriendlyByteBuf): T

    fun T.encode(buf: FriendlyByteBuf)

    fun apply(msg: T, supplier: Supplier<PacketContext>) {
        val ctx = supplier.get()
        when (ctx.env) {
            EnvType.SERVER, null -> {
                Hexitstrategy.LOGGER.debug("Server received packet from {}: {}", ctx.player.name.string, this)
                when (msg) {
                    is HexitstrategyMessageC2S -> msg.applyOnServer(ctx)
                    else -> Hexitstrategy.LOGGER.warn("Message not handled on server: {}", msg::class)
                }
            }
            EnvType.CLIENT -> {
                Hexitstrategy.LOGGER.debug("Client received packet: {}", this)
                when (msg) {
                    is HexitstrategyMessageS2C -> msg.applyOnClient(ctx)
                    else -> Hexitstrategy.LOGGER.warn("Message not handled on client: {}", msg::class)
                }
            }
        }
    }

    fun register(channel: NetworkChannel) {
        channel.register(type, { msg, buf -> msg.encode(buf) }, ::decode, ::apply)
    }
}

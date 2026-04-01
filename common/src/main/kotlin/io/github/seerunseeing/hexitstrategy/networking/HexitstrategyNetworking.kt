package io.github.seerunseeing.hexitstrategy.networking

import dev.architectury.networking.NetworkChannel
import io.github.seerunseeing.hexitstrategy.Hexitstrategy
import io.github.seerunseeing.hexitstrategy.networking.msg.HexitstrategyMessageCompanion

object HexitstrategyNetworking {
    val CHANNEL: NetworkChannel = NetworkChannel.create(Hexitstrategy.id("networking_channel"))

    fun init() {
        for (subclass in HexitstrategyMessageCompanion::class.sealedSubclasses) {
            subclass.objectInstance?.register(CHANNEL)
        }
    }
}

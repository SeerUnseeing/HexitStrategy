package io.github.seerunseeing.hexitstrategy.registry

import at.petrak.hexcasting.api.casting.ActionRegistryEntry
import at.petrak.hexcasting.api.casting.castables.Action
import at.petrak.hexcasting.api.casting.math.HexDir
import at.petrak.hexcasting.api.casting.math.HexPattern
import at.petrak.hexcasting.common.lib.HexRegistries
import at.petrak.hexcasting.common.lib.hex.HexActions
import io.github.seerunseeing.hexitstrategy.casting.actions.eval.*

object HexitstrategyActions : HexitstrategyRegistrar<ActionRegistryEntry>(
    HexRegistries.ACTION,
    { HexActions.REGISTRY },
) {
    val REVERSE_HALT = make("reverse_halt",HexDir.SOUTH_WEST,"aqdeeaa", OpReverseHalt)
    val BLOCK_SWAP = make("gaia/swap",HexDir.NORTH_WEST,"qaqwqaawddewede", OpBlockSwap)
    val BLOCK_ROTATE = make("gaia/rotate",HexDir.NORTH_WEST,"qaqwqaaeaadwede", OpBlockRotate)
    val BLOCK_ROTATE_DOWN = make("gaia/rotate_reverse",HexDir.NORTH_WEST,"qaqwaddqddewede", OpBlockRotateDown)


    val TUCK = make("gaia/tuck",HexDir.NORTH_WEST,"qaqwadwdwddwwede", OpTuck)
    val UNTUCK = make("gaia/untuck",HexDir.NORTH_WEST,"qaqwdawawaawwede", OpUntuck)

    private fun make(name: String, startDir: HexDir, signature: String, action: Action) =
        make(name, startDir, signature) { action }

    private fun make(name: String, startDir: HexDir, signature: String, getAction: () -> Action) = register(name) {
        ActionRegistryEntry(HexPattern.fromAngles(signature, startDir), getAction())
    }
}

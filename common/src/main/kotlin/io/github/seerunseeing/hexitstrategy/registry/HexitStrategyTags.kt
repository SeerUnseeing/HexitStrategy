package io.github.seerunseeing.hexitstrategy.registry

import at.petrak.hexcasting.api.casting.eval.vm.ContinuationFrame
import at.petrak.hexcasting.common.lib.HexRegistries
import io.github.seerunseeing.hexitstrategy.Hexitstrategy
import net.minecraft.tags.TagKey

object HexitStrategyTags {
    object Frames {
        /**  Tag for continuation frames that return true .*/
        val NON_HALT_FRAME = create("non_halt_frame")
        ///Tag for continuation frames that do not have an effect on termination.
        val NO_CLEANUP = create("no_cleanup")

        private fun create(id: String): TagKey<ContinuationFrame.Type<*>> {
            return TagKey.create(HexRegistries.CONTINUATION_TYPE, Hexitstrategy.id(id))
        }
    }
}
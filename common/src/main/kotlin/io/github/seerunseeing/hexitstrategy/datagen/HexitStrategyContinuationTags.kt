package io.github.seerunseeing.hexitstrategy.datagen

import at.petrak.hexcasting.api.casting.eval.vm.ContinuationFrame
import at.petrak.hexcasting.api.casting.eval.vm.FrameEvaluate
import at.petrak.hexcasting.api.casting.eval.vm.FrameFinishEval
import at.petrak.hexcasting.api.casting.eval.vm.FrameForEach
import at.petrak.hexcasting.common.lib.HexRegistries
import at.petrak.hexcasting.common.lib.hex.HexContinuationTypes
import io.github.seerunseeing.hexitstrategy.casting.eval.vm.FrameHalt
import io.github.seerunseeing.hexitstrategy.casting.eval.vm.FrameValue
import io.github.seerunseeing.hexitstrategy.registry.HexitStrategyTags
import io.github.seerunseeing.hexitstrategy.registry.HexitstrategyContinuationTypes
import net.minecraft.core.HolderLookup
import net.minecraft.data.PackOutput
import net.minecraft.data.tags.TagsProvider
import net.minecraft.resources.ResourceKey
import java.util.concurrent.CompletableFuture

// see also: https://github.com/FallingColors/HexMod/blob/871f9387a3e1ccf0231a3e90c31e5d8472d46fde/Common/src/main/java/at/petrak/hexcasting/datagen/tag/HexActionTagProvider.java#L18
// (ignore the "ersatzActionTag" part, it doesn't seem to be necessary anymore)
class HexitStrategyContinuationTags(
    output: PackOutput,
    provider: CompletableFuture<HolderLookup.Provider>,
) : TagsProvider<ContinuationFrame.Type<*>>(output, HexRegistries.CONTINUATION_TYPE, provider) {
    override fun addTags(provider: HolderLookup.Provider) {
        val nonHalt = tag(HexitStrategyTags.Frames.NON_HALT_FRAME)
        for (i in listOf(FrameEvaluate.TYPE,
                         FrameHalt.type)) {
            add(nonHalt, i)
        }

        val needCleanup = tag(HexitStrategyTags.Frames.NO_CLEANUP)
        for (i in listOf(FrameEvaluate.TYPE,
                         FrameFinishEval.type,
                         FrameHalt.type,
                         FrameValue.TYPE)) {
            add(needCleanup, i)
        }
    }
    private fun getKey(value: ContinuationFrame.Type<*>, consume: (ResourceKey<ContinuationFrame.Type<*>>) -> Unit) = HexContinuationTypes.REGISTRY.getResourceKey(value).map(consume)
    private fun add(tag:TagAppender<ContinuationFrame.Type<*>>,ty:ContinuationFrame.Type<*>) = getKey(ty){tag.add(it)}
}

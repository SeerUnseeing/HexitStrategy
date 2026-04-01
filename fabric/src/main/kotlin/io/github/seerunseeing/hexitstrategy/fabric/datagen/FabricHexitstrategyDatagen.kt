package io.github.seerunseeing.hexitstrategy.fabric.datagen

import io.github.seerunseeing.hexitstrategy.datagen.HexitstrategyActionTags
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator

object FabricHexitstrategyDatagen : DataGeneratorEntrypoint {
    override fun onInitializeDataGenerator(gen: FabricDataGenerator) {
        val pack = gen.createPack()

        pack.addProvider(::HexitstrategyActionTags)
    }
}

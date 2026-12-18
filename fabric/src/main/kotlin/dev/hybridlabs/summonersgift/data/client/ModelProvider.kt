package dev.hybridlabs.summonersgift.data.client

import dev.hybridlabs.summonersgift.item.SummonersGiftItems
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider
import net.minecraft.data.models.BlockModelGenerators
import net.minecraft.data.models.ItemModelGenerators
import net.minecraft.data.models.model.ModelTemplates

class ModelProvider(output: FabricDataOutput) : FabricModelProvider(output) {
    override fun generateBlockStateModels(generator: BlockModelGenerators) {}

    override fun generateItemModels(generator: ItemModelGenerators) {
        setOf(
            SummonersGiftItems.CANDELABRA,
            SummonersGiftItems.ANCHOR,
            SummonersGiftItems.SICKLE,
            SummonersGiftItems.SPORE_STAFF,
            SummonersGiftItems.HELLSPORE_STAFF,
            SummonersGiftItems.CHIEFTAIN_STAFF,
    ).forEach { item ->
        generator.generateFlatItem(item.get(), ModelTemplates.FLAT_HANDHELD_ITEM)
    }}
}

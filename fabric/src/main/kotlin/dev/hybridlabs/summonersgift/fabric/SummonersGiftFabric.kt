package dev.hybridlabs.summonersgift.fabric

import dev.hybridabs.summonersgift.CommonClass
import dev.hybridlabs.summonersgift.SummonersGift
import dev.hybridlabs.summonersgift.block.SummonersGiftBlocks
import dev.hybridlabs.summonersgift.entity.SummonersGiftEntityTypes
import dev.hybridlabs.summonersgift.item.SummonersGiftItems
import net.fabricmc.api.ModInitializer

object SummonersGiftFabric : ModInitializer {

    @Suppress("UnusedExpression")
    override fun onInitialize() {
        CommonClass.init()

        SummonersGift.init()
        SummonersGiftEntityTypes
        SummonersGiftItems
        SummonersGiftBlocks
    }
}

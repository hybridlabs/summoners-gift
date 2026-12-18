package dev.hybridlabs.summonersgift.neoforge

import dev.hybridabs.summonersgift.CommonClass
import dev.hybridlabs.summonersgift.SummonersGift
import dev.hybridlabs.summonersgift.block.SummonersGiftBlocks
import dev.hybridlabs.summonersgift.entity.SummonersGiftEntityTypes
import dev.hybridlabs.summonersgift.item.SummonersGiftItems
import net.neoforged.fml.common.Mod

@Suppress("UnusedExpression")
@Mod(SummonersGift.MOD_ID)
object SummonersGiftNeoForge {

    init {
        CommonClass.init()

        SummonersGift.init()
        SummonersGiftEntityTypes
        SummonersGiftItems
        SummonersGiftBlocks
    }
}

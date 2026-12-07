package dev.hybridlabs.summonersgift.fabric

import dev.hybridlabs.summonersgift.SummonersGift
import net.fabricmc.api.ModInitializer

object SummonersGiftFabric : ModInitializer {
    override fun onInitialize() {
        SummonersGift.init()
    }
}

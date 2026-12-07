package dev.hybridlabs.summonersgift.forge

import dev.hybridlabs.summonersgift.SummonersGift
import net.minecraftforge.fml.common.Mod

@Mod(SummonersGift.MOD_ID)
object SummonersGiftForge {
    init {
        SummonersGift.init()
    }
}

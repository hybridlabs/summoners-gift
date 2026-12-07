package dev.hybridlabs.summonersgift.forge

import dev.hybridlabs.summonersgift.platform.PlatformHelper
import net.minecraftforge.fml.ModList

class ForgePlatformHelper : PlatformHelper {
    override val platformName = "Forge"

    override fun isModLoaded(modId: String) = ModList.get().isLoaded(modId)
}

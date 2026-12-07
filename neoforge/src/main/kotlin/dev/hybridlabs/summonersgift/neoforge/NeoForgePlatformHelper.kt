package dev.hybridlabs.summonersgift.neoforge

import dev.hybridlabs.summonersgift.platform.PlatformHelper
import net.neoforged.fml.loading.LoadingModList

class NeoForgePlatformHelper : PlatformHelper {
    override val platformName = "NeoForge"

    override fun isModLoaded(modId: String) = LoadingModList.get().getModFileById(modId) != null
}

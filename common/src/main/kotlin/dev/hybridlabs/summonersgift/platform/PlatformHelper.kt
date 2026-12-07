package dev.hybridlabs.summonersgift.platform

// What common code needs from the loader. Each loader implements it and lists the implementation
// in META-INF/services/dev.hybridlabs.summonersgift.platform.PlatformHelper.
interface PlatformHelper {
    val platformName: String

    fun isModLoaded(modId: String): Boolean
}

package dev.hybridlabs.summonersgift.platform

import java.util.ServiceLoader

// Finds the running loader's implementation of each platform interface.
object Services {
    val PLATFORM: PlatformHelper = load(PlatformHelper::class.java)

    private fun <T> load(service: Class<T>): T =
        ServiceLoader.load(service).findFirst().orElseThrow { IllegalStateException("No implementation of ${service.name}") }
}

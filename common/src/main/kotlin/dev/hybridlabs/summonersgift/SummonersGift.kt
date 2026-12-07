package dev.hybridlabs.summonersgift

import dev.hybridlabs.summonersgift.platform.Services
import org.slf4j.Logger
import org.slf4j.LoggerFactory

// Loader-independent code. Each loader's entrypoint calls init().
object SummonersGift {
    const val MOD_ID = "summoners_gift"

    @JvmField
    val LOGGER: Logger = LoggerFactory.getLogger(MOD_ID)

    fun init() {
        LOGGER.info("Initialized {} on {}", MOD_ID, Services.PLATFORM.platformName)
    }
}

package dev.hybridlabs.summonersgift.platform

import net.minecraft.world.entity.EntityType
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.Mob
import net.minecraft.world.entity.ai.attributes.AttributeSupplier
import net.minecraft.world.item.SpawnEggItem
import java.util.concurrent.Callable
import java.util.function.Supplier

// What common code needs from the loader. Each loader implements it and lists the implementation
// in META-INF/services/dev.hybridlabs.summonersgift.platform.PlatformHelper.
interface PlatformHelper {
    val platformName: String

    fun isModLoaded(modId: String): Boolean

    fun <T : Mob> registerSpawnEggItem(
        name: String,
        entityType: Supplier<EntityType<T>>,
        backgroundColor: Int,
        highlightColor: Int,
    ): Supplier<SpawnEggItem>

    fun <T : LivingEntity?> registerAttributes(
        id: String, entityType: EntityType<T?>?,
        attributeContainer: Callable<AttributeSupplier.Builder>,
    )

}

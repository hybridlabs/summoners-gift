package dev.hybridlabs.summonersgift.fabric

import dev.hybridabs.summonersgift.CommonClass
import dev.hybridlabs.summonersgift.platform.PlatformHelper
import net.fabricmc.fabric.api.`object`.builder.v1.entity.FabricDefaultAttributeRegistry
import net.fabricmc.loader.api.FabricLoader
import net.minecraft.world.entity.EntityType
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.Mob
import net.minecraft.world.entity.ai.attributes.AttributeSupplier
import net.minecraft.world.item.Item
import net.minecraft.world.item.SpawnEggItem
import java.util.concurrent.Callable
import java.util.function.Supplier

class FabricPlatformHelper : PlatformHelper {
    override val platformName = "Fabric"

    override fun isModLoaded(modId: String) = FabricLoader.getInstance().isModLoaded(modId)

    public override fun <T : Mob> registerSpawnEggItem(
        name: String,
        entityType: Supplier<EntityType<T>>,
        backgroundColor: Int,
        highlightColor: Int,
    ): Supplier<SpawnEggItem> {
        return CommonClass.ITEMS.register(name, {
            SpawnEggItem(
                entityType.get(), backgroundColor,
                highlightColor, Item.Properties()
            )
        })
    }

    public override fun <T : LivingEntity?> registerAttributes(
        id: String,
        entityType: EntityType<T?>?,
        attributeContainer: Callable<AttributeSupplier.Builder>
    ) {
        try {
            FabricDefaultAttributeRegistry.register(entityType, attributeContainer.call())
        } catch (e: Exception) {
            throw RuntimeException(e)
        }
    }
}

package dev.hybridlabs.summonersgift.entity

import dev.hybridabs.summonersgift.CommonClass
import dev.hybridabs.summonersgift.platform.registration.RegistryObject
import dev.hybridlabs.summonersgift.platform.Services
import net.minecraft.world.entity.EntityDimensions
import net.minecraft.world.entity.EntityType
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.MobCategory
import net.minecraft.world.entity.ai.attributes.AttributeSupplier
import java.util.concurrent.Callable

object SummonersGiftEntityTypes {

    val WICKLING = registerSummonableMinion(
        "wickling",
        ::WicklingEntity,
        EntityDimensions.fixed(0.5f, 0.8f),
        WicklingEntity::createMobAttributes
    )

    val WARDWICK = registerSummonableMinion(
        "wardwick",
        ::WardwickEntity,
        EntityDimensions.fixed(0.9f, 1.8f),
        WardwickEntity::createMobAttributes
    )

    val SPORELING = registerSummonableMinion(
        "sporeling",
        ::SporelingEntity,
        EntityDimensions.fixed(0.5f, 0.8f),
        SporelingEntity::createMobAttributes
    )

    val HELLSPORELING = registerSummonableMinion(
        "hellsporeling",
        ::HellsporelingEntity,
        EntityDimensions.fixed(0.5f, 0.8f),
        HellsporelingEntity::createMobAttributes
    )

    val PYGMY = registerSummonableMinion(
        "pygmy",
        ::PygmyEntity,
        EntityDimensions.fixed(0.5f, 0.8f),
        PygmyEntity::createMobAttributes
    )

    val TOTEM = registerSummonableMinion(
        "totem",
        ::TotemEntity,
        EntityDimensions.fixed(0.9f, 1.8f),
        TotemEntity::createMobAttributes
    )

    private fun <T : LivingEntity> registerSummonableMinion(
        id: String,
        entityFactory: EntityType.EntityFactory<T>,
        dimensions: EntityDimensions,
        attributeContainer: Callable<AttributeSupplier.Builder>,
        trackingRange: Int = 6,
    ): RegistryObject<EntityType<T>> {
        return registerLiving(
            id, entityFactory, dimensions, attributeContainer,
            MobCategory.MISC,
            trackingRange,
        )
    }

    /**
     * Registers a living entity to the entity type registry with a Hybrid Aquatic spawn group.
     */
    private fun <T : LivingEntity> registerCustomSpawnGroup(
        id: String,
        entityFactory: EntityType.EntityFactory<T>,
        dimensions: EntityDimensions,
        attributeContainer: Callable<AttributeSupplier.Builder>,
        hybridAquaticSpawnGroup: MobCategory,
        trackingRange: Int = 5,
        updateInterval: Int = 3,
        canSpawnFarFromPlayer: Boolean = false,
    ): RegistryObject<EntityType<T>> {
        return registerLiving(
            id,
            entityFactory,
            dimensions,
            attributeContainer,
            hybridAquaticSpawnGroup,
            trackingRange,
            updateInterval,
            canSpawnFarFromPlayer
        )
    }

    /**
     * Registers a living entity to the entity type registry.
     */
    private fun <T : LivingEntity> registerLiving(
        id: String,
        entityFactory: EntityType.EntityFactory<T>,
        dimensions: EntityDimensions,
        attributeContainer: Callable<AttributeSupplier.Builder>,
        spawnGroup: MobCategory,
        clientTrackingRange: Int = 5,
        updateInterval: Int = 3,
        canSpawnFarFromPlayer: Boolean = false,
    ): RegistryObject<EntityType<T>> {
        val entityType = EntityType.Builder
            .of(entityFactory, spawnGroup)
            .sized(dimensions.width, dimensions.height)
            .clientTrackingRange(clientTrackingRange)
            .updateInterval(updateInterval)

        if (canSpawnFarFromPlayer) {
            entityType.canSpawnFarFromPlayer()
        }

        return register(id, entityType, attributeContainer)
    }

    private fun <T : LivingEntity> register(
        id: String,
        entity: EntityType.Builder<T>,
        attributeContainer: Callable<AttributeSupplier.Builder>,
    ): RegistryObject<EntityType<T>> {
        return CommonClass.ENTITY_TYPES.register(id) {
            val entityType = entity.build(id)
            Services.PLATFORM.registerAttributes(id, entityType, attributeContainer)
            entityType
        }
    }
}

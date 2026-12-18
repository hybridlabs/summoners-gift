package dev.hybridlabs.summonersgift.item

import com.google.common.collect.Iterables
import com.google.common.collect.Maps
import com.mojang.serialization.MapCodec
import net.minecraft.core.Direction
import net.minecraft.core.component.DataComponents
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.server.level.ServerLevel
import net.minecraft.stats.Stats
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.InteractionResultHolder
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.EntityType
import net.minecraft.world.entity.Mob
import net.minecraft.world.entity.MobSpawnType
import net.minecraft.world.entity.player.Player
import net.minecraft.world.flag.FeatureFlagSet
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.component.CustomData
import net.minecraft.world.item.context.UseOnContext
import net.minecraft.world.level.ClipContext
import net.minecraft.world.level.Level
import net.minecraft.world.level.Spawner
import net.minecraft.world.level.block.LiquidBlock
import net.minecraft.world.level.gameevent.GameEvent
import net.minecraft.world.phys.HitResult
import net.minecraft.world.entity.TamableAnimal

open class SummoningStaffItem(
    defaultType: EntityType<out Mob?>,
    properties: Properties,
) : Item(properties) {
    private val defaultType: EntityType<*> = defaultType

    private fun tameMinion(entity: Entity?, player: Player?) {
        if (entity is TamableAnimal && player != null) {
            entity.tame(player)
        }
    }

    override fun useOn(context: UseOnContext): InteractionResult {
        val level = context.level
        if (level !is ServerLevel) {
            return InteractionResult.SUCCESS
        } else {
            val itemStack = context.itemInHand
            val blockPos = context.clickedPos
            val direction = context.clickedFace
            val blockState = level.getBlockState(blockPos)
            val var8 = level.getBlockEntity(blockPos)
            if (var8 is Spawner) {
                val spawner = var8 as Spawner
                val entityType = this.getType(itemStack)
                spawner.setEntityId(entityType, level.getRandom())
                level.sendBlockUpdated(blockPos, blockState, blockState, 3)
                level.gameEvent(context.player, GameEvent.BLOCK_CHANGE, blockPos)
                return InteractionResult.CONSUME
            } else {
                val blockPos2 = if (blockState.getCollisionShape(level, blockPos).isEmpty) {
                    blockPos
                } else {
                    blockPos.relative(direction)
                }

                val entityType = this.getType(itemStack)

                val spawnedEntity = entityType.spawn(
                    level,
                    itemStack,
                    context.player,
                    blockPos2,
                    MobSpawnType.MOB_SUMMONED,
                    true,
                    blockPos != blockPos2 && direction == Direction.UP
                )

                if (spawnedEntity != null) {
                    tameMinion(spawnedEntity, context.player)
                    itemStack.shrink(1)
                    level.gameEvent(context.player, GameEvent.ENTITY_PLACE, blockPos)
                }

                return InteractionResult.CONSUME
            }
        }
    }

    override fun use(level: Level, player: Player, usedHand: InteractionHand): InteractionResultHolder<ItemStack?> {
        val itemStack = player.getItemInHand(usedHand)
        val blockHitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY)
        if (blockHitResult.type != HitResult.Type.BLOCK) {
            return InteractionResultHolder.pass<ItemStack?>(itemStack)
        } else if (level !is ServerLevel) {
            return InteractionResultHolder.success<ItemStack?>(itemStack)
        } else {
            val blockPos = blockHitResult.blockPos
            if (level.getBlockState(blockPos).block !is LiquidBlock) {
                return InteractionResultHolder.pass<ItemStack?>(itemStack)
            } else if (level.mayInteract(player, blockPos) && player.mayUseItemAt(
                    blockPos,
                    blockHitResult.direction,
                    itemStack
                )
            ) {
                val entityType = this.getType(itemStack)
                val entity: Entity? = entityType.spawn(
                    level,
                    itemStack,
                    player,
                    blockPos,
                    MobSpawnType.MOB_SUMMONED,
                    false,
                    false
                )

                if (entity == null) {
                    return InteractionResultHolder.pass(itemStack)
                }

                tameMinion(entity, player)

                player.awardStat(Stats.ITEM_USED.get(this))
                level.gameEvent(player, GameEvent.ENTITY_PLACE, entity.position())

                return InteractionResultHolder.consume(itemStack)
            }
        }
        return InteractionResultHolder.fail(itemStack)
    }

    fun spawnsEntity(stack: ItemStack, entityType: EntityType<*>?): Boolean {
        return this.getType(stack) == entityType
    }

    fun getType(stack: ItemStack): EntityType<*> {
        val customData = stack.getOrDefault(DataComponents.ENTITY_DATA, CustomData.EMPTY) as CustomData
        return (if (!customData.isEmpty) customData.read<EntityType<*>?>(ENTITY_TYPE_FIELD_CODEC)
            .result().orElse(this.defaultType) else this.defaultType)!!
    }

    override fun requiredFeatures(): FeatureFlagSet {
        return this.defaultType.requiredFeatures()
    }

    init {
        BY_ID[defaultType] = this
    }

    companion object {
        private val BY_ID: MutableMap<EntityType<out Mob?>?, SummoningStaffItem?> =
            Maps.newIdentityHashMap<EntityType<out Mob?>?, SummoningStaffItem?>()
        private val ENTITY_TYPE_FIELD_CODEC: MapCodec<EntityType<*>?> = BuiltInRegistries.ENTITY_TYPE.byNameCodec().fieldOf("id")
        fun byId(type: EntityType<*>?): SummoningStaffItem? {
            return BY_ID[type]
        }

        fun eggs(): Iterable<SummoningStaffItem?> {
            return Iterables.unmodifiableIterable(BY_ID.values)
        }
    }
}

package dev.hybridlabs.summonersgift.block

import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.BlockGetter
import net.minecraft.world.level.ItemLike
import net.minecraft.world.level.LevelAccessor
import net.minecraft.world.level.LevelReader
import net.minecraft.world.level.block.*
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.StateDefinition
import net.minecraft.world.level.block.state.properties.BooleanProperty
import net.minecraft.world.phys.shapes.CollisionContext
import net.minecraft.world.phys.shapes.VoxelShape

open class AttachedSquashStemBlock(
    private val stem: ResourceKey<Block>,
    private val fruit: ResourceKey<Block>,
    private val seed: ResourceKey<Item>,
    properties: Properties,
) : BushBlock(properties) {

    init {
        registerDefaultState(
            stateDefinition.any()
                .setValue(NORTH, false)
                .setValue(SOUTH, false)
                .setValue(EAST, false)
                .setValue(WEST, false)
        )
    }

    override fun codec(): MapCodec<out AttachedSquashStemBlock> = CODEC

    override fun getShape(
        state: BlockState,
        level: BlockGetter,
        pos: BlockPos,
        context: CollisionContext,
    ): VoxelShape = SHAPE

    override fun updateShape(
        state: BlockState,
        direction: Direction,
        facingState: BlockState,
        level: LevelAccessor,
        currentPos: BlockPos,
        facingPos: BlockPos,
    ): BlockState {
        val property = PROPERTY_BY_DIRECTION[direction] ?: return super.updateShape(
            state, direction, facingState, level, currentPos, facingPos
        )

        if (state.getValue(property) && !facingState.`is`(fruit)) {
            val stemBlock = level.registryAccess()
                .registryOrThrow(Registries.BLOCK)
                .getOptional(stem)
                .orElse(null)

            if (stemBlock != null) {
                return stemBlock.defaultBlockState()
                    .setValue(StemBlock.AGE, 7)
            }
        }

        return super.updateShape(
            state, direction, facingState, level, currentPos, facingPos
        )
    }

    override fun mayPlaceOn(
        state: BlockState,
        level: BlockGetter,
        pos: BlockPos,
    ): Boolean = state.`is`(Blocks.FARMLAND)

    override fun getCloneItemStack(
        level: LevelReader,
        pos: BlockPos,
        state: BlockState,
    ): ItemStack {
        val item = level.registryAccess()
            .registryOrThrow(Registries.ITEM)
            .getOptional(seed)
            .orElse(null)

        return ItemStack(item ?: this)
    }

    override fun createBlockStateDefinition(
        builder: StateDefinition.Builder<Block, BlockState>,
    ) {
        builder.add(NORTH, SOUTH, EAST, WEST)
    }

    companion object {
        val CODEC: MapCodec<AttachedSquashStemBlock> =
            RecordCodecBuilder.mapCodec { instance ->
                instance.group(
                    ResourceKey.codec(Registries.BLOCK)
                        .fieldOf("stem")
                        .forGetter(AttachedSquashStemBlock::stem),

                    ResourceKey.codec(Registries.BLOCK)
                        .fieldOf("fruit")
                        .forGetter(AttachedSquashStemBlock::fruit),

                    ResourceKey.codec(Registries.ITEM)
                        .fieldOf("seed")
                        .forGetter(AttachedSquashStemBlock::seed),

                    propertiesCodec()
                ).apply(instance, ::AttachedSquashStemBlock)
            }

        val NORTH = BooleanProperty.create("north")
        val SOUTH = BooleanProperty.create("south")
        val EAST = BooleanProperty.create("east")
        val WEST = BooleanProperty.create("west")

        private val PROPERTY_BY_DIRECTION = mapOf(
            Direction.NORTH to NORTH,
            Direction.SOUTH to SOUTH,
            Direction.EAST to EAST,
            Direction.WEST to WEST,
        )

        private val SHAPE = box(1.0, 0.0, 1.0, 15.0, 32.0, 15.0)
    }
}

package dev.hybridlabs.summonersgift.block

import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.server.level.ServerLevel
import net.minecraft.tags.BlockTags
import net.minecraft.util.Mth
import net.minecraft.util.RandomSource
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.BlockGetter
import net.minecraft.world.level.Level
import net.minecraft.world.level.LevelReader
import net.minecraft.world.level.block.*
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.StateDefinition
import java.util.*
import kotlin.math.min

open class SquashStemBlock(
    private val fruit: ResourceKey<Block>,
    private val attachedStem: ResourceKey<Block>,
    private val seed: ResourceKey<Item>,
    properties: Properties,
) : BushBlock(properties), BonemealableBlock {

    init {
        registerDefaultState(
            stateDefinition.any().setValue(StemBlock.AGE, 0)
        )
    }

    override fun codec(): MapCodec<out SquashStemBlock> = CODEC

    override fun mayPlaceOn(state: BlockState, level: BlockGetter, pos: BlockPos): Boolean =
        state.`is`(Blocks.FARMLAND)


    override fun randomTick(
        state: BlockState,
        level: ServerLevel,
        pos: BlockPos,
        random: RandomSource,
    ) {
        if (level.getRawBrightness(pos, 0) < 9) return

        val growthSpeed = CropBlock.getGrowthSpeed(this, level, pos)
        if (random.nextInt((25.0f / growthSpeed).toInt() + 1) != 0) return

        val age = state.getValue(StemBlock.AGE)

        if (age < 7) {
            level.setBlock(pos, state.setValue(StemBlock.AGE, age + 1), 2)
            return
        }

        val registry = level.registryAccess().registryOrThrow(Registries.BLOCK)
        val fruitBlock = registry.getOptional(fruit).orElse(null) ?: return
        val attachedStemBlock = registry.getOptional(attachedStem).orElse(null) ?: return

        for (direction in Direction.Plane.HORIZONTAL) {
            val fruitPos = pos.relative(direction)
            val belowState = level.getBlockState(fruitPos.below())

            if (level.getBlockState(fruitPos).isAir &&
                (belowState.`is`(Blocks.FARMLAND) || belowState.`is`(BlockTags.DIRT))
            ) {
                level.setBlockAndUpdate(fruitPos, fruitBlock.defaultBlockState())
                level.setBlockAndUpdate(
                    pos,
                    attachedStemBlock.defaultBlockState()
                        .setValue(HorizontalDirectionalBlock.FACING, direction)
                )
            }
        }
    }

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

    override fun isValidBonemealTarget(
        level: LevelReader,
        pos: BlockPos,
        state: BlockState,
    ): Boolean = state.getValue(StemBlock.AGE) != 7

    override fun isBonemealSuccess(
        level: Level,
        random: RandomSource,
        pos: BlockPos,
        state: BlockState,
    ): Boolean = true

    override fun performBonemeal(
        level: ServerLevel,
        random: RandomSource,
        pos: BlockPos,
        state: BlockState,
    ) {
        val age = min(7, state.getValue(StemBlock.AGE) + Mth.nextInt(level.random, 2, 5))
        val newState = state.setValue(StemBlock.AGE, age)

        level.setBlock(pos, newState, 2)

        if (age == 7) {
            newState.randomTick(level, pos, level.random)
        }
    }

    override fun createBlockStateDefinition(builder: StateDefinition.Builder<Block, BlockState>) {
        builder.add(StemBlock.AGE)
    }

    companion object {
        val CODEC: MapCodec<SquashStemBlock> = RecordCodecBuilder.mapCodec { instance ->
            instance.group(
                ResourceKey.codec(Registries.BLOCK)
                    .fieldOf("fruit")
                    .forGetter(SquashStemBlock::fruit),

                ResourceKey.codec(Registries.BLOCK)
                    .fieldOf("attached_stem")
                    .forGetter(SquashStemBlock::attachedStem),

                ResourceKey.codec(Registries.ITEM)
                    .fieldOf("seed")
                    .forGetter(SquashStemBlock::seed),

                propertiesCodec()
            ).apply(instance, ::SquashStemBlock)
        }
    }
}

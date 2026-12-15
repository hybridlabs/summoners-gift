package dev.hybridlabs.summonersgift.block

import com.mojang.serialization.MapCodec
import dev.hybridlabs.hapi.tag.HAPIBlockTags
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.state.pattern.BlockInWorld
import net.minecraft.world.level.block.state.pattern.BlockPattern
import net.minecraft.world.level.block.state.pattern.BlockPatternBuilder
import net.minecraft.world.level.block.state.predicate.BlockStatePredicate

open class SquashBlock(properties: Properties) : Block(properties) {

    override fun codec(): MapCodec<out SquashBlock> = CODEC

    private fun getOrCreateWaxGolemBase(): BlockPattern =
        waxGolemBase ?: BlockPatternBuilder.start()
            .aisle(" ", "#", "#")
            .where('#', BlockInWorld.hasState(BlockStatePredicate.forBlock(Blocks.HONEYCOMB_BLOCK)))
            .build()
            .also { waxGolemBase = it }

    private fun getOrCreateWaxGolemFull(): BlockPattern =
        waxGolemFull ?: BlockPatternBuilder.start()
            .aisle("^", "#", "#")
            .where('^', BlockInWorld.hasState(BlockStatePredicate.forBlock(this)))
            .where('#', BlockInWorld.hasState(BlockStatePredicate.forBlock(Blocks.HONEYCOMB_BLOCK)))
            .build()
            .also { waxGolemFull = it }

    private fun getOrCreateScarecrowBase(): BlockPattern =
        scarecrowBase ?: BlockPatternBuilder.start()
            .aisle(" ", "#", "#")
            .where('#', BlockInWorld.hasState(BlockStatePredicate.forBlock(Blocks.HAY_BLOCK)))
            .build()
            .also { scarecrowBase = it }

    private fun getOrCreateScarecrowFull(): BlockPattern =
        scarecrowFull ?: BlockPatternBuilder.start()
            .aisle("^", "#", "#")
            .where('^', BlockInWorld.hasState(BlockStatePredicate.forBlock(this)))
            .where('#', BlockInWorld.hasState(BlockStatePredicate.forBlock(Blocks.HAY_BLOCK)))
            .build()
            .also { scarecrowFull = it }

    private fun getOrCreateTikiTotemBase(): BlockPattern =
        tikiTotemBase ?: BlockPatternBuilder.start()
            .aisle(" ", "#", "#")
            .where('#', BlockInWorld.hasState(BlockStatePredicate.forBlock(Blocks.HAY_BLOCK)))
            .build()
            .also { tikiTotemBase = it }

    private fun getOrCreateTikiTotemFull(): BlockPattern =
        tikiTotemFull ?: BlockPatternBuilder.start()
            .aisle("^", "#", "#")
            .where('^', BlockInWorld.hasState(BlockStatePredicate.forBlock(this)))
            .where('#', BlockInWorld.hasState(BlockStatePredicate.forBlock(HAPIBlockTags.DRIFTWOOD_LOG)))
            .build()
            .also { tikiTotemFull = it }

    companion object {
        val CODEC: MapCodec<SquashBlock> = simpleCodec(::SquashBlock)

        private var waxGolemBase: BlockPattern? = null
        private var waxGolemFull: BlockPattern? = null

        private var scarecrowBase: BlockPattern? = null
        private var scarecrowFull: BlockPattern? = null

        private var tikiTotemBase: BlockPattern? = null
        private var tikiTotemFull: BlockPattern? = null
    }
}

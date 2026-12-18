package dev.hybridlabs.summonersgift.block

import dev.hybridabs.summonersgift.CommonClass
import dev.hybridabs.summonersgift.Constants
import dev.hybridabs.summonersgift.platform.registration.RegistryObject
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.state.BlockBehaviour.Properties
import java.util.function.Supplier

object SummonersGiftBlocks {

    private val squashKey = blockKey("squash")
    private val squashStemKey = blockKey("squash_stem")
    private val attachedSquashStemKey = blockKey("attached_squash_stem")

    val SQUASH = register("squash") {
        SquashBlock(
            Properties.ofFullCopy(Blocks.PUMPKIN)
        )
    }

    val SQUASH_STEM = register("squash_stem") {
        SquashStemBlock(
            squashKey,
            attachedSquashStemKey,
            itemKey("squash_seeds"),
            Properties.ofFullCopy(Blocks.PUMPKIN_STEM)
        )
    }

    val ATTACHED_SQUASH_STEM = register("attached_squash_stem") {
        AttachedSquashStemBlock(
            squashStemKey,
            squashKey,
            itemKey("squash_seeds"),
            Properties.ofFullCopy(Blocks.PUMPKIN_STEM)
        )
    }

    private fun blockKey(id: String): ResourceKey<Block> =
        ResourceKey.create(
            Registries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, id)
        )

    private fun itemKey(id: String): ResourceKey<Item> =
        ResourceKey.create(
            Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, id)
        )

    fun <T : Block> register(id: String, block: Supplier<T>): RegistryObject<Block> {
        return CommonClass.BLOCKS.register(id, block)
    }
}

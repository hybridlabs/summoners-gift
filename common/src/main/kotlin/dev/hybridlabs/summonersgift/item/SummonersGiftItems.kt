package dev.hybridlabs.summonersgift.item

import dev.hybridabs.summonersgift.CommonClass
import dev.hybridlabs.summonersgift.entity.SummonersGiftEntityTypes
import dev.hybridlabs.summonersgift.platform.Services.PLATFORM
import net.minecraft.world.entity.EntityType
import net.minecraft.world.entity.Mob
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.Item
import net.minecraft.world.item.SpawnEggItem
import net.minecraft.world.level.block.Block
import java.util.function.Supplier

object SummonersGiftItems {

    val CANDELABRA = register("candelabra") {
        SummoningStaffItem(SummonersGiftEntityTypes.SYLVAN.get(), Item.Properties())
    }

    fun register(id: String, item: Supplier<Item>): Supplier<Item> {
        return CommonClass.ITEMS.register(id, item)
    }

    private fun <T : Mob> registerSpawnEgg(
        id: String,
        type: Supplier<EntityType<T>>,
        primaryColor: Int,
        secondaryColor: Int,
    ): Supplier<SpawnEggItem> {
        return PLATFORM.registerSpawnEggItem(id, { type.get() }, primaryColor, secondaryColor)

    }

    fun registerBlockItem(id: String, block: Supplier<Block>): Supplier<Item> {
        return register(id) { BlockItem(block.get(), Item.Properties()) }
    }
}

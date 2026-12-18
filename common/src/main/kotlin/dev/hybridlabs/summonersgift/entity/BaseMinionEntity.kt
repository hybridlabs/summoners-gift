
package dev.hybridlabs.summonersgift.entity

import net.minecraft.server.level.ServerLevel
import net.minecraft.world.entity.AgeableMob
import net.minecraft.world.entity.EntityType
import net.minecraft.world.entity.TamableAnimal
import net.minecraft.world.entity.ai.goal.*
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level

open class BaseMinionEntity(
    type: EntityType<out BaseMinionEntity>,
    world: Level,
) : TamableAnimal(type, world) {

    override fun registerGoals() {
        this.goalSelector.addGoal(1, MeleeAttackGoal(this, 1.0, true))
        this.goalSelector.addGoal(6, FollowOwnerGoal(this, 1.0, 10.0f, 2.0f))
        this.goalSelector.addGoal(7, LookAtPlayerGoal(this, Player::class.java, 6.0f))
        this.goalSelector.addGoal(8, WaterAvoidingRandomStrollGoal(this, 1.0))
        this.goalSelector.addGoal(9, RandomLookAroundGoal(this))

        this.targetSelector.addGoal(1, OwnerHurtByTargetGoal(this))
        this.targetSelector.addGoal(2, OwnerHurtTargetGoal(this))
        this.targetSelector.addGoal(3, HurtByTargetGoal(this))
    }

    override fun isFood(p0: ItemStack): Boolean {
        return false
    }

    override fun getBreedOffspring(
        p0: ServerLevel,
        p1: AgeableMob,
    ): AgeableMob? {
        return null
    }
}

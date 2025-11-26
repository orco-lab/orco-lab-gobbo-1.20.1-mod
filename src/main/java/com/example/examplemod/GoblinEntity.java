package com.example.examplemod;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;

public class GoblinEntity extends TamableAnimal {

    public GoblinEntity(EntityType<? extends GoblinEntity> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        // galleggia nell'acqua
        this.goalSelector.addGoal(1, new FloatGoal(this));
        // segue il suo owner
        this.goalSelector.addGoal(2, new FollowOwnerGoal(this, 1.0D, 3.0F, 2.0F, false));
        // giretto random
        this.goalSelector.addGoal(3, new RandomStrollGoal(this, 1.0D));
        // guarda il player
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    // auto-tame al primo player vicino (così ti segue senza item particolare)
    @Override
    public void tick() {
        super.tick();

        if (!this.level().isClientSide && this.getOwner() == null) {
            List<Player> players = this.level().getEntitiesOfClass(
                    Player.class,
                    this.getBoundingBox().inflate(10.0D)
            );
            if (!players.isEmpty()) {
                this.tame(players.get(0));
            }
        }
    }

    @Override
    public boolean isFood(ItemStack stack) {
        // per ora nessun cibo preferito
        return false;
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob mate) {
        // niente breeding
        return null;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return TamableAnimal.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.30D)
                .add(Attributes.ATTACK_DAMAGE, 3.0D);
    }
}

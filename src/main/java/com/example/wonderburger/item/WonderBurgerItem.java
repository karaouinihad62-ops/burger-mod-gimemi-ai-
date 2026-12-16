package com.example.wonderburger.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.LiteralText;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.Random;

public class WonderBurgerItem extends Item {
    public WonderBurgerItem(Settings settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        ItemStack result = super.finishUsing(stack, world, user);

        if (!world.isClient && user instanceof PlayerEntity) {
            PlayerEntity player = (PlayerEntity) user;
            ServerWorld serverWorld = (ServerWorld) world;
            Random random = player.getRandom();

            // 1. قدرات مؤقتة (30 ثانية = 600 tick)
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 600, 1));
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.JUMP_BOOST, 600, 1));
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 600, 0));

            // 2. تأثيرات بصرية وصوتية
            serverWorld.spawnParticles(
                    ParticleTypes.FIREWORK,
                    player.getX(),
                    player.getY() + 1.2,
                    player.getZ(),
                    35,
                    0.5, 0.7, 0.5,
                    0.08
            );
            serverWorld.spawnParticles(
                    ParticleTypes.PORTAL,
                    player.getX(),
                    player.getY() + 1.0,
                    player.getZ(),
                    40,
                    0.6, 0.8, 0.6,
                    0.15
            );

            world.playSound(
                    null,
                    player.getBlockPos(),
                    SoundEvents.ENTITY_PLAYER_LEVELUP,
                    SoundCategory.PLAYERS,
                    1.0f,
                    1.2f
            );
            world.playSound(
                    null,
                    player.getBlockPos(),
                    SoundEvents.ENTITY_FIREWORK_ROCKET_BLAST,
                    SoundCategory.PLAYERS,
                    0.8f,
                    1.0f
            );

            // 3. مفاجآت عشوائية مضحكة
            int roll = random.nextInt(100);
            if (roll < 30) {
                world.playSound(
                        null,
                        player.getBlockPos(),
                        SoundEvents.ENTITY_HORSE_AMBIENT,
                        SoundCategory.PLAYERS,
                        1.2f,
                        1.4f
                );
                player.sendMessage(new LiteralText("§eيا للغرابة! سمعت صهيل حصان داخل الهامبرغر!"), true);
            } else if (roll < 50) {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.LEVITATION, 40, 1));
                player.sendMessage(new LiteralText("§bالهامبرغر خفيف كالريشة! أنت تطير مؤقتاً!"), true);
            } else if (roll < 70) {
                Vec3d look = player.getRotationVector();
                ArrowEntity funArrow = new ArrowEntity(world, player);
                funArrow.setVelocity(look.x * 2.2, look.y * 2.2 + 0.15, look.z * 2.2);
                funArrow.setDamage(0.0);
                world.spawnEntity(funArrow);
                player.sendMessage(new LiteralText("§aانطلق سهم مرح من الهامبرغر!"), true);
            }
        }

        return result;
    }
}

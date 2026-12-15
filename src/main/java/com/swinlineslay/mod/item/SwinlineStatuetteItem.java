package com.swinlineslay.mod.item;

import com.swinlineslay.mod.entity.PoopProjectileEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;

public class SwinlineStatuetteItem extends Item {
    public SwinlineStatuetteItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        // Забавный звук выстрела
        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.SLIME_SQUISH_SMALL, SoundSource.PLAYERS,
                0.9F, 0.7F + level.getRandom().nextFloat() * 0.6F);

        if (!level.isClientSide) {
            PoopProjectileEntity poop = new PoopProjectileEntity(level, player);
            poop.setItem(new ItemStack(ModItems.FUNNY_POOP.get()));
            poop.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.5F, 1.5F);
            level.addFreshEntity(poop);
        }

        player.getCooldowns().addCooldown(this, 6);
        player.awardStat(Stats.ITEM_USED.get(this));

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.swinlineslay.statuette.line1")
                .withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD));
        tooltip.add(Component.translatable("tooltip.swinlineslay.statuette.line2")
                .withStyle(ChatFormatting.GRAY));
        super.appendHoverText(stack, level, tooltip, flag);
    }
}

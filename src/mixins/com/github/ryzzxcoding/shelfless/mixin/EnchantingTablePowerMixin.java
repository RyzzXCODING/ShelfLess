package com.github.ryzzxcoding.shelfless.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EnchantingTableBlock;

/**
 * Mixin for {@link EnchantingTableBlock} that removes the bookshelf requirement
 * from enchanting tables.
 * <p>
 * {@link EnchantingTableBlock#isValidBookShelf} is the vanilla method that
 * determines whether a position around an enchanting table contributes enchanting
 * power (a bookshelf). By forcing it to always report success, every candidate
 * position counts, so the table always reports the maximum vanilla
 * bookshelf-derived enchanting power - equivalent to fifteen bookshelves, which
 * unlocks enchanting level 30 - regardless of whether any bookshelves are placed.
 * <p>
 * This is server-side logic: the resulting power is synced to the client through
 * the screen handler properties, so no client-side change is required. No other
 * vanilla behaviour (XP costs, enchantment selection, compatibility, etc.) is
 * altered.
 */
@Mixin(EnchantingTableBlock.class)
public class EnchantingTablePowerMixin {
    /**
     * Forces every candidate bookshelf position to count as an enchanting power
     * provider, making the bookshelf-derived enchanting power independent of the
     * actual bookshelf placement.
     */
    @Inject(
        method = "isValidBookShelf",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void shelfless$alwaysProvideEnchantingPower(
        Level world,
        BlockPos pos,
        BlockPos offset,
        CallbackInfoReturnable<Boolean> cir
    ) {
        cir.setReturnValue(true);
        cir.cancel();
    }
}

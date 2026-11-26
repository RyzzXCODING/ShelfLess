package com.github.ryzzxcoding.shelfless;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.api.ModInitializer;

/**
 * ShelfLess - removes the bookshelf requirement from enchanting tables.
 * <p>
 * The enchanting table offers its normal maximum vanilla enchanting power
 * (including level 30) even when no bookshelves are placed. All other vanilla
 * enchanting behaviour (XP costs, enchantment selection, compatibility, etc.)
 * is left untouched.
 */
public class ShelfLessMod implements ModInitializer {
    public static final String MOD_ID = "shelf_less";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("ShelfLess v1.0.0 initialized - bookshelf requirement removed from enchanting tables");
    }
}

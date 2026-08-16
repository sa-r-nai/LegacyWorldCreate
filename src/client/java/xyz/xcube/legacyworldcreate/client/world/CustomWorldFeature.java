package xyz.xcube.legacyworldcreate.client.world;

import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public enum CustomWorldFeature {
    DIRT(Blocks.DIRT, 33, 10, 0, 256),
    GRAVEL(Blocks.GRAVEL, 33, 8, 0, 256),
    GRANITE(Blocks.GRANITE, 33, 10, 0, 256),
    DIORITE(Blocks.DIORITE, 33, 10, 0, 256),
    ANDESITE(Blocks.ANDESITE, 33, 10, 0, 256),
    COAL_ORE(Blocks.COAL_ORE, 17, 20, 0, 128),
    IRON_ORE(Blocks.IRON_ORE, 9, 20, 0, 64),
    GOLD_ORE(Blocks.GOLD_ORE, 9, 2, 0, 32),
    REDSTONE_ORE(Blocks.REDSTONE_ORE, 8, 8, 0, 16),
    DIAMOND_ORE(Blocks.DIAMOND_ORE, 8, 1, 0, 16),
    LAPIS_ORE(Blocks.LAPIS_ORE, 7, 1, 0, 32),
    EMERALD_ORE(Blocks.EMERALD_ORE, 1, 11, 4, 32),
    COPPER_ORE(Blocks.COPPER_ORE, 10, 16, 0, 96),
    DEEPSLATE_COAL_ORE(Blocks.DEEPSLATE_COAL_ORE, 17, 20, -64, 0),
    DEEPSLATE_IRON_ORE(Blocks.DEEPSLATE_IRON_ORE, 9, 20, -64, 0),
    DEEPSLATE_COPPER_ORE(Blocks.DEEPSLATE_COPPER_ORE, 10, 16, -64, 0),
    DEEPSLATE_GOLD_ORE(Blocks.DEEPSLATE_GOLD_ORE, 9, 2, -64, 0),
    DEEPSLATE_REDSTONE_ORE(Blocks.DEEPSLATE_REDSTONE_ORE, 8, 8, -64, 0),
    DEEPSLATE_DIAMOND_ORE(Blocks.DEEPSLATE_DIAMOND_ORE, 8, 1, -64, 0),
    DEEPSLATE_LAPIS_ORE(Blocks.DEEPSLATE_LAPIS_ORE, 7, 1, -64, 0),
    DEEPSLATE_EMERALD_ORE(Blocks.DEEPSLATE_EMERALD_ORE, 1, 11, -64, 0),
    ANCIENT_DEBRIS(Blocks.ANCIENT_DEBRIS, 3, 2, 8, 22);

    private final Block block;
    private final CustomWorldSettings.FeatureSettings defaults;

    CustomWorldFeature(final Block block, final int size, final int tries, final int minHeight, final int maxHeight) {
        this.block = block;
        this.defaults = new CustomWorldSettings.FeatureSettings(size, tries, minHeight, maxHeight);
    }

    public Block block() {
        return this.block;
    }

    public Component displayName() {
        return this.block.getName();
    }

    public CustomWorldSettings.FeatureSettings defaults() {
        return this.defaults;
    }
}

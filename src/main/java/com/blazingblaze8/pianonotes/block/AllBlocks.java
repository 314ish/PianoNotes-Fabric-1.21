package com.blazingblaze8.pianonotes.block;

import com.blazingblaze8.pianonotes.PianoNotes;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class AllBlocks {

    // TODO: maybe add custom break and place sounds that are different from wood
    public static final Block PIANO_BLOCK = registerBlock(
            "piano_block",
            new PianoBlock(
                    AbstractBlock.Settings.create().mapColor(MapColor.DARK_AQUA).sounds(BlockSoundGroup.WOOD).strength(0.9f).burnable()
            )
    );

    public static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(PianoNotes.MOD_ID, name), block);
    }


    public static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(PianoNotes.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }


    public static void registerAllBlocks() {
        PianoNotes.LOGGER.info("Registering all of the blocks for " + PianoNotes.MOD_ID);


        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {
            entries.add(AllBlocks.PIANO_BLOCK);
        });
    }

}

package lunaastryx.rearchambers.block;

import lunaastryx.rearchambers.Rearchambers;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.CarpetBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {

    public static final Block PALE_MOSS_BLOCK = registerBlock("pale_moss_block",
            new Block(FabricBlockSettings.copyOf(Blocks.MOSS_BLOCK)));
    public static final Block PALE_MOSS_CARPET = registerBlock("pale_moss_carpet",
            new CarpetBlock(FabricBlockSettings.copyOf(Blocks.MOSS_CARPET)));



    public static void addBlocksToNaturalTabItemGroup(FabricItemGroupEntries entries) {
        entries.add(ModBlocks.PALE_MOSS_BLOCK);
        entries.add(PALE_MOSS_CARPET);
    }

    public static void addBlocksToBuildingBlocksTabItemGroup(FabricItemGroupEntries entries) {

    }

    //das ist damit das Zeug was wir machen überhaupt funktioniert
    public static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
            return Registry.register(Registries.BLOCK, new Identifier(Rearchambers.MOD_ID, name), block);
    }

    private static Item registerBlockItem(String name, Block block) {
        return Registry.register(Registries.ITEM, new Identifier(Rearchambers.MOD_ID, name),
            new BlockItem(block, new FabricItemSettings()));
    }

    public static void registerModBlocks() {
        Rearchambers.LOGGER.info("Registering Mod Blocks for " + Rearchambers.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(ModBlocks::addBlocksToNaturalTabItemGroup);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(ModBlocks::addBlocksToBuildingBlocksTabItemGroup);
    }

}

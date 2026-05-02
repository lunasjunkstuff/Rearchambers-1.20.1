package lunaastryx.rearchambers.datagen;

import lunaastryx.rearchambers.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput dataOutput) {
        super(dataOutput);
    }

    @Override
    public void generate() {
        addDrop(ModBlocks.PALE_MOSS_BLOCK);
        addDrop(ModBlocks.PALE_MOSS_CARPET);

        addDrop(ModBlocks.CLOSED_EYEBLOSSOM);
        addPottedPlantDrops(ModBlocks.CLOSED_POTTED_EYEBLOSSOM);
        addDrop(ModBlocks.OPEN_EYEBLOSSOM);
        addPottedPlantDrops(ModBlocks.OPEN_POTTED_EYEBLOSSOM);
    }
}

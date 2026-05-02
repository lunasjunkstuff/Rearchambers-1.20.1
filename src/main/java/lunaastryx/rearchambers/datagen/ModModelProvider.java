package lunaastryx.rearchambers.datagen;

import lunaastryx.rearchambers.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        //das erklär ich dir lieber selbst👀
        blockStateModelGenerator.registerWoolAndCarpet(ModBlocks.PALE_MOSS_BLOCK, ModBlocks.PALE_MOSS_CARPET);

        blockStateModelGenerator.registerFlowerPotPlant(ModBlocks.CLOSED_EYEBLOSSOM, ModBlocks.CLOSED_POTTED_EYEBLOSSOM, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerFlowerPotPlant(ModBlocks.OPEN_EYEBLOSSOM, ModBlocks.OPEN_POTTED_EYEBLOSSOM, BlockStateModelGenerator.TintType.NOT_TINTED);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        //itemModelGenerator.register(ModItems.VENOMSHANK, Models.HANDHELD);
        //itemModelGenerator.register(ModItems.RANDOMITEM, Models.GENERATED);
    }
}

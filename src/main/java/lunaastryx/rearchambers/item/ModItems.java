package lunaastryx.rearchambers.item;

import lunaastryx.rearchambers.Rearchambers;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {



    //beachte das einfach ned
    public static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(Rearchambers.MOD_ID, name), item);
    }

    public static void registerModItems() {
        Rearchambers.LOGGER.info("Registering Mod Items for " + Rearchambers.MOD_ID);
    }
}

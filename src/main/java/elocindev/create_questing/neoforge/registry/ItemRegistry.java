package elocindev.create_questing.neoforge.registry;

import elocindev.create_questing.neoforge.CreateQuesting;
import elocindev.create_questing.neoforge.item.QuestBlueprint;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemRegistry {
    public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(Registries.ITEM, CreateQuesting.MODID);

    public static final DeferredHolder<Item, Item> BLUEPRINT = REGISTRY.register("blueprint", () -> new QuestBlueprint());
}

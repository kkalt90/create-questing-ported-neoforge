package elocindev.create_questing.neoforge.client;

import elocindev.create_questing.neoforge.CreateQuesting;
import elocindev.create_questing.neoforge.theme.ThemeSetup;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.event.AddPackFindersEvent;

public class CreateQuestingClient {
    public static void init(IEventBus bus) {
        bus.addListener(CreateQuestingClient::setup);
        bus.addListener(CreateQuestingClient::addPackFinders);
    }

    private static void setup(FMLClientSetupEvent event) {
        ThemeSetup.setup();
    }

    private static void addPackFinders(AddPackFindersEvent event) {
        event.addPackFinders(
                ResourceLocation.fromNamespaceAndPath(CreateQuesting.MODID, "quest_shapes"),
                PackType.CLIENT_RESOURCES,
                Component.literal("Create Styled Quest Shapes"),
                PackSource.BUILT_IN,
                false,
                Pack.Position.TOP);
    }
}

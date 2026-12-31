package elocindev.create_questing.neoforge;

import com.mojang.logging.LogUtils;
import elocindev.create_questing.neoforge.client.CreateQuestingClient;
import elocindev.create_questing.neoforge.config.ConfigEntries;
import elocindev.create_questing.neoforge.registry.ItemRegistry;
import elocindev.necronomicon.api.config.v1.NecConfigAPI;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;

@Mod(CreateQuesting.MODID)
public class CreateQuesting {
    public static final String MODID = "create_questing";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static ConfigEntries Config;

    public CreateQuesting(IEventBus bus) {
        ItemRegistry.REGISTRY.register(bus);
        bus.addListener(this::setup);
        bus.addListener(this::addToCreativeTab);

        if (FMLEnvironment.dist == Dist.CLIENT) {
            CreateQuestingClient.init(bus);
        }
    }

    private void setup(FMLCommonSetupEvent event) {
        NecConfigAPI.registerConfig(ConfigEntries.class);
        Config = ConfigEntries.INSTANCE;
        LOGGER.info("Loaded Create Questing Config");
    }

    private void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ItemRegistry.BLUEPRINT.get());
        }
    }
}

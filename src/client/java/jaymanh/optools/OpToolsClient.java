package jaymanh.optools;

import jaymanh.optools.GUI.Screen.RefineryScreenHandler;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(value = OpTools.MOD_ID, dist = Dist.CLIENT)
public class OpToolsClient {
    public OpToolsClient(IEventBus modEventBus) {
        modEventBus.addListener(this::registerScreens);
    }

    private void registerScreens(RegisterEvent event) {
        event.register(
                ClientRegistries.MENU_SCREEN,
                Identifier.fromNamespaceAndPath(OpTools.MOD_ID, "refinery"),
                () -> (MenuScreens.ScreenConstructor<RefineryScreenHandler, RefineryScreen>) RefineryScreen::new
        );
    }
}

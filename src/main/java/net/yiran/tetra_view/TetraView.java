package net.yiran.tetra_view;

import com.mojang.logging.LogUtils;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.slf4j.Logger;

@Mod(value = TetraView.MODID, dist = Dist.CLIENT)
public class TetraView {
    public static final String MODID = "tetra_view";
    private static final Logger LOGGER = LogUtils.getLogger();

    public TetraView(IEventBus modEventBus, ModContainer context) {
        context.registerConfig(ModConfig.Type.CLIENT, Config.SPEC);
        modEventBus.addListener(this::regKey);

        Handler.init();
    }

    public void regKey(RegisterKeyMappingsEvent event) {
        event.register(KeyMappings.VIEW);
        event.register(KeyMappings.STORE);
    }
}

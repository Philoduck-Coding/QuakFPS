package ninja.duckspace.quackfps;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class QuackFpsClient implements ClientModInitializer {
    private static boolean sichtbar = true;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category kategorie = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath("quackfps", "main"));
        KeyMapping taste = KeyMappingHelper.registerKeyMapping(
                new KeyMapping("key.quackfps.toggle", InputConstants.KEY_O, kategorie));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (taste.consumeClick()) {
                sichtbar = !sichtbar;
            }
        });

        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("quackfps", "fps"),
                (grafik, delta) -> {
                    Minecraft mc = Minecraft.getInstance();
                    // Nur für 26.1.x: mc.options.hideGui || mc.screen != null
                    if (!sichtbar || mc.gui.hud.isHidden() || mc.gui.screen() != null) return;
                    grafik.text(mc.font, "FPS: " + mc.getFps(), 5, 5, 0xFFFFFFFF, true);
                });
    }
}

package dev.loya.client;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class HudOverlay {
    private static final int ACCENT = 0xFFB9F36A;
    private static final int BACKGROUND = 0xB914171B;
    private static boolean visible = true;

    public static void register() {
        HudElementRegistry.addLast(Identifier.of(LoyaClient.MOD_ID, "hud"), HudOverlay::render);
    }

    public static void toggle() {
        visible = !visible;
    }

    private static void render(DrawContext context, net.minecraft.client.render.RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!visible || client.player == null || client.options.hudHidden) return;

        int x = 8;
        int y = 8;
        panel(context, x, y, 112, 42);
        context.fill(x + 8, y + 8, x + 10, y + 34, ACCENT);
        context.drawTextWithShadow(client.textRenderer, Text.literal("LOYA"), x + 16, y + 8, 0xFFFFFFFF);
        context.drawTextWithShadow(client.textRenderer, Text.literal("1.21.11"), x + 16, y + 21, 0xFF9AA4AE);

        String fps = client.getCurrentFps() + " FPS";
        int fpsWidth = client.textRenderer.getWidth(fps);
        panel(context, x, y + 48, fpsWidth + 18, 20);
        context.drawTextWithShadow(client.textRenderer, Text.literal(fps), x + 9, y + 54, ACCENT);

        int activeY = y + 74;
        for (ModuleManager.Module module : ModuleManager.all()) {
            if (!module.enabled) continue;
            int textWidth = client.textRenderer.getWidth(module.name);
            panel(context, x, activeY, textWidth + 20, 18);
            context.fill(x + 6, activeY + 5, x + 8, activeY + 13, ACCENT);
            context.drawTextWithShadow(client.textRenderer, Text.literal(module.name),
                    x + 13, activeY + 5, 0xFFE7EBEF);
            activeY += 21;
        }
    }

    private static void panel(DrawContext context, int x, int y, int width, int height) {
        context.fill(x + 4, y, x + width - 4, y + height, BACKGROUND);
        context.fill(x, y + 4, x + width, y + height - 4, BACKGROUND);
        context.fill(x + 2, y + 2, x + width - 2, y + height - 2, BACKGROUND);
    }

    private HudOverlay() {}
}

package dev.loya.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.Locale;

public final class ClickGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 132;
    private static final int PANEL_GAP = 8;
    private static final int HEADER_HEIGHT = 27;
    private static final int ROW_HEIGHT = 22;
    private static final int ACCENT = 0xFFB9F36A;
    private static final int PANEL = 0xF014171B;
    private static final int MUTED = 0xFF818B96;

    private String search = "";
    private boolean typingSearch;

    public ClickGuiScreen() {
        super(Text.literal("Loya ClickGUI"));
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0x9906090D);

        int totalWidth = ModuleManager.Category.values().length * PANEL_WIDTH
                + (ModuleManager.Category.values().length - 1) * PANEL_GAP;
        int left = (width - totalWidth) / 2;
        int top = Math.max(28, (height - 310) / 2);

        drawTopBar(context, left, top - 42, totalWidth);

        for (int i = 0; i < ModuleManager.Category.values().length; i++) {
            ModuleManager.Category category = ModuleManager.Category.values()[i];
            int x = left + i * (PANEL_WIDTH + PANEL_GAP);
            drawPanel(context, category, x, top, mouseX, mouseY);
        }

        super.render(context, mouseX, mouseY, delta);
    }

    private void drawTopBar(DrawContext context, int x, int y, int totalWidth) {
        rounded(context, x, y, totalWidth, 32, 7, 0xF014171B);
        context.fill(x + 10, y + 7, x + 12, y + 25, ACCENT);
        context.drawTextWithShadow(textRenderer, Text.literal("LOYA"), x + 19, y + 11, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, Text.literal("CLIENT"), x + 58, y + 11, MUTED);
        String status = ModuleManager.enabledCount() + " ENABLED";
        context.drawTextWithShadow(textRenderer, Text.literal(status), x + totalWidth - 212, y + 11, ACCENT);
        int searchX = x + totalWidth - 112;
        rounded(context, searchX, y + 5, 104, 22, 5, 0xFF252B31);
        String query = search.isEmpty() ? "Search  (Ctrl+F)" : search;
        int queryColor = search.isEmpty() ? MUTED : 0xFFE7EBEF;
        context.drawTextWithShadow(textRenderer, Text.literal(query), searchX + 7, y + 12, queryColor);
    }

    private void drawPanel(DrawContext context, ModuleManager.Category category,
                           int x, int y, int mouseX, int mouseY) {
        var modules = ModuleManager.in(category).stream()
                .filter(module -> search.isBlank()
                        || module.name.toLowerCase(Locale.ROOT).contains(search.toLowerCase(Locale.ROOT)))
                .toList();

        int panelHeight = HEADER_HEIGHT + 9 + modules.size() * ROW_HEIGHT + 10;
        rounded(context, x, y, PANEL_WIDTH, panelHeight, 7, PANEL);
        context.fill(x + 1, y + 1, x + PANEL_WIDTH - 1, y + HEADER_HEIGHT, 0xFF1C2127);
        context.fill(x + 10, y + 9, x + 12, y + 20, ACCENT);
        context.drawTextWithShadow(textRenderer, Text.literal(category.title.toUpperCase(Locale.ROOT)),
                x + 19, y + 10, 0xFFE7EBEF);
        context.drawTextWithShadow(textRenderer, Text.literal(String.valueOf(modules.size())),
                x + PANEL_WIDTH - 18, y + 10, MUTED);

        int rowY = y + HEADER_HEIGHT + 7;
        for (ModuleManager.Module module : modules) {
            boolean hovered = mouseX >= x + 6 && mouseX <= x + PANEL_WIDTH - 6
                    && mouseY >= rowY && mouseY < rowY + ROW_HEIGHT - 2;
            if (module.enabled) {
                rounded(context, x + 6, rowY, PANEL_WIDTH - 12, ROW_HEIGHT - 2, 4, 0xFF252D29);
                context.fill(x + 6, rowY + 4, x + 8, rowY + ROW_HEIGHT - 6, ACCENT);
            } else if (hovered) {
                rounded(context, x + 6, rowY, PANEL_WIDTH - 12, ROW_HEIGHT - 2, 4, 0xFF22272D);
            }

            int color = module.enabled ? ACCENT : (hovered ? 0xFFFFFFFF : 0xFFB0B7BF);
            context.drawTextWithShadow(textRenderer, Text.literal(module.name),
                    x + 14, rowY + 6, color);

            int dotColor = module.enabled ? ACCENT : 0xFF515A64;
            context.fill(x + PANEL_WIDTH - 17, rowY + 9, x + PANEL_WIDTH - 12, rowY + 14, dotColor);
            rowY += ROW_HEIGHT;
        }
    }

    private void rounded(DrawContext context, int x, int y, int w, int h, int radius, int color) {
        context.fill(x + radius, y, x + w - radius, y + h, color);
        context.fill(x, y + radius, x + w, y + h - radius, color);
        context.fill(x + 1, y + 1, x + radius, y + radius, color);
        context.fill(x + w - radius, y + 1, x + w - 1, y + radius, color);
        context.fill(x + 1, y + h - radius, x + radius, y + h - 1, color);
        context.fill(x + w - radius, y + h - radius, x + w - 1, y + h - 1, color);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            int totalWidth = ModuleManager.Category.values().length * PANEL_WIDTH
                    + (ModuleManager.Category.values().length - 1) * PANEL_GAP;
            int left = (width - totalWidth) / 2;
            int top = Math.max(28, (height - 310) / 2);
            int searchX = left + totalWidth - 112;
            if (mouseX >= searchX && mouseX <= searchX + 104
                    && mouseY >= top - 37 && mouseY <= top - 15) {
                typingSearch = true;
                return true;
            }

            for (int i = 0; i < ModuleManager.Category.values().length; i++) {
                ModuleManager.Category category = ModuleManager.Category.values()[i];
                int x = left + i * (PANEL_WIDTH + PANEL_GAP);
                int rowY = top + HEADER_HEIGHT + 7;
                for (ModuleManager.Module module : ModuleManager.in(category)) {
                    boolean visible = search.isBlank()
                            || module.name.toLowerCase(Locale.ROOT).contains(search.toLowerCase(Locale.ROOT));
                    if (visible && mouseX >= x + 6 && mouseX <= x + PANEL_WIDTH - 6
                            && mouseY >= rowY && mouseY < rowY + ROW_HEIGHT - 2) {
                        module.enabled = !module.enabled;
                        return true;
                    }
                    if (visible) rowY += ROW_HEIGHT;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == 256) {
            close();
            return true;
        }
        if (keyCode == 70 && (modifiers & 2) != 0) {
            typingSearch = true;
            return true;
        }
        if (typingSearch && keyCode == 259 && !search.isEmpty()) {
            search = search.substring(0, search.length() - 1);
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (typingSearch && !Character.isISOControl(chr)) {
            search += chr;
            return true;
        }
        return super.charTyped(chr, modifiers);
    }
}

package dev.stormmenu;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public final class StormMenuScreen extends Screen {
    private static final int PANEL_W = 430;
    private static final int PANEL_H = 270;
    private static final List<String> CATEGORIES =
            List.of("Combat", "Movement", "Render", "Player", "Misc");

    private int selectedCategory = 2;
    private String search = "";
    private final boolean[] enabled = new boolean[8];

    private static final String[][] MODULES = {
            {"Auto Clicker", "Reach Display", "Crosshair"},
            {"Sprint", "Toggle Sneak", "Keystrokes"},
            {"Fullbright", "Coordinates", "FPS"},
            {"Armor Status", "Item Counter", "Free Look"},
            {"Zoom", "Weather", "Time"}
    };

    public StormMenuScreen() {
        super(Text.literal("STORM MENU"));
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        int left = (width - PANEL_W) / 2;
        int top = (height - PANEL_H) / 2;

        // Main glass-style panel and header
        ctx.fill(left, top, left + PANEL_W, top + PANEL_H, 0xE9151925);
        ctx.fill(left, top, left + PANEL_W, top + 3, 0xFF8B72FF);
        ctx.fill(left + 1, top + 1, left + PANEL_W - 1, top + 42, 0xCC22283A);
        ctx.drawText(textRenderer, "STORM MENU", left + 18, top + 15, 0xFFFFFFFF, false);
        ctx.drawText(textRenderer, "ONE CLIENT INSPIRED  •  FABRIC", left + PANEL_W - 18 - textRenderer.getWidth("ONE CLIENT INSPIRED  •  FABRIC"), top + 17, 0xFF9DA8C2, false);

        // Sidebar
        ctx.fill(left + 1, top + 43, left + 116, top + PANEL_H - 1, 0xAA111622);
        for (int i = 0; i < CATEGORIES.size(); i++) {
            int y = top + 59 + i * 37;
            boolean active = i == selectedCategory;
            if (active) {
                ctx.fill(left + 9, y - 7, left + 108, y + 19, 0xFF393452);
                ctx.fill(left + 9, y - 7, left + 12, y + 19, 0xFF9B83FF);
            }
            ctx.drawText(textRenderer, CATEGORIES.get(i), left + 20, y, active ? 0xFFFFFFFF : 0xFFADB6CA, false);
        }

        // Search field
        int contentX = left + 133;
        ctx.fill(contentX, top + 55, left + PANEL_W - 18, top + 81, 0xFF252C3D);
        ctx.drawText(textRenderer, search.isEmpty() ? "Search modules..." : search,
                contentX + 10, top + 64, 0xFFB9C3D8, false);

        // Module tiles
        String[] modules = MODULES[selectedCategory];
        for (int i = 0; i < modules.length; i++) {
            int col = i % 2;
            int row = i / 2;
            int x = contentX + col * 137;
            int y = top + 96 + row * 48;
            ctx.fill(x, y, x + 126, y + 38, 0xFF252C3D);
            ctx.drawText(textRenderer, modules[i], x + 9, y + 8, 0xFFE8ECF5, false);
            boolean on = enabled[(selectedCategory + i) % enabled.length];
            ctx.fill(x + 96, y + 12, x + 116, y + 25, on ? 0xFF8B72FF : 0xFF555E70);
            ctx.fill(x + (on ? 106 : 97), y + 13, x + (on ? 115 : 106), y + 24, 0xFFFFFFFF);
        }

        ctx.drawText(textRenderer, "Right Shift  •  Close menu", left + 18,
                top + PANEL_H - 19, 0xFF7F8AA3, false);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() != 0) return super.mouseClicked(click, doubled);
        double mouseX = click.x();
        double mouseY = click.y();

        int left = (width - PANEL_W) / 2;
        int top = (height - PANEL_H) / 2;

        for (int i = 0; i < CATEGORIES.size(); i++) {
            int y = top + 59 + i * 37;
            if (mouseX >= left + 9 && mouseX <= left + 108 &&
                    mouseY >= y - 7 && mouseY <= y + 19) {
                selectedCategory = i;
                return true;
            }
        }

        int contentX = left + 133;
        String[] modules = MODULES[selectedCategory];
        for (int i = 0; i < modules.length; i++) {
            int col = i % 2;
            int row = i / 2;
            int x = contentX + col * 137;
            int y = top + 96 + row * 48;
            if (mouseX >= x && mouseX <= x + 126 && mouseY >= y && mouseY <= y + 38) {
                int index = (selectedCategory + i) % enabled.length;
                enabled[index] = !enabled[index];
                return true;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        int keyCode = input.getKeycode();
        if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_RIGHT_SHIFT) {
            close();
            return true;
        }
        if (keyCode == GLFW.GLFW_KEY_BACKSPACE && !search.isEmpty()) {
            search = search.substring(0, search.length() - 1);
            return true;
        }
        return super.keyPressed(input);
    }

    @Override
    public boolean charTyped(CharInput input) {
        if (input.isValidChar() && search.length() < 24) {
            search += input.asString();
            return true;
        }
        return super.charTyped(input);
    }
}

package com.kral.vapestyle;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import java.util.LinkedHashMap;
import java.util.Map;

public final class VapeMenuScreen extends Screen {
    private static final String[] CATEGORIES = {"Combat", "Blatant", "Render", "Utility", "World", "Other", "Settings", "Friends", "Search", "Profiles", "Macros", "Duel Info", "Text GUI", "Rearview"};
    private static final Map<String, Boolean> STATES = new LinkedHashMap<>();
    private String selected = "Combat";

    public VapeMenuScreen() { super(Component.literal("VapeStyle Client")); }

    @Override
    protected void init() {
        int left = Math.max(8, (width - 720) / 2);
        int top = Math.max(28, (height - 330) / 2);
        int categoryY = top + 38;
        for (String category : CATEGORIES) {
            final String value = category;
            addRenderableWidget(Button.builder(Component.literal(category), b -> {
                selected = value;
                rebuildWidgets();
            }).bounds(left + 10, categoryY, 105, 20).build());
            categoryY += 22;
        }
        String[] modules = modulesFor(selected);
        int x = left + 135;
        int y = top + 48;
        for (String module : modules) {
            boolean enabled = STATES.getOrDefault(module, false);
            addRenderableWidget(Button.builder(Component.literal((enabled ? "[ON] " : "[OFF] ") + module), b -> {
                STATES.put(module, !STATES.getOrDefault(module, false));
                rebuildWidgets();
            }).bounds(x, y, 150, 22).build());
            y += 25;
            if (y > top + 300) { y = top + 48; x += 160; }
        }
    }

    private String[] modulesFor(String category) {
        return switch (category) {
            case "Combat" -> new String[]{"AutoClicker (demo toggle)", "AimAssist (demo toggle)", "Reach (display only)"};
            case "Blatant" -> new String[]{"Sprint", "Velocity (display only)", "Scaffold (display only)"};
            case "Render" -> new String[]{"Fullbright (display only)", "ESP (display only)", "Tracers (display only)", "NameTags"};
            case "Utility" -> new String[]{"ArmorSwitch", "AutoTool", "AutoHeal"};
            case "World" -> new String[]{"ChestSteal", "FastPlace", "Freecam (display only)"};
            case "Other" -> new String[]{"Anti-AFK", "SelfDestruct"};
            default -> new String[]{"Color", "Friends list", "Profiles", "Search", "Macros", "Text GUI", "Rearview"};
        };
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        renderBackground(g, mouseX, mouseY, delta);
        int left = Math.max(8, (width - 720) / 2);
        int top = Math.max(28, (height - 330) / 2);
        g.fill(left, top, left + 720, top + 330, 0xE8101218);
        g.fill(left, top, left + 720, top + 28, 0xFF171B24);
        g.drawCenteredString(font, "VapeStyle Client  •  " + selected, left + 360, top + 9, 0xFFFFFFFF);
        g.drawString(font, "Sağ Shift: menüyü kapat", left + 565, top + 305, 0xFFAAAAAA);
        super.render(g, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}

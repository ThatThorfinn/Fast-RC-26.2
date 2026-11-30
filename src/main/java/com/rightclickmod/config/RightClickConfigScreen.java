package com.rightclickmod.config;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class RightClickConfigScreen extends Screen {
    private final Screen parent;
    private Button enabledButton, delayButton, screensButton;

    public RightClickConfigScreen(Screen parent) {
        super(Component.literal("RightClickMod Settings"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int cx = this.width / 2, y = this.height / 2 - 70;
        enabledButton = addRenderableWidget(Button.builder(Component.empty(), b -> {
            RightClickConfig.INSTANCE.enableFastRightClick = !RightClickConfig.INSTANCE.enableFastRightClick;
            RightClickConfig.save(); refreshLabels();
        }).bounds(cx - 140, y, 280, 20).build());
        delayButton = addRenderableWidget(Button.builder(Component.empty(), b -> {
            int d = RightClickConfig.INSTANCE.clickDelayTicks + 1;
            RightClickConfig.INSTANCE.clickDelayTicks = d > 10 ? 1 : d;
            RightClickConfig.save(); refreshLabels();
        }).bounds(cx - 140, y + 26, 280, 20).build());
        screensButton = addRenderableWidget(Button.builder(Component.empty(), b -> {
            RightClickConfig.INSTANCE.workInScreens = !RightClickConfig.INSTANCE.workInScreens;
            RightClickConfig.save(); refreshLabels();
        }).bounds(cx - 140, y + 52, 280, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Reset Defaults"), b -> {
            RightClickConfig.resetDefaults(); refreshLabels();
        }).bounds(cx - 140, y + 90, 136, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Done"), b -> onClose())
                .bounds(cx + 4, y + 90, 136, 20).build());
        refreshLabels();
    }

    private void refreshLabels() {
        RightClickConfig c = RightClickConfig.INSTANCE;
        enabledButton.setMessage(Component.literal("Fast Right Click: ")
                .append(Component.literal(c.enableFastRightClick ? "ON" : "OFF")
                        .withStyle(c.enableFastRightClick ? ChatFormatting.GREEN : ChatFormatting.RED, ChatFormatting.BOLD)));
        delayButton.setMessage(Component.literal(String.format("Click Delay: %d tick%s (%.1f clicks/sec)",
                c.clickDelayTicks, c.clickDelayTicks == 1 ? "" : "s", 20.0f / c.clickDelayTicks))
                .withStyle(ChatFormatting.YELLOW));
        screensButton.setMessage(Component.literal("Work In GUIs: ")
                .append(Component.literal(c.workInScreens ? "ENABLED" : "DISABLED")
                        .withStyle(c.workInScreens ? ChatFormatting.GREEN : ChatFormatting.RED, ChatFormatting.BOLD)));
    }

    @Override
    public void onClose() {
        this.minecraft.gui.setScreen(parent);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
        g.fillGradient(0, 0, this.width, this.height, 0xE0101010, 0xE0202020);
        super.extractRenderState(g, mouseX, mouseY, delta);
        center(g, Component.literal("RightClickMod Settings").withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD), this.height / 2 - 100, 0xFFFFFFFF);
        center(g, Component.literal("Click delay button cycles from 1 to 10 ticks.").withStyle(ChatFormatting.GRAY), this.height / 2 + 84, 0xFFBBBBBB);
    }

    private void center(GuiGraphicsExtractor g, Component text, int y, int color) {
        g.text(this.font, text, this.width / 2 - this.font.width(text) / 2, y, color, true);
    }
}

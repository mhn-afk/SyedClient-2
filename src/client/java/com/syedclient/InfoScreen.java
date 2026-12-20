package com.syedclient;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class InfoScreen extends Screen {
    private final String[] lines;

    public InfoScreen(String title, String[] lines) {
        super(Component.literal(title));
        this.lines = lines;
    }

    @Override
    protected void init() {
        this.addRenderableWidget(Button.builder(Component.literal("Back"), b ->
                this.minecraft.setScreen(new MainMenuScreen()))
                .bounds(this.width / 2 - 100, this.height - 42, 200, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, 35, 0xFFFFFF);
        int y = 70;
        for (String line : this.lines) {
            graphics.drawCenteredString(this.font, line, this.width / 2, y, 0xDDDDDD);
            y += 22;
        }
        super.render(graphics, mouseX, mouseY, delta);
    }
}

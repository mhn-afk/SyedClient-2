package com.syedclient;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class MainMenuScreen extends Screen {
    public MainMenuScreen() {
        super(Component.literal("Syed Client"));
    }

    @Override
    protected void init() {
        int center = this.width / 2;
        int top = this.height / 2 - 55;
        this.addRenderableWidget(Button.builder(Component.literal("Client Link"), b ->
                this.minecraft.setScreen(new InfoScreen("Client Link", new String[]{
                        "Connect to players who have Syed Client installed.",
                        "Controller capacity: up to 4 clients.",
                        "Connection requests require acceptance.",
                        "Remote input requires visible consent and a stop control.",
                        "Networking and remote input are not implemented yet."
                }))).bounds(center - 100, top, 200, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("AutoMiner"), b ->
                this.minecraft.setScreen(new InfoScreen("AutoMiner", new String[]{
                        "Enter any item name and quantity in the planned task creator.",
                        "Mining modes: X-Ray (default) or Branch / Strip.",
                        "The planner will scan inventory and calculate recipes.",
                        "Automation is not implemented yet.",
                        "Ore-visibility bypasses are not included."
                }))).bounds(center - 100, top + 27, 200, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Close"), b -> this.onClose())
                .bounds(center - 100, top + 54, 200, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, this.height / 2 - 82, 0xFFFFFF);
        graphics.drawCenteredString(this.font, "GUI prototype - version 0.1.0", this.width / 2,
                this.height / 2 + 88, 0xAAAAAA);
        super.render(graphics, mouseX, mouseY, delta);
    }
}

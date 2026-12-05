package com.example.visuals;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public class VisualsScreen extends Screen {
    private int row = 0;

    public VisualsScreen() {
        super(Text.literal("Visuals"));
    }

    @Override
    protected void init() {
        row = 0;
        toggle("Full Bright", () -> Features.fullBright, v -> Features.fullBright = v);
        toggle("Zoom (hold C)", () -> Features.zoom, v -> Features.zoom = v);
        toggle("Coords HUD", () -> Features.coordsHud, v -> Features.coordsHud = v);
        toggle("No Hurt Cam", () -> Features.noHurtCam, v -> Features.noHurtCam = v);
    }

    private void toggle(String name, BooleanSupplier get, Consumer<Boolean> set) {
        int w = 160, h = 20;
        int x = this.width / 2 - w / 2;
        int y = this.height / 2 - 50 + row * 24;
        row++;
        addDrawableChild(ButtonWidget.builder(label(name, get.getAsBoolean()), b -> {
            boolean nv = !get.getAsBoolean();
            set.accept(nv);
            b.setMessage(label(name, nv));
        }).dimensions(x, y, w, h).build());
    }

    private Text label(String name, boolean on) {
        return Text.literal(name + ": " + (on ? "ON" : "OFF"));
    }

    @Override
    public void render(DrawContext ctx, int mx, int my, float delta) {
        super.render(ctx, mx, my, delta);
        ctx.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, this.height / 2 - 75, 0xFFFFFF);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_RIGHT_SHIFT) { close(); return true; }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean shouldPause() { return false; }
}

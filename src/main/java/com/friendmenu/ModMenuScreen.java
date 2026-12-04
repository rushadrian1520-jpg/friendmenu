package com.friendmenu;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class ModMenuScreen extends Screen {
    public ModMenuScreen() { super(Text.literal("Friend Menu")); }

    private Text label(String name, boolean on) {
        return Text.literal(name + ": " + (on ? "ON" : "OFF"));
    }

    @Override
    protected void init() {
        int cx = width / 2 - 75, y = height / 2 - 50;

        addDrawableChild(ButtonWidget.builder(label("X-Ray", FriendMenuClient.xray), b -> {
            FriendMenuClient.setXray(!FriendMenuClient.xray);
            b.setMessage(label("X-Ray", FriendMenuClient.xray));
        }).dimensions(cx, y, 150, 20).build());

        addDrawableChild(ButtonWidget.builder(label("Fullbright", FriendMenuClient.fullbright), b -> {
            FriendMenuClient.setFullbright(!FriendMenuClient.fullbright);
            b.setMessage(label("Fullbright", FriendMenuClient.fullbright));
        }).dimensions(cx, y + 26, 150, 20).build());

        addDrawableChild(ButtonWidget.builder(label("Auto Sprint", FriendMenuClient.sprint), b -> {
            FriendMenuClient.sprint = !FriendMenuClient.sprint;
            b.setMessage(label("Auto Sprint", FriendMenuClient.sprint));
        }).dimensions(cx, y + 52, 150, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Close"), b -> close())
                .dimensions(cx, y + 90, 150, 20).build());
    }

    @Override
    public void render(DrawContext ctx, int mx, int my, float delta) {
        super.render(ctx, mx, my, delta);
        ctx.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 75, 0xFFFFFF);
    }
}

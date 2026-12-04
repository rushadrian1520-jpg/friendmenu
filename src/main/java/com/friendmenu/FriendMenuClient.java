package com.friendmenu;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.Registries;
import org.lwjgl.glfw.GLFW;

public class FriendMenuClient implements ClientModInitializer {
    public static boolean xray = false;
    public static boolean fullbright = false;
    public static boolean sprint = false;

    private static KeyBinding openMenu;
    private static KeyBinding toggleXray;

    @Override
    public void onInitializeClient() {
        openMenu = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.friendmenu.menu", GLFW.GLFW_KEY_RIGHT_SHIFT, "category.friendmenu"));
        toggleXray = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.friendmenu.xray", GLFW.GLFW_KEY_X, "category.friendmenu"));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (openMenu.wasPressed()) mc.setScreen(new ModMenuScreen());
            while (toggleXray.wasPressed()) setXray(!xray);

            if (mc.player == null) return;
            if (fullbright) {
                mc.player.addStatusEffect(new StatusEffectInstance(
                        StatusEffects.NIGHT_VISION, 400, 0, false, false, false));
            }
            if (sprint && mc.player.forwardSpeed > 0 && !mc.player.isSneaking()) {
                mc.player.setSprinting(true);
            }
        });
    }

    public static void setXray(boolean on) {
        xray = on;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.worldRenderer != null) mc.worldRenderer.reload(); // rebuild chunk meshes
    }

    public static void setFullbright(boolean on) {
        fullbright = on;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (!on && mc.player != null) mc.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
    }

    public static boolean isXrayBlock(Block b) {
        if (b == Blocks.ANCIENT_DEBRIS || b == Blocks.SPAWNER || b == Blocks.CHEST
                || b == Blocks.ENDER_CHEST || b == Blocks.LAVA || b == Blocks.WATER) return true;
        return Registries.BLOCK.getId(b).getPath().endsWith("_ore");
    }
}

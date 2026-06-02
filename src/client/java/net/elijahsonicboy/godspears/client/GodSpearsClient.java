package net.elijahsonicboy.godspears.client;

import net.elijahsonicboy.godspears.item.ModItems;
import net.elijahsonicboy.godspears.networking.CycleAbilityPacket;
import net.elijahsonicboy.godspears.networking.TidalWavePacket;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.lwjgl.glfw.GLFW;

public class GodSpearsClient implements ClientModInitializer {

	public static int tidalWaveTicks = 0;
	private boolean ctrlRmbWasPressed = false;

	@Override
	public void onInitializeClient() {
		// Handle tidal wave sky packet
		ClientPlayNetworking.registerGlobalReceiver(TidalWavePacket.TYPE, (payload, context) -> {
			context.client().execute(() -> {
				tidalWaveTicks = 60;
			});
		});

		// Detect Ctrl + RMB to cycle ability
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			LocalPlayer player = client.player;
			if (player == null) return;
			if (!player.getMainHandItem().is(ModItems.GOD_SPEAR)) return;

			boolean ctrlHeld = GLFW.glfwGetKey(
					Minecraft.getInstance().getWindow().handle(),
					GLFW.GLFW_KEY_LEFT_CONTROL) == GLFW.GLFW_PRESS;
			boolean rmbHeld = client.options.keyUse.isDown();
			boolean ctrlRmbPressed = ctrlHeld && rmbHeld;

			if (ctrlRmbPressed && !ctrlRmbWasPressed) {
				ClientPlayNetworking.send(new CycleAbilityPacket());
			}

			ctrlRmbWasPressed = ctrlRmbPressed;
		});
	}
}
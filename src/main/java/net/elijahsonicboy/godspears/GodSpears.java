package net.elijahsonicboy.godspears;

import net.elijahsonicboy.godspears.item.ModItems;
import net.elijahsonicboy.godspears.networking.CycleAbilityPacket;
import net.elijahsonicboy.godspears.networking.TidalWavePacket;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GodSpears implements ModInitializer {
	public static final String MOD_ID = "god_spears";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModAttachments.register();
		ModItems.registerModItems();
		PayloadTypeRegistry.clientboundPlay().register(TidalWavePacket.TYPE, TidalWavePacket.CODEC);
		PayloadTypeRegistry.serverboundPlay().register(CycleAbilityPacket.TYPE, CycleAbilityPacket.CODEC);

		// Handle cycle ability packet on server
		ServerPlayNetworking.registerGlobalReceiver(CycleAbilityPacket.TYPE, (payload, context) -> context.server().execute(() -> {
            Player player = context.player();
            if (player.getMainHandItem().is(ModItems.GOD_SPEAR)) {
                int current = player.getAttachedOrElse(ModAttachments.GOD_SPEAR_ABILITY, 0);
                int next = (current + 1) % 4;
                player.setAttached(ModAttachments.GOD_SPEAR_ABILITY, next);
                String[] names = {"Inferno Blast", "Tidal Wave", "Ender Minions", "Thunderstorm"};
                player.sendSystemMessage(Component.literal("§6Selected: §f" + names[next]));
            }
        }));

		// Tick down cooldowns every server tick
		ServerTickEvents.END_SERVER_TICK.register(server -> {
			for (ServerPlayer player : server.getPlayerList().getPlayers()) {
				for (int i = 0; i < 4; i++) {
					AttachmentType<Integer> cooldown = ModAttachments.getCooldownAttachment(i);
					int ticks = player.getAttachedOrElse(cooldown, 0);
					if (ticks > 0) {
						player.setAttached(cooldown, ticks - 1);
					}
				}
			}
			for (ServerPlayer player : server.getPlayerList().getPlayers()) {
				ItemStack held = player.getMainHandItem();

				if (held.is(ModItems.PYRO_SPEAR) || held.is(ModItems.GOD_SPEAR)) {
					player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, false, false));
				}

				if (held.is(ModItems.OCEAN_SPEAR) || held.is(ModItems.GOD_SPEAR)) {
					player.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 40, 0, false, false));
				}
			}
		});

		LOGGER.info("God Spears initialized!");
	}
}
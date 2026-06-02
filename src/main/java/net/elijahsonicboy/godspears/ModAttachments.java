package net.elijahsonicboy.godspears;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.resources.Identifier;

public class ModAttachments {

    public static final AttachmentType<Integer> GOD_SPEAR_ABILITY = AttachmentRegistry.createDefaulted(
            Identifier.fromNamespaceAndPath(GodSpears.MOD_ID, "god_spear_ability"),
            () -> 0
    );

    public static final AttachmentType<Integer> GOD_SPEAR_COOLDOWN_0 = AttachmentRegistry.createDefaulted(
            Identifier.fromNamespaceAndPath(GodSpears.MOD_ID, "god_spear_cooldown_0"), () -> 0);
    public static final AttachmentType<Integer> GOD_SPEAR_COOLDOWN_1 = AttachmentRegistry.createDefaulted(
            Identifier.fromNamespaceAndPath(GodSpears.MOD_ID, "god_spear_cooldown_1"), () -> 0);
    public static final AttachmentType<Integer> GOD_SPEAR_COOLDOWN_2 = AttachmentRegistry.createDefaulted(
            Identifier.fromNamespaceAndPath(GodSpears.MOD_ID, "god_spear_cooldown_2"), () -> 0);
    public static final AttachmentType<Integer> GOD_SPEAR_COOLDOWN_3 = AttachmentRegistry.createDefaulted(
            Identifier.fromNamespaceAndPath(GodSpears.MOD_ID, "god_spear_cooldown_3"), () -> 0);

    public static AttachmentType<Integer> getCooldownAttachment(int ability) {
        return switch (ability) {
            case 0 -> GOD_SPEAR_COOLDOWN_0;
            case 1 -> GOD_SPEAR_COOLDOWN_1;
            case 2 -> GOD_SPEAR_COOLDOWN_2;
            case 3 -> GOD_SPEAR_COOLDOWN_3;
            default -> GOD_SPEAR_COOLDOWN_0;
        };
    }

    public static void register() {}
}
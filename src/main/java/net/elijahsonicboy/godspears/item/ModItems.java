package net.elijahsonicboy.godspears.item;

import net.elijahsonicboy.godspears.GodSpears;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.jspecify.annotations.NonNull;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.damagesource.DamageSource;
import java.util.List;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.elijahsonicboy.godspears.networking.TidalWavePacket;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.elijahsonicboy.godspears.ModAttachments;

public class ModItems {

    public static Item PYRO_SPEAR;
    public static Item PYRO_SPEARHEAD;
    public static Item OCEAN_SPEAR;
    public static Item OCEAN_SPEARHEAD;
    public static Item ENDER_SPEAR;
    public static Item ENDER_SPEARHEAD;
    public static Item SPARK_SPEAR;
    public static Item SPARK_SPEARHEAD;
    public static Item GOD_SPEAR;

    public static final ResourceKey<Item> PYRO_SPEAR_KEY = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(GodSpears.MOD_ID, "pyro_spear"));
    public static final ResourceKey<Item> OCEAN_SPEAR_KEY = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(GodSpears.MOD_ID, "ocean_spear"));
    public static final ResourceKey<Item> ENDER_SPEAR_KEY = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(GodSpears.MOD_ID, "ender_spear"));
    public static final ResourceKey<Item> SPARK_SPEAR_KEY = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(GodSpears.MOD_ID, "spark_spear"));
    public static final ResourceKey<Item> GOD_SPEAR_KEY = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(GodSpears.MOD_ID, "god_spear"));

    public static final ResourceKey<Item> PYRO_SPEARHEAD_KEY = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(GodSpears.MOD_ID, "pyro_spearhead"));
    public static final ResourceKey<Item> OCEAN_SPEARHEAD_KEY = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(GodSpears.MOD_ID, "ocean_spearhead"));
    public static final ResourceKey<Item> ENDER_SPEARHEAD_KEY = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(GodSpears.MOD_ID, "ender_spearhead"));
    public static final ResourceKey<Item> SPARK_SPEARHEAD_KEY = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(GodSpears.MOD_ID, "spark_spearhead"));

    private static Item register(String id, Item item) {
        return Registry.register(
                BuiltInRegistries.ITEM,
                Identifier.fromNamespaceAndPath(GodSpears.MOD_ID, id),
                item
        );
    }

    public static void registerModItems() {

        PYRO_SPEARHEAD = register("pyro_spearhead",
                new Item(
                        new Item.Properties().fireResistant().setId(PYRO_SPEARHEAD_KEY)
                ));

        OCEAN_SPEARHEAD = register("ocean_spearhead",
                new Item(
                        new Item.Properties().setId(OCEAN_SPEARHEAD_KEY)
                ));

        ENDER_SPEARHEAD = register("ender_spearhead",
                new Item(
                        new Item.Properties().setId(ENDER_SPEARHEAD_KEY)
                ));

        SPARK_SPEARHEAD = register("spark_spearhead",
                new Item(
                        new Item.Properties().setId(SPARK_SPEARHEAD_KEY)
                ));

        PYRO_SPEAR = register("pyro_spear",
                new Item(
                        new Item.Properties().spear(ToolMaterial.NETHERITE,
                                0.5F,
                                1.5F,
                                0.01F,
                                2.5F,
                                9.0F,
                                5.5F,
                                5.1F,
                                8.75F,
                                4.6F).attributes(ItemAttributeModifiers.builder().add(
                                Attributes.ATTACK_DAMAGE,
                                    new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 7.0, AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND).add(Attributes.ATTACK_SPEED,
                                    new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -3.3, AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND).build()).setId(PYRO_SPEAR_KEY).fireResistant().durability(16384)
                ){
                    @Override
                    public void hurtEnemy(@NonNull ItemStack stack, @NonNull LivingEntity target, @NonNull LivingEntity attacker) {
                        target.setRemainingFireTicks(10);
                        super.hurtEnemy(stack, target, attacker);
                    }

                    @Override
                    public @NonNull InteractionResult use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand hand) {
                        if (!player.isCrouching()) return super.use(level, player, hand);
                        if (player.isCrouching() && player.getCooldowns().isOnCooldown(this.getDefaultInstance())) return InteractionResult.FAIL;

                        if (!level.isClientSide()) {
                            HitResult hit = player.pick(30.0, 0.0f, false);
                            if (hit instanceof BlockHitResult blockHit) {
                                BlockPos center = blockHit.getBlockPos();
                                RandomSource random = level.getRandom();

                                for (int x = -5; x <= 5; x++) {
                                    for (int y = -5; y <= 5; y++) {
                                        for (int z = -5; z <= 5; z++) {
                                            if (x*x + y*y + z*z > 25) continue;

                                            BlockPos pos = center.offset(x, y, z);

                                            boolean exposed = false;
                                            for (Direction dir : Direction.values()) {
                                                if (level.getBlockState(pos.relative(dir)).isAir()) {
                                                    exposed = true;
                                                    break;
                                                }
                                            }

                                            if (!exposed) continue;
                                            if (level.getBlockState(pos).isAir()) continue;

                                            if (random.nextBoolean()) {
                                                level.setBlock(pos, Blocks.MAGMA_BLOCK.defaultBlockState(), 3);
                                            } else {
                                                level.setBlock(pos, Blocks.LAVA.defaultBlockState(), 3);
                                            }
                                        }
                                    }
                                }

                                // Play fireball sound at impact point
                                level.playSound(null, center, SoundEvents.GHAST_SHOOT, SoundSource.PLAYERS, 1.0f, 1.0f);
                            }
                        }

                        player.getCooldowns().addCooldown(this.getDefaultInstance(), 200);
                        return InteractionResult.SUCCESS;
                    }
                });

        OCEAN_SPEAR = register("ocean_spear",
                new Item(
                        new Item.Properties().spear(ToolMaterial.NETHERITE,
                                0.5F,
                                1.5F,
                                0.01F,
                                2.5F,
                                9.0F,
                                5.5F,
                                5.1F,
                                8.75F,
                                4.6F).attributes(ItemAttributeModifiers.builder().add(
                                Attributes.ATTACK_DAMAGE,
                                    new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 7.0, AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND).add(Attributes.ATTACK_SPEED,
                                    new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -3.3, AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND).build()).fireResistant().setId(OCEAN_SPEAR_KEY)
                ){
                    @Override
                    public @NonNull InteractionResult use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand hand) {
                        if (!player.isCrouching()) return super.use(level, player, hand);
                        if (player.isCrouching() && player.getCooldowns().isOnCooldown(this.getDefaultInstance())) return InteractionResult.FAIL;

                        if (!level.isClientSide()) {
                            // Apply Strength 5 to the attacker (duration: 10 seconds)
                            player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 10 * 20, 4));

                            // Strength 5 amplifier = 4, each level adds 3 damage
                            // Base strength bonus: 3 * (amplifier + 1) = 3 * 5 = 15
                            // Total damage: spear base (7) + strength bonus (15) = 22
                            // 75% of 22 = 16.5
                            float strengthBonus = 3.0f * 5;
                            float totalDamage = (7.0f + strengthBonus) * 0.75f;

                            DamageSource damageSource = level.damageSources().playerAttack(player);

                            // Hit all living entities in 80-block radius except the attacker
                            AABB area = new AABB(
                                    player.getX() - 80, player.getY() - 80, player.getZ() - 80,
                                    player.getX() + 80, player.getY() + 80, player.getZ() + 80
                            );

                            List<LivingEntity> entities = level.getEntitiesOfClass(LivingEntity.class, area);
                            for (LivingEntity entity : entities) {
                                if (entity == player) continue;
                                entity.hurt(damageSource, totalDamage);
                            }

                            // Play ocean/wave sound
                            level.playSound(null, player.blockPosition(),
                                    SoundEvents.ELDER_GUARDIAN_CURSE, SoundSource.PLAYERS, 1.0f, 0.8f);
                        }

                        player.getCooldowns().addCooldown(this.getDefaultInstance(), 200);
                        return InteractionResult.SUCCESS;
                    }
                });

        ENDER_SPEAR = register("ender_spear",
                new Item(
                        new Item.Properties().spear(ToolMaterial.NETHERITE,
                                0.5F,
                                1.5F,
                                0.01F,
                                2.5F,
                                9.0F,
                                5.5F,
                                5.1F,
                                8.75F,
                                4.6F).attributes(ItemAttributeModifiers.builder().add(
                                Attributes.ATTACK_DAMAGE,
                                    new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 5.5, AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND).add(Attributes.ATTACK_SPEED,
                                    new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -3.3, AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND).build()).setId(PYRO_SPEAR_KEY).fireResistant().setId(ENDER_SPEAR_KEY)
                ){
                    @Override
                    public @NonNull InteractionResult use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand hand) {
                        if (!player.isCrouching()) return super.use(level, player, hand);
                        if (player.isCrouching() && player.getCooldowns().isOnCooldown(this.getDefaultInstance())) return InteractionResult.FAIL;

                        if (!level.isClientSide()) {
                            RandomSource random = level.getRandom();

                            // Summon between 10 and 20 Endermen
                            int count = 10 + random.nextInt(11); // 10–20

                            for (int i = 0; i < count; i++) {
                                EnderMan enderman = new EnderMan(EntityType.ENDERMAN, level);

                                // Spawn them scattered around the player
                                double offsetX = (random.nextDouble() - 0.5) * 10;
                                double offsetZ = (random.nextDouble() - 0.5) * 10;
                                enderman.setPos(
                                        player.getX() + offsetX,
                                        player.getY(),
                                        player.getZ() + offsetZ
                                );

                                // Make them persistent (won't despawn naturally)
                                enderman.setPersistenceRequired();

                                // Tag them as God Spears minions so Thunderstorm can target them
                                enderman.setCustomName(Component.literal("god_spears.ender_minion"));
                                enderman.setCustomNameVisible(false);

                                // Find the nearest player within 20 blocks and target them
                                // (excluding the caster)
                                Player nearestTarget = level.getNearestPlayer(
                                        enderman.getX(), enderman.getY(), enderman.getZ(),
                                        20.0,
                                        e -> e != player
                                );

                                if (nearestTarget != null) {
                                    enderman.setTarget(nearestTarget);
                                }

                                level.addFreshEntity(enderman);
                            }

                            // Play enderman teleport sound
                            level.playSound(null, player.blockPosition(),
                                    SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0f, 1.0f);
                        }

                        player.getCooldowns().addCooldown(this.getDefaultInstance(), 200);
                        return InteractionResult.SUCCESS;
                    }
                });

        SPARK_SPEAR = register("spark_spear",
                new Item(
                        new Item.Properties().spear(ToolMaterial.NETHERITE,
                                0.5F,
                                2.0F,
                                0.01F,
                                2.5F,
                                9.0F,
                                5.5F,
                                5.1F,
                                8.75F,
                                4.6F).attributes(ItemAttributeModifiers.builder().add(
                                Attributes.ATTACK_DAMAGE,
                                    new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 8.0, AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND).add(Attributes.ATTACK_SPEED,
                                    new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -3.3, AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND).build()).setId(PYRO_SPEAR_KEY).fireResistant().setId(SPARK_SPEAR_KEY)
                ){
                    @Override
                    public @NonNull InteractionResult use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand hand) {
                        if (!player.isCrouching()) return super.use(level, player, hand);
                        if (player.isCrouching() && player.getCooldowns().isOnCooldown(this.getDefaultInstance())) return InteractionResult.FAIL;

                        if (!level.isClientSide()) {
                            // Apply Strength 5 to the attacker (duration: 10 seconds)
                            player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 10 * 20, 4));

                            // Strength 5 amplifier = 4, each level adds 3 damage
                            // Base strength bonus: 3 * (amplifier + 1) = 3 * 5 = 15
                            // Total damage: spear base (9) + strength bonus (15) = 24
                            // 65% of 24 = 15.6
                            float strengthBonus = 3.0f * 5;
                            float totalDamage = (9.0f + strengthBonus) * 0.65f;

                            DamageSource damageSource = level.damageSources().playerAttack(player);

                            AABB area = new AABB(
                                    player.getX() - 200, player.getY() - 200, player.getZ() - 200,
                                    player.getX() + 200, player.getY() + 200, player.getZ() + 200
                            );

                            List<LivingEntity> entities = level.getEntitiesOfClass(LivingEntity.class, area);
                            for (LivingEntity entity : entities) {
                                if (entity == player) continue;

                                boolean isPlayer = entity instanceof Player;

                                // Check if it's an ender minion
                                Component name = entity.getCustomName();
                                boolean isMinion = name != null && name.getString().equals("god_spears.ender_minion");

                                if (!isPlayer && !isMinion) continue;

                                entity.hurt(damageSource, totalDamage);

                                // Strike each target with lightning for visual effect
                                LightningBolt lightning = new LightningBolt(EntityType.LIGHTNING_BOLT, level);
                                lightning.setPos(entity.getX(), entity.getY(), entity.getZ());
                                lightning.setVisualOnly(true); // visual only, damage is handled above
                                level.addFreshEntity(lightning);
                            }

                            // Play thunder sound
                            level.playSound(null, player.blockPosition(),
                                    SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, 1.0f, 1.0f);
                        }

                        player.getCooldowns().addCooldown(this.getDefaultInstance(), 200);
                        return InteractionResult.SUCCESS;
                    }
                });

        GOD_SPEAR = register("god_spear",
                new Item(
                        new Item.Properties().spear(ToolMaterial.NETHERITE,
                                0.5F,
                                2.5F,
                                0.01F,
                                2.5F,
                                9.0F,
                                5.5F,
                                5.1F,
                                8.75F,
                                4.6F).attributes(ItemAttributeModifiers.builder().add(
                                Attributes.ATTACK_DAMAGE,
                                    new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 10.0, AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND).add(Attributes.ATTACK_SPEED,
                                    new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -3.3, AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND).build()).setId(PYRO_SPEAR_KEY).fireResistant().fireResistant().setId(GOD_SPEAR_KEY).fireResistant()
                ){
                    @Override
                    public @NonNull InteractionResult use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand hand) {
                        if (!player.isCrouching()) return super.use(level, player, hand);
                        if (player.isCrouching() && player.getCooldowns().isOnCooldown(this.getDefaultInstance())) return InteractionResult.FAIL;

                        if (!level.isClientSide()) {
                            int ability = player.getAttachedOrElse(ModAttachments.GOD_SPEAR_ABILITY, 0);
                            int cooldownTicks = player.getAttachedOrElse(ModAttachments.getCooldownAttachment(ability), 0);
                            if (cooldownTicks > 0) return super.use(level, player, hand);

                            RandomSource random = level.getRandom();
                            DamageSource damageSource = level.damageSources().playerAttack(player);

                            switch (ability) {
                                case 0 -> { // Inferno Blast
                                    HitResult hit = player.pick(30.0, 0.0f, false);
                                    if (hit instanceof BlockHitResult blockHit) {
                                        BlockPos center = blockHit.getBlockPos();
                                        for (int x = -10; x <= 10; x++) {
                                            for (int y = -10; y <= 10; y++) {
                                                for (int z = -10; z <= 10; z++) {
                                                    if (x*x + y*y + z*z > 100) continue;
                                                    BlockPos pos = center.offset(x, y, z);
                                                    boolean exposed = false;
                                                    for (Direction dir : Direction.values()) {
                                                        if (level.getBlockState(pos.relative(dir)).isAir()) {
                                                            exposed = true;
                                                            break;
                                                        }
                                                    }
                                                    if (!exposed) continue;
                                                    if (level.getBlockState(pos).isAir()) continue;
                                                    if (random.nextBoolean()) {
                                                        level.setBlock(pos, Blocks.MAGMA_BLOCK.defaultBlockState(), 3);
                                                    } else {
                                                        level.setBlock(pos, Blocks.LAVA.defaultBlockState(), 3);
                                                    }
                                                }
                                            }
                                        }
                                        level.playSound(null, center, SoundEvents.GHAST_SHOOT, SoundSource.PLAYERS, 1.0f, 1.0f);
                                    }
                                    player.setAttached(ModAttachments.getCooldownAttachment(ability), 200);
                                }
                                case 1 -> { // Tidal Wave
                                    player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 10 * 20, 4));
                                    float tidalDamage = (7.0f + (3.0f * 5)) * 0.75f;
                                    AABB tidalArea = new AABB(
                                            player.getX() - 80, player.getY() - 80, player.getZ() - 80,
                                            player.getX() + 80, player.getY() + 80, player.getZ() + 80
                                    );
                                    List<LivingEntity> tidalEntities = level.getEntitiesOfClass(LivingEntity.class, tidalArea);
                                    for (LivingEntity entity : tidalEntities) {
                                        if (entity == player) continue;
                                        entity.hurt(damageSource, tidalDamage);
                                    }
                                    // Send sky effect to players in radius
                                    for (LivingEntity entity : tidalEntities) {
                                        if (entity instanceof ServerPlayer serverPlayer) {
                                            ServerPlayNetworking.send(serverPlayer, new TidalWavePacket());
                                        }
                                    }
                                    if (player instanceof ServerPlayer serverPlayer) {
                                        ServerPlayNetworking.send(serverPlayer, new TidalWavePacket());
                                    }
                                    level.playSound(null, player.blockPosition(),
                                            SoundEvents.ELDER_GUARDIAN_CURSE, SoundSource.PLAYERS, 1.0f, 0.8f);
                                    player.setAttached(ModAttachments.getCooldownAttachment(ability), 200);
                                }
                                case 2 -> { // Ender Minions
                                    int count = 10 + random.nextInt(11);
                                    for (int i = 0; i < count; i++) {
                                        EnderMan enderman = new EnderMan(EntityType.ENDERMAN, level);
                                        double offsetX = (random.nextDouble() - 0.5) * 10;
                                        double offsetZ = (random.nextDouble() - 0.5) * 10;
                                        enderman.setPos(player.getX() + offsetX, player.getY(), player.getZ() + offsetZ);
                                        enderman.setPersistenceRequired();
                                        enderman.setCustomName(Component.literal("god_spears.ender_minion"));
                                        enderman.setCustomNameVisible(false);
                                        Player nearestTarget = level.getNearestPlayer(
                                                enderman.getX(), enderman.getY(), enderman.getZ(),
                                                20.0, e -> e != player
                                        );
                                        if (nearestTarget != null) enderman.setTarget(nearestTarget);
                                        level.addFreshEntity(enderman);
                                    }
                                    level.playSound(null, player.blockPosition(),
                                            SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0f, 1.0f);
                                    player.setAttached(ModAttachments.getCooldownAttachment(ability), 200);
                                }
                                case 3 -> { // Thunderstorm
                                    player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 10 * 20, 4));
                                    float thunderDamage = (9.0f + (3.0f * 5)) * 0.65f;
                                    AABB thunderArea = new AABB(
                                            player.getX() - 200, player.getY() - 200, player.getZ() - 200,
                                            player.getX() + 200, player.getY() + 200, player.getZ() + 200
                                    );
                                    for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, thunderArea)) {
                                        if (entity == player) continue;
                                        Component name = entity.getCustomName();
                                        boolean isMinion = name != null && name.getString().equals("god_spears.ender_minion");

                                        // Damage only players and minions
                                        if (entity instanceof Player || isMinion) {
                                            entity.hurt(damageSource, thunderDamage);
                                        }

                                        // Lightning on all living entities except attacker and minions
                                        if (!isMinion) {
                                            LightningBolt lightning = new LightningBolt(EntityType.LIGHTNING_BOLT, level);
                                            lightning.setPos(entity.getX(), entity.getY(), entity.getZ());
                                            lightning.setVisualOnly(true);
                                            level.addFreshEntity(lightning);
                                        }
                                    }
                                    level.playSound(null, player.blockPosition(),
                                            SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, 1.0f, 1.0f);
                                    player.setAttached(ModAttachments.getCooldownAttachment(ability), 200);
                                }
                            }

                            // Cycle to next ability and notify player
                            int next = (ability + 1) % 4;
                            player.setAttached(ModAttachments.GOD_SPEAR_ABILITY, next);
                            String[] names = {"Inferno Blast", "Tidal Wave", "Ender Minions", "Thunderstorm"};
                            player.sendSystemMessage(
                                    Component.literal("§6Next: §f" + names[next])
                            );
                        }

                        return InteractionResult.SUCCESS;
                    }
                });

        // Spears → Combat tab
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(entries -> {
            entries.accept(PYRO_SPEAR);
            entries.accept(OCEAN_SPEAR);
            entries.accept(ENDER_SPEAR);
            entries.accept(SPARK_SPEAR);
            entries.accept(GOD_SPEAR);
        });

        // Spearheads → Ingredients tab
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            entries.accept(PYRO_SPEARHEAD);
            entries.accept(OCEAN_SPEARHEAD);
            entries.accept(ENDER_SPEARHEAD);
            entries.accept(SPARK_SPEARHEAD);
        });
    }
}
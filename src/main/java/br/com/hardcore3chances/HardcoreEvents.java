package br.com.hardcore3chances;

import java.util.Set;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerRespawnEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/** Server-authoritative three-chance rules for Hardcore worlds. */
public final class HardcoreEvents {
    private static final String DATA_KEY = "hardcore3chances.remaining";
    private static final int STARTING_CHANCES = 3;

    private HardcoreEvents() {}

    @SubscribeEvent
    public static void onLogin(PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || !isHardcore(player)) return;
        CompoundTag data = player.getPersistentData();
        if (!data.contains(DATA_KEY, Tag.TAG_INT)) {
            data.putInt(DATA_KEY, STARTING_CHANCES);
            player.sendSystemMessage(Component.literal("Você tem 3 chances neste mundo Hardcore."));
        }
        if (data.getInt(DATA_KEY) <= 0) {
            player.setGameMode(GameType.SPECTATOR);
            player.sendSystemMessage(Component.literal("Suas chances acabaram! Você está em modo espectador."));
        }
    }

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || !isHardcore(player)) return;

        CompoundTag data = player.getPersistentData();
        if (!data.contains(DATA_KEY, Tag.TAG_INT)) data.putInt(DATA_KEY, STARTING_CHANCES);

        int remaining = Math.max(0, data.getInt(DATA_KEY) - 1);
        data.putInt(DATA_KEY, remaining);

        if (remaining == 0) {
            player.sendSystemMessage(Component.literal("Suas chances acabaram! Game Over!"));
            // A morte final segue o fluxo normal do Hardcore: o jogo coloca o jogador
            // em espectador. PlayerRespawnEvent cobre mundos configurados sem Hardcore.
            return;
        }

        // Cancela esta morte para permitir que o jogador continue no mundo Hardcore.
        event.setCanceled(true);
        player.setHealth(player.getMaxHealth());
        player.clearFire();
        player.removeAllEffects();
        player.setDeltaMovement(Vec3.ZERO);
        teleportToRespawnOrWorldSpawn(player);
        player.sendSystemMessage(Component.literal("Chance tirada! Você ainda tem " + remaining + (remaining == 1 ? " chance!" : " chances!")));
    }

    @SubscribeEvent
    public static void onClone(PlayerEvent.Clone event) {
        CompoundTag oldData = event.getOriginal().getPersistentData();
        CompoundTag newData = event.getEntity().getPersistentData();
        if (oldData.contains(DATA_KEY, Tag.TAG_INT)) {
            newData.putInt(DATA_KEY, oldData.getInt(DATA_KEY));
        }
    }

    @SubscribeEvent
    public static void onRespawn(PlayerRespawnEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || !isHardcore(player)) return;
        if (player.getPersistentData().getInt(DATA_KEY) <= 0) {
            player.setGameMode(GameType.SPECTATOR);
            player.sendSystemMessage(Component.literal("Game Over! Você não tem mais chances."));
        }
    }

    private static boolean isHardcore(ServerPlayer player) {
        return player.serverLevel().getLevelData().isHardcore();
    }

    private static void teleportToRespawnOrWorldSpawn(ServerPlayer player) {
        var level = player.serverLevel();
        BlockPos target = player.getRespawnPosition();
        if (target == null || !player.getRespawnDimension().equals(level.dimension())) {
            target = level.getSharedSpawnPos();
        }
        player.teleportTo(target.getX() + 0.5D, target.getY() + 1.0D, target.getZ() + 0.5D);
    }
}

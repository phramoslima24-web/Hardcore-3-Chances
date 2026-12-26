package br.treschances;

import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.fml.common.Mod;

@Mod("treschances")
public final class TresChances {
    private static final int TOTAL_CHANCES = 3;
    private static final String CHAVE = "treschances_mortes";

    public TresChances() {
        LivingDeathEvent.BUS.addListener(TresChances::aoMorrer);
    }

    /** Retornar true cancela a morte. */
    private static boolean aoMorrer(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return false;
        if (!player.level().getLevelData().isHardcore()) return false;

        // "PlayerPersisted" é mantido pelo Forge quando o jogador é recriado.
        CompoundTag dados = player.getPersistentData()
                .getCompoundOrEmpty(ServerPlayer.PERSISTED_NBT_TAG);
        int mortes = dados.getIntOr(CHAVE, 0) + 1;
        dados.putInt(CHAVE, mortes);
        player.getPersistentData().put(ServerPlayer.PERSISTED_NBT_TAG, dados);

        int restam = Math.max(0, TOTAL_CHANCES - mortes);
        mostrarAviso(player, restam);

        // Terceira morte: deixa o hardcore agir normalmente.
        if (restam == 0) return false;

        reviver(player);
        return true;
    }

    private static void mostrarAviso(ServerPlayer player, int restam) {
        String texto = restam == 0 ? "Acabaram suas chances!"
                : restam == 1 ? "Resta 1 chance" : "Restam " + restam + " chances";

        player.connection.send(new ClientboundSetTitlesAnimationPacket(10, 70, 20));
        player.connection.send(new ClientboundSetSubtitleTextPacket(
                Component.literal(texto).withStyle(ChatFormatting.YELLOW)));
        player.connection.send(new ClientboundSetTitleTextPacket(
                Component.literal("-1 chance").withStyle(ChatFormatting.RED, ChatFormatting.BOLD)));
        player.sendSystemMessage(Component.literal("-1 chance. " + texto)
                .withStyle(ChatFormatting.RED));
    }

    private static void reviver(ServerPlayer player) {
        // Os itens caem no local da morte, a não ser que keepInventory esteja ligado.
        if (!player.level().getGameRules().get(GameRules.KEEP_INVENTORY)) {
            player.getInventory().dropAll();
            player.setExperienceLevels(0);
            player.setExperiencePoints(0);
        }

        player.setHealth(player.getMaxHealth());
        player.getFoodData().setFoodLevel(20);
        player.getFoodData().setSaturation(5.0F);
        player.removeAllEffects();
        player.stopRiding();

        // Volta para a cama/âncora ou para o spawn do mundo.
        ServerPlayer vivo = player.teleport(player.findRespawnPositionAndUseSpawnBlock(
                true, TeleportTransition.DO_NOTHING));
        if (vivo == null) vivo = player;

        vivo.clearFire();
        vivo.setTicksFrozen(0);
        vivo.setAirSupply(vivo.getMaxAirSupply());
        vivo.setDeltaMovement(Vec3.ZERO);
        vivo.fallDistance = 0;
        vivo.invulnerableTime = 60;
    }
}

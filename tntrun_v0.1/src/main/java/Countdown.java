package plugins_mc.tntrun;

import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class Countdown extends BukkitRunnable {

    private int seconds = 10;

    @Override
    public void run() {

        if (Main.getInstance().getQueuePlayers().size()
                < Main.MIN_PLAYERS) {

            Bukkit.broadcastMessage(
                    "§cNot enough players. Countdown cancelled."
            );

            Main.getInstance().setGameState(
                    GameState.WAITING
            );

            cancel();
            return;
        }

        if (seconds <= 0) {

            Arena activeArena =
                    ArenaManager.getActiveArena();

            if (activeArena == null
                    || activeArena.getSpawn() == null) {

                Bukkit.broadcastMessage(
                        "§cNo active arena selected!"
                );

                cancel();
                return;
            }

            ArenaSnapshot.saveArena();

            Main.getInstance()
                    .getAlivePlayers()
                    .clear();

            for (UUID uuid
                    : Main.getInstance().getQueuePlayers()) {

                Player player =
                        Bukkit.getPlayer(uuid);

                if (player == null) {
                    continue;
                }

                Main.getInstance()
                        .getAlivePlayers()
                        .add(uuid);

                StatsManager.getStats(
                        player.getUniqueId()
                ).addGamePlayed();

                player.teleport(
                        activeArena.getSpawn()
                );

                player.sendTitle(
                        "§a§lGO!",
                        "",
                        10,
                        40,
                        10
                );

                player.playSound(
                        player.getLocation(),
                        Sound.ENTITY_PLAYER_LEVELUP,
                        1.0f,
                        1.0f
                );
            }

            Main.getInstance().setGameState(
                    GameState.RUNNING
            );

            Bukkit.broadcastMessage(
                    "§aGO!"
            );

            cancel();
            return;
        }

        String color = "§a";

        if (seconds <= 6) {
            color = "§e";
        }

        if (seconds <= 3) {
            color = "§6";
        }

        if (seconds <= 1) {
            color = "§c";
        }

        for (Player player
                : Bukkit.getOnlinePlayers()) {

            player.sendTitle(
                    color + "§l" + seconds,
                    "",
                    0,
                    25,
                    0
            );

            player.playSound(
                    player.getLocation(),
                    Sound.BLOCK_NOTE_BLOCK_PLING,
                    1.0f,
                    1.0f
            );
        }

        Bukkit.broadcastMessage(
                color + "Game starts in "
                        + seconds
                        + "..."
        );

        BossBarManager.setCountdown(
                seconds
        );

        seconds--;
    }
}
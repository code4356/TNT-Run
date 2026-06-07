package plugins_mc.tntrun;

import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.GameMode;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.inventory.meta.FireworkMeta;

import java.util.UUID;

public class PlayerEliminationListener implements Listener {
        public static void forceWin(Player winner) {

    Bukkit.broadcastMessage(
            "§6" + winner.getName() + " won the game!"
    );

    winner.sendTitle(
            "§6§lYOU WON!",
            "§7You are the last player standing",
            10,
            60,
            20
    );

    spawnFirework(winner, 0);
    spawnFirework(winner, 2);
    spawnFirework(winner, -2);

    Main.getInstance().setGameState(
            GameState.ENDING
    );

    Bukkit.getScheduler().runTaskLater(
            Main.getInstance(),
            () -> {

                ArenaSnapshot.restoreArena();

                if (ArenaManager.getWaitingLobby() != null) {

                    for (Player player : Bukkit.getOnlinePlayers()) {

                        player.teleport(
                                ArenaManager.getWaitingLobby()
                        );

                        player.setGameMode(
                                GameMode.ADVENTURE
                        );
                    }
                }

                Main.getInstance()
                        .getAlivePlayers()
                        .clear();

                Main.getInstance()
                        .getQueuePlayers()
                        .clear();

                Main.getInstance().setGameState(
                        GameState.WAITING
                );

            },
            100L
    );
}
    private static final int DEATH_HEIGHT = 50;

    @EventHandler
    public void onMove(PlayerMoveEvent event) {

        Player player = event.getPlayer();

        if (Main.getInstance().getGameState() != GameState.RUNNING) {
            return;
        }

        if (player.getLocation().getY() > DEATH_HEIGHT) {
            return;
        }

        UUID uuid = player.getUniqueId();

        if (!Main.getInstance().getAlivePlayers().contains(uuid)) {
            return;
        }

        Main.getInstance().getAlivePlayers().remove(uuid);

        player.sendMessage("§cYou have been eliminated!");
        player.setGameMode(GameMode.SPECTATOR);

        StatsManager.getStats(
                player.getUniqueId()
        ).addDeath();

        checkForWinner();
    }

    private void checkForWinner() {

        if (Main.getInstance().getAlivePlayers().size() != 1) {
            return;
        }

        UUID winnerUUID =
                Main.getInstance()
                        .getAlivePlayers()
                        .iterator()
                        .next();

        Player winner =
                Bukkit.getPlayer(winnerUUID);

        if (winner == null) {
            return;
        }

        StatsManager.getStats(
                winner.getUniqueId()
        ).addWin();

        Bukkit.broadcastMessage(
                "§6" + winner.getName() + " won the game!"
        );

        winner.sendTitle(
                "§6§lYOU WON!",
                "§7You are the last player standing",
                10,
                60,
                20
        );

        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {

            if (onlinePlayer.equals(winner)) {
                continue;
            }

            onlinePlayer.sendTitle(
                    "§c§lGAME OVER",
                    "§7Winner: " + winner.getName(),
                    10,
                    60,
                    20
            );
        }

        spawnFirework(winner, 0);
        spawnFirework(winner, 2);
        spawnFirework(winner, -2);

        Main.getInstance().setGameState(
                GameState.ENDING
        );

        Bukkit.getScheduler().runTaskLater(
                Main.getInstance(),
                this::resetGame,
                100L
        );
    }

    private void resetGame() {

        ArenaSnapshot.restoreArena();

        if (ArenaManager.getWaitingLobby() != null) {

            for (Player player
                    : Bukkit.getOnlinePlayers()) {

                player.teleport(
                        ArenaManager.getWaitingLobby()
                );

                player.setGameMode(
                        GameMode.ADVENTURE
                );
            }
        }

        Main.getInstance()
                .getAlivePlayers()
                .clear();

        Main.getInstance()
                .getQueuePlayers()
                .clear();

        Main.getInstance().setGameState(
                GameState.WAITING
        );

        Bukkit.broadcastMessage(
                "§aA new game can now be started!"
        );
    }

   public static void spawnFirework(
            Player winner,
            int xOffset
    ) {

        Firework firework =
                winner.getWorld().spawn(
                        winner.getLocation().clone().add(
                                xOffset,
                                0,
                                0
                        ),
                        Firework.class
                );

        FireworkMeta meta =
                firework.getFireworkMeta();

        meta.addEffect(
                FireworkEffect.builder()
                        .flicker(true)
                        .trail(true)
                        .withColor(Color.YELLOW)
                        .withFade(Color.ORANGE)
                        .build()
        );

        meta.setPower(1);

        firework.setFireworkMeta(meta);
    }
}
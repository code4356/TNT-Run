package plugins_mc.tntrun;

import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class SpectatorHUD extends BukkitRunnable {

    @Override
    public void run() {

        if (Main.getInstance().getGameState()
                != GameState.RUNNING) {
            return;
        }

        int alive =
                Main.getInstance()
                        .getAlivePlayers()
                        .size();

        for (Player player :
                Bukkit.getOnlinePlayers()) {

            if (player.getGameMode()
                    != GameMode.SPECTATOR) {
                continue;
            }

            player.sendActionBar(
                    "§7Spectating §8| §aAlive: "
                            + alive
            );
        }
    }
}
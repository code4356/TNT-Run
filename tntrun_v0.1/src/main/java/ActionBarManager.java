package plugins_mc.tntrun;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class ActionBarManager extends BukkitRunnable {

    @Override
    public void run() {

        for (Player player : Bukkit.getOnlinePlayers()) {

            player.sendActionBar(
                    "§eAlive: §a"
                            + Main.getInstance().getAlivePlayers().size()
                            + " §8| §eQueue: §a"
                            + Main.getInstance().getQueuePlayers().size()
            );
        }
    }
}
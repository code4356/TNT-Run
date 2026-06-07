package plugins_mc.tntrun;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

public class ScoreboardManager extends BukkitRunnable {

    @Override
    public void run() {

        for (Player player : Bukkit.getOnlinePlayers()) {

            Scoreboard scoreboard =
                    Bukkit.getScoreboardManager().getNewScoreboard();

            Objective objective =
                    scoreboard.registerNewObjective(
                            "tntrun",
                            "dummy",
                            "§6§lTNTRUN"
                    );

            objective.setDisplaySlot(
                    DisplaySlot.SIDEBAR
            );

            objective.getScore(" ").setScore(7);

            objective.getScore(
                    "§fArena: §aDefault"
            ).setScore(6);

            objective.getScore(
                    "§fStatus: §a"
                            + Main.getInstance()
                            .getGameState()
                            .name()
            ).setScore(5);

            objective.getScore(
                    "§fAlive: §a"
                            + Main.getInstance()
                            .getAlivePlayers()
                            .size()
            ).setScore(4);

            objective.getScore(
                    "§fPlayers: §a"
                            + Main.getInstance()
                            .getQueuePlayers()
                            .size()
                            + "/"
                            + Main.MAX_PLAYERS
            ).setScore(3);

            objective.getScore("  ").setScore(2);

            objective.getScore(
                    "§7Version 0.1"
            ).setScore(1);

            player.setScoreboard(scoreboard);
        }
    }
}
package plugins_mc.tntrun;

import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;

public class BossBarManager {

    private static final BossBar bossBar =
            Bukkit.createBossBar(
                    "TNTRun",
                    BarColor.GREEN,
                    BarStyle.SOLID
            );

    public static void addPlayer(Player player) {
        bossBar.addPlayer(player);
    }

    public static void removePlayer(Player player) {
        bossBar.removePlayer(player);
    }

    public static void setCountdown(int seconds) {

        bossBar.setTitle(
                "Game starts in " + seconds + " seconds"
        );

        if (seconds >= 7) {

            bossBar.setColor(
                    BarColor.GREEN
            );

        } else if (seconds >= 4) {

            bossBar.setColor(
                    BarColor.YELLOW
            );

        } else {

            bossBar.setColor(
                    BarColor.RED
            );
        }

        bossBar.setProgress(
                Math.max(
                        0.01,
                        seconds / 10.0
                )
        );
    }

    public static void update() {

        switch (Main.getInstance().getGameState()) {

            case WAITING -> {

                bossBar.setTitle(
                        "Waiting for players..."
                );

                bossBar.setColor(
                        BarColor.GREEN
                );

                bossBar.setProgress(1.0);
            }

            case STARTING -> {

                // Countdown.java übernimmt die BossBar
                return;
            }

            case RUNNING -> {

                int alive =
                        Main.getInstance()
                                .getAlivePlayers()
                                .size();

                bossBar.setTitle(
                        alive + " Players Remaining"
                );

                bossBar.setColor(
                        BarColor.BLUE
                );

                bossBar.setProgress(
                        Math.max(
                                0.05,
                                alive / (double) Main.MAX_PLAYERS
                        )
                );
            }

            case ENDING -> {

                bossBar.setTitle(
                        "Game Ending..."
                );

                bossBar.setColor(
                        BarColor.RED
                );

                bossBar.setProgress(1.0);
            }
        }
    }
}
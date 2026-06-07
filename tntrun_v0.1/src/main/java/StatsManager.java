package plugins_mc.tntrun;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class StatsManager {

    private static final Map<UUID, Stats> stats =
            new HashMap<>();

    public static Stats getStats(UUID uuid) {

        return stats.computeIfAbsent(
                uuid,
                k -> new Stats()
        );
    }public static void saveStats() {

    for (UUID uuid : stats.keySet()) {

        Stats playerStats =
                stats.get(uuid);

        String path =
                "stats." + uuid;

        Main.getInstance()
                .getConfig()
                .set(
                        path + ".wins",
                        playerStats.getWins()
                );

        Main.getInstance()
                .getConfig()
                .set(
                        path + ".deaths",
                        playerStats.getDeaths()
                );

        Main.getInstance()
                .getConfig()
                .set(
                        path + ".gamesPlayed",
                        playerStats.getGamesPlayed()
                );

        Main.getInstance()
                .getConfig()
                .set(
                        path + ".survived",
                        playerStats.getSurvived()
                );
    }

    Main.getInstance().saveConfig();
}public static void loadStats() {

    if (!Main.getInstance()
            .getConfig()
            .contains("stats")) {
        return;
    }

    for (String uuidString :
            Main.getInstance()
                    .getConfig()
                    .getConfigurationSection("stats")
                    .getKeys(false)) {

        UUID uuid =
                UUID.fromString(uuidString);

        Stats playerStats =
                new Stats();

        String path =
                "stats." + uuidString;

        playerStats.setWins(
                Main.getInstance()
                        .getConfig()
                        .getInt(path + ".wins")
        );

        playerStats.setDeaths(
                Main.getInstance()
                        .getConfig()
                        .getInt(path + ".deaths")
        );

        playerStats.setGamesPlayed(
                Main.getInstance()
                        .getConfig()
                        .getInt(path + ".gamesPlayed")
        );

        playerStats.setSurvived(
                Main.getInstance()
                        .getConfig()
                        .getInt(path + ".survived")
        );

        stats.put(
                uuid,
                playerStats
        );
    }
}
}
package plugins_mc.tntrun;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TNTRunCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }

        if (args.length >= 1) {

            if (args[0].equalsIgnoreCase("setwaiting")) {

                ArenaManager.setWaitingLobby(player.getLocation());
ArenaManager.saveWaitingLobby();

        player.sendMessage("§aWaiting lobby set.");
        return true;
}       

if (args[0].equalsIgnoreCase("createarena")) {

    if (args.length != 2) {

        player.sendMessage(
                "§cUsage: /tntrun createarena <name>"
        );

        return true;
    }

    String arenaName = args[1];

    if (ArenaManager.getArena(arenaName) != null) {

        player.sendMessage(
                "§cThis arena already exists."
        );

        return true;
    }

    ArenaManager.createArena(arenaName);
    ArenaManager.saveArenas();
    player.sendMessage(
            "§aArena created: §e" + arenaName
    );

    return true;
}

if (args[0].equalsIgnoreCase("setspawn")) {

    if (args.length != 2) {
        player.sendMessage(
                "§cUsage: /tntrun setspawn <arena>"
        );
        return true;
    }

    Arena arena = ArenaManager.getArena(args[1]);

    if (arena == null) {
        player.sendMessage("§cArena not found.");
        return true;
    }

    arena.setSpawn(player.getLocation());
    ArenaManager.saveArenas();
    player.sendMessage(
            "§aSpawn set for arena §e" + arena.getName()
    );

    return true;
}

if (args[0].equalsIgnoreCase("setpos1")) {

    if (args.length != 2) {
        player.sendMessage(
                "§cUsage: /tntrun setpos1 <arena>"
        );
        return true;
    }

    Arena arena = ArenaManager.getArena(args[1]);

    if (arena == null) {
        player.sendMessage("§cArena not found.");
        return true;
    }

    arena.setPos1(player.getLocation());
    ArenaManager.saveArenas();
    player.sendMessage(
            "§aPos1 set for arena §e" + arena.getName()
    );

    return true;
}

if (args[0].equalsIgnoreCase("setpos2")) {

    if (args.length != 2) {
        player.sendMessage(
                "§cUsage: /tntrun setpos2 <arena>"
        );
        return true;
    }

    Arena arena = ArenaManager.getArena(args[1]);

    if (arena == null) {
        player.sendMessage("§cArena not found.");
        return true;
    }

    arena.setPos2(player.getLocation());
    ArenaManager.saveArenas();

    player.sendMessage(
            "§aPos2 set for arena §e" + arena.getName()
    );

    return true;
}

            if (args[0].equalsIgnoreCase("join")) {

                if (ArenaManager.getWaitingLobby() == null) {
                    player.sendMessage("§cWaiting lobby has not been set.");
                    return true;
                }

                if (Main.getInstance().getQueuePlayers().size()
                        >= Main.MAX_PLAYERS) {

                    player.sendMessage("§cThe queue is full.");
                    return true;
                }

                Main.getInstance()
                        .getQueuePlayers()
                        .add(player.getUniqueId());

                if (Main.getInstance().getQueuePlayers().size()
                        >= Main.MIN_PLAYERS
                        && Main.getInstance().getGameState() == GameState.WAITING) {

                    Main.getInstance().setGameState(GameState.STARTING);

                    new Countdown().runTaskTimer(
                            Main.getInstance(),
                            0L,
                            20L
                    );
                }

                player.teleport(ArenaManager.getWaitingLobby());

                BossBarManager.addPlayer(player);

                player.sendMessage("§aYou joined the waiting lobby.");
                return true;
            }

            if (args[0].equalsIgnoreCase("leave")) {

                Main.getInstance()
                        .getQueuePlayers()
                        .remove(player.getUniqueId());

                BossBarManager.removePlayer(player);

                player.sendMessage(
                        "§cYou left the queue."
                );

                return true;
            }

            if (args[0].equalsIgnoreCase("start")) {

                Main.getInstance().setGameState(
                        GameState.STARTING
                );

                new Countdown().runTaskTimer(
                        Main.getInstance(),
                        0L,
                        20L
                );

                player.sendMessage(
                        "§aCountdown started."
                );

                return true;
            }
            if (args[0].equalsIgnoreCase("arenalist")) {

                player.sendMessage("§6Arenas:");

                for (Arena arena : ArenaManager.getArenas().values()) {
                    player.sendMessage("§e- " + arena.getName());
                }

                return true;
            }

            if (args[0].equalsIgnoreCase("setactive")) {

                if (args.length != 2) {
                    player.sendMessage("§cUsage: /tntrun setactive <arena>");
                    return true;
                }

                Arena arena = ArenaManager.getArena(args[1]);

                if (arena == null) {
                    player.sendMessage("§cArena not found.");
                    return true;
                }

                ArenaManager.setActiveArena(arena);

                player.sendMessage(
                        "§aActive arena set to §e" + arena.getName()
                );

                return true;
            }

           if (args[0].equalsIgnoreCase("testarena")) {

    if (ArenaManager.isInsideArena(player.getLocation())) {
        player.sendMessage("§aYou are inside the arena.");
    } else {
        player.sendMessage("§cYou are outside the arena.");
    }

    return true;
}

if (args[0].equalsIgnoreCase("stats")) {

    Stats stats =
            StatsManager.getStats(
                    player.getUniqueId()
            );

    player.sendMessage("§6§lYour Stats");
    player.sendMessage("§7Wins: §e" + stats.getWins());
    player.sendMessage("§7Deaths: §e" + stats.getDeaths());
    player.sendMessage("§7Games Played: §e" + stats.getGamesPlayed());
    player.sendMessage("§7Survived: §e" + stats.getSurvived());

    player.sendMessage(
            "§7Win Rate: §e"
                    + String.format(
                    "%.1f",
                    stats.getWinRate()
            )
                    + "%"
    );

    return true;
}

if (args[0].equalsIgnoreCase("forcewin")) {

    PlayerEliminationListener.forceWin(player);

    return true;
}
        }

        player.sendMessage("§cUsage:");
        player.sendMessage("§7/tntrun setwaiting");
        player.sendMessage("§7/tntrun createarena <name>");
        player.sendMessage("§7/tntrun setspawn <arena>");
        player.sendMessage("§7/tntrun setpos1 <arena>");
        player.sendMessage("§7/tntrun setpos2 <arena>");
        player.sendMessage("§7/tntrun join");
        player.sendMessage("§7/tntrun leave");
        player.sendMessage("§7/tntrun start");
        player.sendMessage("§7/tntrun arenalist");
        player.sendMessage("§7/tntrun setactive <arena>");
        player.sendMessage("§7/tntrun testarena");
        player.sendMessage("§7/tntrun stats");
        player.sendMessage("§7/tntrun forceWin");

        return true;
    }
}

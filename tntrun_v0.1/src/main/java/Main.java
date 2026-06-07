package plugins_mc.tntrun;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class Main extends JavaPlugin {

    private static Main instance;

    public static final int MIN_PLAYERS = 2;
    public static final int MAX_PLAYERS = 12;

    private GameState gameState;

    private final Set<UUID> alivePlayers = new HashSet<>();
    private final Set<UUID> queuePlayers = new HashSet<>();

    @Override
    public void onEnable() {

        instance = this;
        gameState = GameState.WAITING;

        ArenaManager.loadWaitingLobby();
        ArenaManager.loadArenaPositions();
        ArenaManager.loadArenas();

        StatsManager.loadStats();

        getServer().getPluginManager().registerEvents(
                new BlockBreakListener(this),
                this
        );

        getServer().getPluginManager().registerEvents(
                new PlayerEliminationListener(),
                this
        );

        getServer().getPluginManager().registerEvents(
                new PlayerJoinListener(),
                this
        );

        getCommand("tntrun").setExecutor(
                new TNTRunCommand()
        );

        new ScoreboardManager().runTaskTimer(
                this,
                0L,
                20L
        );

        Bukkit.getScheduler().runTaskTimer(
                this,
                BossBarManager::update,
                0L,
                20L
        );

        new SpectatorHUD().runTaskTimer(
                this,
                0L,
                20L
        );

        getLogger().info(
                "TNTRun enabled!"
        );
    }

         @Override
        public void onDisable() {

        ArenaManager.saveWaitingLobby();
          ArenaManager.saveArenas();

         StatsManager.saveStats();

         getLogger().info(
            "TNTRun disabled!"
        );
}

    public static Main getInstance() {
        return instance;
    }

    public GameState getGameState() {
        return gameState;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public Set<UUID> getAlivePlayers() {
        return alivePlayers;
    }

    public Set<UUID> getQueuePlayers() {
        return queuePlayers;
    }
}
package plugins_mc.tntrun;

import org.bukkit.Location;

import java.util.HashMap;
import java.util.Map;

public class ArenaManager {

    private static Location waitingLobby;
    private static Location arenaSpawn;
    private static Location pos1;
    private static Location pos2;

    private static final Map<String, Arena> arenas =
            new HashMap<>();

    private static Arena activeArena;

    public static Location getWaitingLobby() {
        return waitingLobby;
    }

    public static void setWaitingLobby(Location waitingLobby) {
        ArenaManager.waitingLobby = waitingLobby;
    }
    public static void saveWaitingLobby() {

    Main.getInstance().getConfig().set("waiting", waitingLobby);
    Main.getInstance().saveConfig();
    }

    public static Location getArenaSpawn() {
        return arenaSpawn;
    }

    public static void setArenaSpawn(Location arenaSpawn) {
        ArenaManager.arenaSpawn = arenaSpawn;
    }

    public static Location getPos1() {
        return pos1;
    }

    public static void setPos1(Location pos1) {
        ArenaManager.pos1 = pos1;
    }

    public static Location getPos2() {
        return pos2;
    }

    public static void setPos2(Location pos2) {
        ArenaManager.pos2 = pos2;
    }

    public static void loadWaitingLobby() {

        if (Main.getInstance().getConfig().contains("waiting")) {
            waitingLobby = Main.getInstance()
                    .getConfig()
                    .getLocation("waiting");
        }

        if (Main.getInstance().getConfig().contains("spawn")) {
            arenaSpawn = Main.getInstance()
                    .getConfig()
                    .getLocation("spawn");
        }
    }

    public static boolean isInsideArena(Location location) {

    Arena arena = getActiveArena();

    if (arena == null) {
        return false;
    }

    if (arena.getPos1() == null
            || arena.getPos2() == null) {
        return false;
    }

    if (!location.getWorld().equals(
            arena.getPos1().getWorld()
    )) {
        return false;
    }

    double minX = Math.min(
            arena.getPos1().getX(),
            arena.getPos2().getX()
    );

    double maxX = Math.max(
            arena.getPos1().getX(),
            arena.getPos2().getX()
    );

    double minY = Math.min(
            arena.getPos1().getY(),
            arena.getPos2().getY()
    );

    double maxY = Math.max(
            arena.getPos1().getY(),
            arena.getPos2().getY()
    );

    double minZ = Math.min(
            arena.getPos1().getZ(),
            arena.getPos2().getZ()
    );

    double maxZ = Math.max(
            arena.getPos1().getZ(),
            arena.getPos2().getZ()
    );

    return location.getX() >= minX
            && location.getX() <= maxX
            && location.getY() >= minY
            && location.getY() <= maxY
            && location.getZ() >= minZ
            && location.getZ() <= maxZ;
}

    public static void saveArenaPositions() {

        if (pos1 != null) {
            Main.getInstance().getConfig().set("arena.pos1", pos1);
        }

        if (pos2 != null) {
            Main.getInstance().getConfig().set("arena.pos2", pos2);
        }

        Main.getInstance().saveConfig();
    }

    public static void loadArenaPositions() {

        if (Main.getInstance().getConfig().contains("arena.pos1")) {
            pos1 = Main.getInstance()
                    .getConfig()
                    .getLocation("arena.pos1");
        }

        if (Main.getInstance().getConfig().contains("arena.pos2")) {
            pos2 = Main.getInstance()
                    .getConfig()
                    .getLocation("arena.pos2");
        }
    }

    public static void createArena(String name) {

        arenas.put(
                name.toLowerCase(),
                new Arena(name)
        );
    }

    public static Arena getArena(String name) {

        return arenas.get(
                name.toLowerCase()
        );
    }

    public static Map<String, Arena> getArenas() {
        return arenas;
    }

    public static Arena getActiveArena() {
        return activeArena;
    }

    public static void setActiveArena(Arena arena) {
        activeArena = arena;
    }public static void setArenaSpawn(
        String arenaName,
        Location location
) {

    Arena arena = getArena(arenaName);

    if (arena != null) {
        arena.setSpawn(location);
    }
}

public static void setArenaPos1(
        String arenaName,
        Location location
) {

    Arena arena = getArena(arenaName);

    if (arena != null) {
        arena.setPos1(location);
    }
}

public static void setArenaPos2(
        String arenaName,
        Location location
) {

    Arena arena = getArena(arenaName);

    if (arena != null) {
        arena.setPos2(location);
    }
}public static void saveArenas() {

    for (Arena arena : arenas.values()) {

        String path =
                "arenas."
                        + arena.getName().toLowerCase();

        Main.getInstance()
                .getConfig()
                .set(path + ".spawn",
                        arena.getSpawn());

        Main.getInstance()
                .getConfig()
                .set(path + ".pos1",
                        arena.getPos1());

        Main.getInstance()
                .getConfig()
                .set(path + ".pos2",
                        arena.getPos2());
    }

    Main.getInstance().saveConfig();
}public static void loadArenas() {

    if (!Main.getInstance()
            .getConfig()
            .contains("arenas")) {
        return;
    }

    for (String name :
            Main.getInstance()
                    .getConfig()
                    .getConfigurationSection("arenas")
                    .getKeys(false)) {

        Arena arena = new Arena(name);

        arena.setSpawn(
                Main.getInstance()
                        .getConfig()
                        .getLocation(
                                "arenas." + name + ".spawn"
                        )
        );

        arena.setPos1(
                Main.getInstance()
                        .getConfig()
                        .getLocation(
                                "arenas." + name + ".pos1"
                        )
        );

        arena.setPos2(
                Main.getInstance()
                        .getConfig()
                        .getLocation(
                                "arenas." + name + ".pos2"
                        )
        );

        arenas.put(
                name.toLowerCase(),
                arena
        );
    }
}
}
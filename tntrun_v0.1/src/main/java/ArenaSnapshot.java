package plugins_mc.tntrun;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;

import java.util.HashMap;
import java.util.Map;

public class ArenaSnapshot {
    private static final Map<Location, Material> blocks = new HashMap<>();

    public static void saveArena() {

    blocks.clear();

    Arena arena = ArenaManager.getActiveArena();

    if (arena == null) {
        return;
    }

    if (arena.getPos1() == null
            || arena.getPos2() == null) {
        return;
    }

    Location pos1 = arena.getPos1();
    Location pos2 = arena.getPos2();

    int minX = Math.min(pos1.getBlockX(), pos2.getBlockX());
    int maxX = Math.max(pos1.getBlockX(), pos2.getBlockX());

    int minY = Math.min(pos1.getBlockY(), pos2.getBlockY());
    int maxY = Math.max(pos1.getBlockY(), pos2.getBlockY());

    int minZ = Math.min(pos1.getBlockZ(), pos2.getBlockZ());
    int maxZ = Math.max(pos1.getBlockZ(), pos2.getBlockZ());

    for (int x = minX; x <= maxX; x++) {
        for (int y = minY; y <= maxY; y++) {
            for (int z = minZ; z <= maxZ; z++) {

                Block block = pos1.getWorld()
                        .getBlockAt(x, y, z);

                blocks.put(
                        block.getLocation(),
                        block.getType()
                );
            }
        }
    }
}

    public static void restoreArena() {

        for (Map.Entry<Location, Material> entry
                : blocks.entrySet()) {

            entry.getKey()
                    .getBlock()
                    .setType(entry.getValue());
        }
    }
}
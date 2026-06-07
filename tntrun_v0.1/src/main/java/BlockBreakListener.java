package plugins_mc.tntrun;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class BlockBreakListener implements Listener {

    private final JavaPlugin plugin;

    public BlockBreakListener(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {

        if (event.getTo() == null) {
            return;
        }

        if (Main.getInstance().getGameState() != GameState.RUNNING) {
            return;
        }
        org.bukkit.Location loc = event.getPlayer().getLocation();

        checkBlock(loc.clone().add(0.3, -1, 0.3));
        checkBlock(loc.clone().add(-0.3, -1, 0.3));
        checkBlock(loc.clone().add(0.3, -1, -0.3));
        checkBlock(loc.clone().add(-0.3, -1, -0.3));
    }

   private void checkBlock(org.bukkit.Location location) {

    Block block = location.getBlock();

    if (block.getType() != Material.TNT) {
        return;
    }

    Bukkit.getScheduler().runTaskLater(plugin, () -> {

        if (block.getType() == Material.TNT) {

            block.getWorld().spawnParticle(
                    Particle.CLOUD,
                    block.getLocation().add(0.5, 0.5, 0.5),
                    15,
                    0.2,
                    0.2,
                    0.2,
                    0.05
            );

            block.setType(Material.AIR);
        }

    }, 10L);

}
}
        
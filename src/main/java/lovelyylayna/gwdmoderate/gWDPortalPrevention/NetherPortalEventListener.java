package lovelyylayna.gwdmoderate.gWDPortalPrevention;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerPortalEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

public class NetherPortalEventListener implements Listener {

    PortalPreventionConfigurationLoader<PortalPreventionConfiguration> cfg;

    public NetherPortalEventListener(PortalPreventionConfigurationLoader configLoader) {
        cfg = configLoader;
    }

    @EventHandler
    public void onPlayerPortal(PlayerPortalEvent event) {
        if (event.getCause() == PlayerTeleportEvent.TeleportCause.NETHER_PORTAL && cfg.get().disableNetherTravel) {
            event.setCancelled(true);
            event.getPlayer().sendMessage(Component.text("Hey! Travel through nether portals is currently disabled.").color(NamedTextColor.RED));
        }
    }
}

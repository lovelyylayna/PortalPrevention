package lovelyylayna.gwdmoderate.gWDPortalPrevention;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerPortalEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

public class EndPortalEventListener implements Listener {
    PortalPreventionConfigurationLoader<PortalPreventionConfiguration> cfg;

    public EndPortalEventListener(PortalPreventionConfigurationLoader config) {
        cfg = config;
    }

    @EventHandler
    public void onPlayerPortal(PlayerPortalEvent event) {
        if (event.getCause() == PlayerTeleportEvent.TeleportCause.END_PORTAL && cfg.get().disableEndTravel) {
            event.setCancelled(true);
            event.getPlayer().sendMessage(Component.text("Hey! Travel through end portals is currently disabled.").color(NamedTextColor.RED));
        }
    }
}

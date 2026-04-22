package lovelyylayna.gwdmoderate.gWDPortalPrevention;

import lovelyylayna.gwdmoderate.gWDPortalPrevention.commands.PortalPreventionCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class GWDPortalPrevention extends JavaPlugin {

    private PortalPreventionConfigurationLoader<PortalPreventionConfiguration> config;

    @Override
    public void onEnable() {
        // Plugin startup logic
        config = new PortalPreventionConfigurationLoader<>(getDataFolder(), "config.json", PortalPreventionConfiguration.class);

        getLogger().info("Loaded configuration for PortalPrevention");
        getServer().getPluginManager().registerEvents(new NetherPortalEventListener(config), this);
        getServer().getPluginManager().registerEvents(new EndPortalEventListener(config), this);

        getCommand("portalprevention").setExecutor(new PortalPreventionCommand(config));

        getLogger().info("Travel events are now listening!");
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}

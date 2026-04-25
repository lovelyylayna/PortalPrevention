package lovelyylayna.gwdmoderate.gWDPortalPrevention.commands;

import lovelyylayna.gwdmoderate.gWDPortalPrevention.PortalPreventionConfiguration;
import lovelyylayna.gwdmoderate.gWDPortalPrevention.PortalPreventionConfigurationLoader;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class PortalPreventionCommand implements CommandExecutor, TabCompleter {
    PortalPreventionConfigurationLoader<PortalPreventionConfiguration> cfg;

    public PortalPreventionCommand(PortalPreventionConfigurationLoader<PortalPreventionConfiguration> config) {
        cfg = config;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (args.length < 1) {
            sender.sendMessage("Invalid usage: /portalprevention <subcommand> [args]");
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "nether":
                if (args[1] == null) {
                    sender.sendMessage("Missing parameter: <active>");
                    return true;
                }

                boolean AllowNetherTravel = false;
                if (args[1].toLowerCase().equals("true")) {
                    AllowNetherTravel = true;
                } else if (args[1].toLowerCase().equals("false")) {
                    AllowNetherTravel = false;
                } else {
                    sender.sendMessage("<active> parameter must be a boolean.");
                    return true;
                }

                PortalPreventionConfiguration config = cfg.get();

                config.disableNetherTravel = !AllowNetherTravel;
                cfg.set(config);

                sender.sendMessage("Updated Nether Travel Policy.");
                return true;
            case "end":
                if (args[1] == null) {
                    sender.sendMessage("Missing parameter: <active>");
                    return true;
                }

                boolean AllowEndTravel = false;
                if (args[1].toLowerCase().equals("true")) {
                    AllowEndTravel = true;
                } else if (args[1].toLowerCase().equals("false")) {
                    AllowEndTravel = false;
                } else {
                    sender.sendMessage("<active> parameter must be a boolean.");
                    return true;
                }

                PortalPreventionConfiguration newConfig = cfg.get();
                newConfig.disableEndTravel = !AllowEndTravel;

                cfg.set(newConfig);

                sender.sendMessage("Updated End Travel Policy.");



        }

        return false;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (args.length == 1) {
            return Arrays.asList("nether", "end");
        }

        if (args.length == 2) {
            return Arrays.asList("true", "false");
        }

        return Collections.emptyList();
    }
}

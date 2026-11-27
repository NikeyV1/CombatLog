package de.nikey.combatLog.Command.Subcommand;

import de.nikey.combatLog.CombatLog;
import de.nikey.combatLog.Config.PluginConfig;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.CommandSender;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CheckSubcommand implements Subcommand {
    private final CombatLog plugin;

    public CheckSubcommand(CombatLog plugin) {
        this.plugin = plugin;
    }

    @Override
    public String name() {
        return "check";
    }

    @Override
    public String usage() {
        return "check";
    }

    @Override
    public boolean execute(CommandSender sender, String label, String[] args) {
        PluginConfig config = plugin.getPluginConfig();
        List<String> restrictions = new ArrayList<>();
        if (config.enderChestDisabledInCombat()) restrictions.add("Ender Chest");
        if (config.elytraDisabledInCombat()) restrictions.add("Elytra");
        if (config.teleportingDisabledInCombat()) restrictions.add("teleporting");
        if (config.mendingDisabledInCombat()) restrictions.add("Mending");
        if (config.stopRiptidingInCombat()) restrictions.add("Riptide cooldown");
        if (config.commandWhitelistMode() || !config.restrictedCommands().isEmpty()) restrictions.add("commands");

        sender.sendMessage(Component.text("CombatLog setup check", NamedTextColor.GOLD));
        sender.sendMessage(Component.text("Logout punishment: " + config.logoutPunishmentMode().name().toLowerCase(Locale.ROOT), NamedTextColor.GRAY));
        sender.sendMessage(Component.text("Combat timer: " + config.timerDurationSeconds() + "s (" + config.timerDisplayType() + ")", NamedTextColor.GRAY));
        sender.sendMessage(Component.text("Restrictions: " + (restrictions.isEmpty() ? "none" : String.join(", ", restrictions)), NamedTextColor.GRAY));
        sender.sendMessage(Component.text("Testing: OPs have combatlog.bypass by default; use a player without it.", NamedTextColor.YELLOW));
        List<String> warnings = config.validationWarnings();
        if (warnings.isEmpty()) {
            sender.sendMessage(Component.text("No configuration warnings.", NamedTextColor.GREEN));
        } else {
            warnings.forEach(warning -> sender.sendMessage(Component.text(warning, NamedTextColor.YELLOW)));
        }
        return true;
    }
}

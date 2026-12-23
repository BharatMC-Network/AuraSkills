package dev.aurelium.auraskills.bukkit.commands;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.CommandPermission;
import co.aikar.commands.annotation.Default;
import co.aikar.commands.annotation.Description;
import co.aikar.commands.annotation.Subcommand;
import dev.aurelium.auraskills.bukkit.AuraSkills;
import dev.aurelium.auraskills.bukkit.rewards.custom.CustomRewardMenu;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@CommandAlias("%skills_alias")
@Subcommand("claim")
public class ClaimCommand extends BaseCommand {

    private final AuraSkills plugin;

    public ClaimCommand(AuraSkills plugin) {
        this.plugin = plugin;
    }

    @Default
    @CommandPermission("auraskills.command.claim")
    @Description("Open the custom skills reward claiming menu")
    public void onClaim(Player player) {
        player.openInventory(new CustomRewardMenu(plugin, plugin.getCustomRewardManager(), player).getInventory());
    }
}

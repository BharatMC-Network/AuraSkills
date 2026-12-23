package dev.aurelium.auraskills.bukkit.rewards.custom;

import dev.aurelium.auraskills.api.event.skill.SkillLevelUpEvent;
import dev.aurelium.auraskills.bukkit.AuraSkills;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class CustomRewardListener implements Listener {

    private final AuraSkills plugin;
    private final CustomRewardManager rewardManager;

    public CustomRewardListener(AuraSkills plugin, CustomRewardManager rewardManager) {
        this.plugin = plugin;
        this.rewardManager = rewardManager;
    }

    @EventHandler
    public void onSkillLevelUp(SkillLevelUpEvent event) {
        Player player = event.getPlayer();
        String skillName = event.getSkill().name();
        int newLevel = event.getLevel();

        CustomRewardToken reward = rewardManager.getConfiguredReward(skillName, newLevel);
        if (reward != null) {
            rewardManager.addReward(player, reward);
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&a&lLEVEL UP! &7You unlocked the &e" + reward.getCustomName() + " &7token!"));
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&7Type &b/skills claim &7to activate this buff when you're ready."));
        }
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (event.getInventory().getHolder() instanceof CustomRewardMenu) {
            CustomRewardMenu menu = (CustomRewardMenu) event.getInventory().getHolder();
            menu.handleClick(event);
        }
    }
}

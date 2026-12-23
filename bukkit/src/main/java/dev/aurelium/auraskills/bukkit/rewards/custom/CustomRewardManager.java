package dev.aurelium.auraskills.bukkit.rewards.custom;

import dev.aurelium.auraskills.bukkit.AuraSkills;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CustomRewardManager {

    private final AuraSkills plugin;
    private final NamespacedKey pdcKey;
    private FileConfiguration rewardsConfig;
    private File rewardsFile;

    public CustomRewardManager(AuraSkills plugin) {
        this.plugin = plugin;
        // Keep the same namespace so players don't lose data from the Bharat-core migration
        NamespacedKey key = NamespacedKey.fromString("bharatcore:unclaimed_skill_rewards");
        this.pdcKey = key != null ? key : new NamespacedKey(plugin, "unclaimed_skill_rewards");
        loadConfig();
    }

    public void loadConfig() {
        rewardsFile = new File(plugin.getDataFolder(), "custom_buffs.yml");
        if (!rewardsFile.exists()) {
            try {
                rewardsFile.getParentFile().mkdirs();
                rewardsFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        rewardsConfig = YamlConfiguration.loadConfiguration(rewardsFile);
    }

    public FileConfiguration getRewardsConfig() {
        return rewardsConfig;
    }

    public List<CustomRewardToken> getUnclaimedRewards(Player player) {
        List<CustomRewardToken> list = new ArrayList<>();
        if (!player.getPersistentDataContainer().has(pdcKey, PersistentDataType.STRING)) {
            return list;
        }

        String raw = player.getPersistentDataContainer().get(pdcKey, PersistentDataType.STRING);
        if (raw == null || raw.isEmpty()) return list;

        String[] parts = raw.split("~");
        for (String p : parts) {
            CustomRewardToken reward = CustomRewardToken.fromString(p);
            if (reward != null) list.add(reward);
        }
        return list;
    }

    public void saveUnclaimedRewards(Player player, List<CustomRewardToken> rewards) {
        if (rewards.isEmpty()) {
            player.getPersistentDataContainer().remove(pdcKey);
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (CustomRewardToken r : rewards) {
            sb.append(r.toString()).append("~");
        }
        player.getPersistentDataContainer().set(pdcKey, PersistentDataType.STRING, sb.toString());
    }

    public void addReward(Player player, CustomRewardToken reward) {
        List<CustomRewardToken> rewards = getUnclaimedRewards(player);
        rewards.add(reward);
        saveUnclaimedRewards(player, rewards);
    }

    public void removeReward(Player player, UUID rewardId) {
        List<CustomRewardToken> rewards = getUnclaimedRewards(player);
        rewards.removeIf(r -> r.getId().equals(rewardId));
        saveUnclaimedRewards(player, rewards);
    }

    public CustomRewardToken getConfiguredReward(String skillName, int level) {
        ConfigurationSection section = rewardsConfig.getConfigurationSection("rewards." + skillName.toLowerCase() + "." + level);
        if (section == null) return null;

        String effectType = section.getString("effect", "HASTE");
        int amplifier = section.getInt("amplifier", 0);
        int durationSeconds = section.getInt("duration_seconds", 300);
        String customName = section.getString("name", skillName + " Level " + level + " Reward");

        return new CustomRewardToken(
                UUID.randomUUID(),
                skillName,
                level,
                effectType,
                amplifier,
                durationSeconds,
                customName,
                System.currentTimeMillis()
        );
    }
}

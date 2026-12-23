package dev.aurelium.auraskills.bukkit.rewards.custom;

import java.util.UUID;

public class CustomRewardToken {
    private final UUID id;
    private final String skillName;
    private final int level;
    private final String effectType; // String name of potion effect e.g. "HASTE"
    private final int amplifier;
    private final int durationSeconds;
    private final String customName;
    private final long timestamp;

    public CustomRewardToken(UUID id, String skillName, int level, String effectType, int amplifier, int durationSeconds, String customName, long timestamp) {
        this.id = id;
        this.skillName = skillName;
        this.level = level;
        this.effectType = effectType;
        this.amplifier = amplifier;
        this.durationSeconds = durationSeconds;
        this.customName = customName;
        this.timestamp = timestamp;
    }

    public UUID getId() {
        return id;
    }

    public String getSkillName() {
        return skillName;
    }

    public int getLevel() {
        return level;
    }

    public String getEffectType() {
        return effectType;
    }

    public int getAmplifier() {
        return amplifier;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public String getCustomName() {
        return customName;
    }

    public long getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return id.toString() + ";" + skillName + ";" + level + ";" + effectType + ";" + amplifier + ";" + durationSeconds + ";" + customName + ";" + timestamp;
    }

    public static CustomRewardToken fromString(String str) {
        try {
            String[] parts = str.split(";", 8);
            if (parts.length < 8) return null;
            return new CustomRewardToken(
                    UUID.fromString(parts[0]),
                    parts[1],
                    Integer.parseInt(parts[2]),
                    parts[3],
                    Integer.parseInt(parts[4]),
                    Integer.parseInt(parts[5]),
                    parts[6],
                    Long.parseLong(parts[7])
            );
        } catch (Exception e) {
            return null;
        }
    }
}

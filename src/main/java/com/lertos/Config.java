package com.lertos;

import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.Range;

@ConfigGroup("CombatLevelHider")
public interface Config extends net.runelite.client.config.Config
{

	@ConfigItem(
			keyName = "showFriends",
			name = "Always show friends",
			description = "Keep friends visible regardless of combat level",
			position = 1
	)
	default boolean showFriends()
	{
		return true;
	}

	@ConfigItem(
			keyName = "showClanMembers",
			name = "Always show clan members",
			description = "Keep clan members visible regardless of combat level",
			position = 2
	)
	default boolean showClanMembers()
	{
		return true;
	}

	@ConfigItem(
			keyName = "disableInPvp",
			name = "Disable in PvP",
			description = "Always show players in the Wilderness or on PvP worlds",
			position = 3
	)
	default boolean disableInPvp()
	{
		return true;
	}

	@Range(min = 0, max = 126)
	@ConfigItem(
			keyName = "levelTolerance",
			name = "Combat level tolerance",
			description = "Additional combat levels allowed above yours",
			position = 4
	)
	default int levelTolerance()
	{
		return 0;
	}

	@ConfigItem(
			keyName = "useLevelRange",
			name = "Use Level Range",
			description = "Uses only the level ranges below to determine which levels to show. Does not work with the level tolerance",
			position = 5
	)
	default boolean useLevelRange()
	{
		return false;
	}

	@Range(min = 0, max = 126)
	@ConfigItem(
			keyName = "combatLevelMinimum",
			name = "Minimum Combat Level",
			description = "Used with the Maximum Combat Level setting to show a range.",
			position = 6
	)
	default int combatLevelMinimum()
	{
		return 0;
	}

	@Range(min = 0, max = 126)
	@ConfigItem(
			keyName = "combatLevelMaximum",
			name = "Maximum Combat Level",
			description = "Used with the Minimum Combat Level setting to show a range.",
			position = 7
	)
	default int combatLevelMaximum()
	{
		return 126;
	}

}

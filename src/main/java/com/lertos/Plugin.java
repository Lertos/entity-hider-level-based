package com.lertos;

import com.google.inject.Provides;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.*;
import net.runelite.api.events.GameStateChanged;
import net.runelite.client.callback.RenderCallback;
import net.runelite.client.callback.RenderCallbackManager;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.PluginDescriptor;
import com.google.inject.Provides;
import net.runelite.client.config.ConfigManager;

@Slf4j
@PluginDescriptor(
	name = "Combat Level Hider",
	description = "Hides players with a higher combat level than you",
	tags = {"combat", "level", "hide", "entity", "player"}
)

public class Plugin extends net.runelite.client.plugins.Plugin implements RenderCallback
{
	@Inject
	private Client client;

	@Inject
	private Config config;

	@Inject
	private RenderCallbackManager renderCallbackManager;


	@Override
	protected void startUp() throws Exception
	{
		renderCallbackManager.register(this);
	}

	@Override
	protected void shutDown() throws Exception
	{
		renderCallbackManager.unregister(this);
	}

	private static final int IN_WILDERNESS = 5963;

	private boolean isInWilderness()
	{
		return client.getVarbitValue(IN_WILDERNESS) == 1;
	}

	private boolean isInPvpWorld()
	{
		return WorldType.isPvpWorld(client.getWorldType());
	}

	private boolean isInPvpArea()
	{
		return isInWilderness() || isInPvpWorld();
	}

	@Override
	public boolean addEntity(Renderable renderable, boolean ui)
	{
		// Always render non-player entities
		if (!(renderable instanceof Player))
		{
			return true;
		}

		if (config.disableInPvp() && isInPvpArea())
		{
			return true;
		}

		Player localPlayer = client.getLocalPlayer();
		Player otherPlayer = (Player) renderable;

		// Always render ourselves
		if (localPlayer == null || otherPlayer == localPlayer)
		{
			return true;
		}

		if (config.showFriends() && otherPlayer.isFriend())
		{
			return true;
		}

		if (config.showClanMembers() && otherPlayer.isClanMember())
		{
			return true;
		}

		int myCombatLevel = localPlayer.getCombatLevel();
		int otherCombatLevel = otherPlayer.getCombatLevel();

		// Avoid hiding players while levels are unavailable
		if (myCombatLevel <= 0 || otherCombatLevel <= 0)
		{
			return true;
		}

		// If they are using the level range, check the other player level within the range given
		if (config.useLevelRange())
		{
			return otherCombatLevel >= config.combatLevelMinimum() && otherCombatLevel <= config.combatLevelMaximum();
		}

		return otherCombatLevel <= myCombatLevel + config.levelTolerance();
	}

	@Provides
	Config provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(Config.class);
	}

}

package com.lertos;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class CombatLevelHider
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(Plugin.class);
		RuneLite.main(args);
	}
}
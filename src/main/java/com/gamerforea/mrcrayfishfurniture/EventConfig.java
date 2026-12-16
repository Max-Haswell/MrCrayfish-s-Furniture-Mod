package com.gamerforea.mrcrayfishfurniture;

import net.minecraftforge.common.config.Configuration;

import java.io.File;

public final class EventConfig
{
	public static boolean debug = true;

	public static void init()
	{
		try
		{
			File configDirectory = new File("config", "Events");
			if (!configDirectory.isDirectory() && !configDirectory.mkdirs())
				throw new IllegalStateException("Failed to create config directory: " + configDirectory);

			Configuration cfg = new Configuration(new File(configDirectory, "MrCrayfishFurniture.cfg"));
			String c = Configuration.CATEGORY_GENERAL;
			debug = cfg.getBoolean("debug", c, debug, "Вывод отладочной информации в лог");
			cfg.save();
		}
		catch (Exception exception)
		{
			System.err.println("Failed load config. Use default values.");
			exception.printStackTrace();
		}
	}
}

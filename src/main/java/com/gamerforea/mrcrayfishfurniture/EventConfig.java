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
			Configuration cfg = new Configuration(new File("config", "MrCrayfishFurniture.cfg"));
			String c = Configuration.CATEGORY_GENERAL;
			debug = cfg.getBoolean("debug", c, debug, "Вывод отладочной информации в лог");
			cfg.save();
		}
		catch (Throwable throwable)
		{
			System.err.println("Failed load config. Use default values.");
			throwable.printStackTrace();
		}
	}
}

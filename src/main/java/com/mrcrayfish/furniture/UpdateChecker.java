package com.mrcrayfish.furniture;

import com.gamerforea.mrcrayfishfurniture.ModUtils;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class UpdateChecker
{
	private static final String API = "https://api.github.com/repos/Max-Haswell/MrCrayfish-s-Furniture-Mod/releases/latest";
	private static final Pattern VERSION = Pattern.compile("^v?(\\d+(?:\\.\\d+){1,3})$");
	private static final AtomicBoolean CLIENT_STARTED = new AtomicBoolean();
	private static final AtomicBoolean SERVER_STARTED = new AtomicBoolean();
	private static final AtomicReference<UpdateInfo> CLIENT_RESULT = new AtomicReference<UpdateInfo>();
	private static volatile String currentVersion = "";

	private UpdateChecker() { }

	public static void setCurrentVersion(String version) { currentVersion = version == null ? "" : version.trim(); }
	public static void checkClientOnce() { if (CLIENT_STARTED.compareAndSet(false, true)) checkAsync(true); }
	public static void checkServerOnce() { if (SERVER_STARTED.compareAndSet(false, true)) checkAsync(false); }
	public static UpdateInfo pollClientUpdate() { return CLIENT_RESULT.getAndSet(null); }

	private static void checkAsync(final boolean client)
	{
		Thread thread = new Thread(new Runnable()
		{
			@Override public void run()
			{
				try
				{
					UpdateInfo update = findUpdate();
					if (update == null) return;
					if (client) CLIENT_RESULT.set(update);
					else ModUtils.LOGGER.info("Доступна новая версия MrCrayfish Furniture Mod: " + update.getVersion() + " — " + update.getUrl());
				}
				catch (Exception exception)
				{
					ModUtils.LOGGER.debug("Не удалось проверить обновления MrCrayfish Furniture Mod", exception);
				}
			}
		}, "CFM update checker");
		thread.setDaemon(true);
		thread.start();
	}

	private static UpdateInfo findUpdate() throws Exception
	{
		HttpURLConnection connection = (HttpURLConnection)new URL(API).openConnection();
		connection.setConnectTimeout(5000);
		connection.setReadTimeout(5000);
		connection.setRequestProperty("Accept", "application/vnd.github+json");
		connection.setRequestProperty("User-Agent", "MrCrayfish-Furniture-Mod");
		try
		{
			if (connection.getResponseCode() != HttpURLConnection.HTTP_OK) return null;
			BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream(), Charset.forName("UTF-8")));
			try
			{
				JsonObject release = new JsonParser().parse(reader).getAsJsonObject();
				String tag = release.get("tag_name").getAsString();
				if (compare(tag, currentVersion) > 0) return new UpdateInfo(tag, release.get("html_url").getAsString());
				return null;
			}
			finally { reader.close(); }
		}
		finally { connection.disconnect(); }
	}

	private static int compare(String left, String right)
	{
		Matcher a = VERSION.matcher(left);
		Matcher b = VERSION.matcher(right);
		if (!a.matches() || !b.matches()) return 0;
		String[] x = a.group(1).split("\\.");
		String[] y = b.group(1).split("\\.");
		for (int i = 0; i < Math.max(x.length, y.length); i++)
		{
			int xi = i < x.length ? Integer.parseInt(x[i]) : 0;
			int yi = i < y.length ? Integer.parseInt(y[i]) : 0;
			if (xi != yi) return xi < yi ? -1 : 1;
		}
		return 0;
	}
}

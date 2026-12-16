package com.mrcrayfish.furniture;

public final class UpdateInfo
{
	private final String version;
	private final String url;

	public UpdateInfo(String version, String url)
	{
		this.version = version;
		this.url = url;
	}

	public String getVersion() { return this.version; }
	public String getUrl() { return this.url; }
}

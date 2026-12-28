package com.mrcrayfish.furniture.gui;

import java.util.ArrayList;
import java.util.List;

import com.mrcrayfish.furniture.network.PacketHandler;
import com.mrcrayfish.furniture.network.message.MessageMailboxRecipients;
import com.mrcrayfish.furniture.network.message.MessageMailboxRequest;
import com.mrcrayfish.furniture.network.message.MessageMailboxSend;
import com.mrcrayfish.furniture.tileentity.MailboxSavedData;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.StatCollector;
import org.lwjgl.input.Keyboard;

public class GuiMailboxRecipients extends GuiScreen
{
	private static final int PAGE_SIZE = 6;
	private final int x, y, z;
	private List<MailboxSavedData.Recipient> recipients = new ArrayList<MailboxSavedData.Recipient>();
	private int page;
	private long recipientsVersion;
	private boolean loaded;

	public GuiMailboxRecipients(int x, int y, int z)
	{
		this.x = x;
		this.y = y;
		this.z = z;
	}

	@Override
	public void initGui()
	{
		MessageMailboxRecipients.clearLatest();
		this.recipients = new ArrayList<MailboxSavedData.Recipient>();
		this.loaded = false;
		this.recipientsVersion = MessageMailboxRecipients.getVersion();
		this.buttonList.clear();
		PacketHandler.INSTANCE.sendToServer(new MessageMailboxRequest());
		this.addPageButtons();
	}

	@Override
	public void updateScreen()
	{
		super.updateScreen();
		long version = MessageMailboxRecipients.getVersion();
		if (version != this.recipientsVersion)
		{
			this.recipientsVersion = version;
			this.recipients = MessageMailboxRecipients.getLatestRecipients();
			this.loaded = true;
			this.page = 0;
			this.addPageButtons();
		}
	}

	private void addPageButtons()
	{
		this.buttonList.clear();
		int left = this.width / 2 - 100;
		int top = this.height / 2 - 70;
		int start = this.page * PAGE_SIZE;
		for (int i = 0; i < PAGE_SIZE && start + i < this.recipients.size(); i++)
		{
			MailboxSavedData.Recipient recipient = this.recipients.get(start + i);
			this.buttonList.add(new GuiButton(i, left, top + i * 22, 200, 20, recipient.name));
		}
		this.buttonList.add(new GuiButton(10, left, top + PAGE_SIZE * 22 + 2, 60, 20, "<"));
		this.buttonList.add(new GuiButton(11, left + 70, top + PAGE_SIZE * 22 + 2, 60, 20, ">"));
		this.buttonList.add(new GuiButton(12, left + 140, top + PAGE_SIZE * 22 + 2, 60, 20, StatCollector.translateToLocal("gui.cancel")));
		this.updatePageButtons();
	}

	private void updatePageButtons()
	{
		for (Object object : this.buttonList)
		{
			GuiButton button = (GuiButton) object;
			if (button.id == 10)
				button.enabled = this.page > 0;
			else if (button.id == 11)
				button.enabled = (this.page + 1) * PAGE_SIZE < this.recipients.size();
		}
	}

	@Override
	protected void actionPerformed(GuiButton button)
	{
		if (button.id >= 0 && button.id < PAGE_SIZE)
		{
			int index = this.page * PAGE_SIZE + button.id;
			if (index >= 0 && index < this.recipients.size())
			{
				MailboxSavedData.Recipient recipient = this.recipients.get(index);
				PacketHandler.INSTANCE.sendToServer(new MessageMailboxSend(recipient.id, this.x, this.y, this.z));
				this.mc.displayGuiScreen(null);
			}
		}
		else if (button.id == 10 && this.page > 0)
		{
			this.page--;
			this.addPageButtons();
		}
		else if (button.id == 11 && (this.page + 1) * PAGE_SIZE < this.recipients.size())
		{
			this.page++;
			this.addPageButtons();
		}
		else if (button.id == 12)
		{
			this.mc.displayGuiScreen(null);
		}
	}

	@Override
	public void drawScreen(int mouseX, int mouseY, float partialTicks)
	{
		this.drawDefaultBackground();
		String title = StatCollector.translateToLocal("gui.cfm.mailbox.recipients");
		this.drawCenteredString(this.fontRendererObj, title, this.width / 2, this.height / 2 - 94, 0xFFFFFF);
		if (this.loaded && this.recipients.isEmpty())
		{
			String empty = StatCollector.translateToLocal("gui.cfm.mailbox.no_recipients");
			this.drawCenteredString(this.fontRendererObj, empty, this.width / 2, this.height / 2 - 4, 0xAAAAAA);
		}
		super.drawScreen(mouseX, mouseY, partialTicks);
	}

	@Override
	protected void keyTyped(char typedChar, int keyCode)
	{
		if (keyCode == Keyboard.KEY_ESCAPE)
			this.mc.displayGuiScreen(null);
		else
			super.keyTyped(typedChar, keyCode);
	}
}

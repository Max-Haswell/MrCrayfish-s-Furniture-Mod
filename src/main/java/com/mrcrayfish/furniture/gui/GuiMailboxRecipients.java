package com.mrcrayfish.furniture.gui;

import java.util.ArrayList;
import java.util.List;

import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import com.mrcrayfish.furniture.network.PacketHandler;
import com.mrcrayfish.furniture.network.message.MessageMailboxRecipients;
import com.mrcrayfish.furniture.network.message.MessageMailboxRequest;
import com.mrcrayfish.furniture.network.message.MessageMailboxSend;
import com.mrcrayfish.furniture.tileentity.MailboxSavedData;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;
import org.lwjgl.input.Keyboard;

public class GuiMailboxRecipients extends GuiScreen
{
	private static final int PAGE_SIZE = 6;
	private final int x, y, z;
	private final List<MailboxSavedData.Recipient> recipients = new ArrayList<MailboxSavedData.Recipient>();
	private final GuiButton[] recipientButtons = new GuiButton[PAGE_SIZE];
	private GuiTextField searchField;
	private GuiTextField letterField;
	private GuiButton previousButton;
	private GuiButton nextButton;
	private GuiButton sendParcelButton;
	private GuiButton sendLetterButton;
	private GuiButton cancelButton;
	private MailboxSavedData.Recipient selected;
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
		Keyboard.enableRepeatEvents(true);
		MessageMailboxRecipients.clearLatest();
		this.recipients.clear();
		this.selected = null;
		this.loaded = false;
		this.recipientsVersion = MessageMailboxRecipients.getVersion();
		this.buttonList.clear();

		int left = this.width / 2 - 190;
		int top = this.height / 2 - 105;
		this.searchField = new GuiTextField(this.fontRendererObj, left, top + 16, 145, 18);
		this.searchField.setMaxStringLength(32);
		this.letterField = new GuiTextField(this.fontRendererObj, left + 160, top + 47, 210, 20);
		this.letterField.setMaxStringLength(256);
		for (int i = 0; i < PAGE_SIZE; i++)
		{
			this.recipientButtons[i] = new GuiButton(i, left, top + 40 + i * 22, 145, 20, "");
			this.buttonList.add(this.recipientButtons[i]);
		}
		this.previousButton = new GuiButton(10, left, top + 176, 48, 20, "<");
		this.nextButton = new GuiButton(11, left + 50, top + 176, 48, 20, ">");
		this.cancelButton = new GuiButton(12, left + 100, top + 176, 45, 20, StatCollector.translateToLocal("gui.cancel"));
		this.sendParcelButton = new GuiButton(20, left + 160, top + 90, 100, 20, StatCollector.translateToLocal("gui.cfm.mailbox.send_parcel"));
		this.sendLetterButton = new GuiButton(21, left + 265, top + 90, 105, 20, StatCollector.translateToLocal("gui.cfm.mailbox.send_letter"));
		this.buttonList.add(this.previousButton);
		this.buttonList.add(this.nextButton);
		this.buttonList.add(this.cancelButton);
		this.buttonList.add(this.sendParcelButton);
		this.buttonList.add(this.sendLetterButton);
		this.refreshRecipientButtons();
		PacketHandler.INSTANCE.sendToServer(new MessageMailboxRequest());
	}

	@Override
	public void onGuiClosed()
	{
		Keyboard.enableRepeatEvents(false);
	}

	@Override
	public void updateScreen()
	{
		super.updateScreen();
		long version = MessageMailboxRecipients.getVersion();
		if (version != this.recipientsVersion)
		{
			this.recipientsVersion = version;
			this.recipients.clear();
			this.recipients.addAll(MessageMailboxRecipients.getLatestRecipients());
			this.loaded = true;
			this.page = 0;
			this.refreshRecipientButtons();
		}
		if (this.searchField != null && this.searchField.getText().length() > 0)
			this.page = Math.min(this.page, Math.max(0, (this.filteredRecipients().size() - 1) / PAGE_SIZE));
		this.refreshRecipientButtons();
		this.sendParcelButton.enabled = this.selected != null && this.hasFilledParcel();
		this.sendLetterButton.enabled = this.selected != null && this.letterField.getText().trim().length() > 0;
	}

	private List<MailboxSavedData.Recipient> filteredRecipients()
	{
		List<MailboxSavedData.Recipient> filtered = new ArrayList<MailboxSavedData.Recipient>();
		String query = this.searchField == null ? "" : this.searchField.getText().trim().toLowerCase();
		for (MailboxSavedData.Recipient recipient : this.recipients)
			if (query.length() == 0 || recipient.name.toLowerCase().contains(query))
				filtered.add(recipient);
		return filtered;
	}

	private void refreshRecipientButtons()
	{
		List<MailboxSavedData.Recipient> filtered = this.filteredRecipients();
		int start = this.page * PAGE_SIZE;
		for (int i = 0; i < PAGE_SIZE; i++)
		{
			int index = start + i;
			GuiButton button = this.recipientButtons[i];
			if (button == null)
				continue;
			button.visible = index < filtered.size();
			button.enabled = button.visible;
			if (button.visible)
			{
				MailboxSavedData.Recipient recipient = filtered.get(index);
				button.displayString = recipient.name;
				if (this.selected != null && this.selected.id.equals(recipient.id))
					button.displayString = "> " + recipient.name;
			}
		}
		if (this.previousButton != null)
		{
			this.previousButton.enabled = this.page > 0;
			this.nextButton.enabled = start + PAGE_SIZE < filtered.size();
		}
	}

	private boolean hasFilledParcel()
	{
		if (this.mc == null || this.mc.thePlayer == null)
			return false;
		for (ItemStack stack : this.mc.thePlayer.inventory.mainInventory)
		{
			if (stack == null || (stack.getItem() != MrCrayfishFurnitureMod.itemEnvelopeSigned && stack.getItem() != MrCrayfishFurnitureMod.itemPackageSigned) || !stack.hasTagCompound())
				continue;
			String key = stack.getItem() == MrCrayfishFurnitureMod.itemEnvelopeSigned ? "Envelope" : "Package";
			if (stack.getTagCompound().hasKey(key, 10) && stack.getTagCompound().getCompoundTag(key).getTagList("Items", 10).tagCount() > 0)
				return true;
		}
		return false;
	}

	@Override
	protected void actionPerformed(GuiButton button)
	{
		if (button.id >= 0 && button.id < PAGE_SIZE)
		{
			List<MailboxSavedData.Recipient> filtered = this.filteredRecipients();
			int index = this.page * PAGE_SIZE + button.id;
			if (index < filtered.size())
			{
				this.selected = filtered.get(index);
				this.refreshRecipientButtons();
			}
		}
		else if (button.id == 10 && this.page > 0)
		{
			this.page--;
			this.refreshRecipientButtons();
		}
		else if (button.id == 11 && (this.page + 1) * PAGE_SIZE < this.filteredRecipients().size())
		{
			this.page++;
			this.refreshRecipientButtons();
		}
		else if (button.id == 20 && this.selected != null && this.hasFilledParcel())
		{
			PacketHandler.INSTANCE.sendToServer(new MessageMailboxSend(this.selected.id, this.x, this.y, this.z));
			this.mc.displayGuiScreen(null);
		}
		else if (button.id == 21 && this.selected != null && this.letterField.getText().trim().length() > 0)
		{
			PacketHandler.INSTANCE.sendToServer(new MessageMailboxSend(this.selected.id, this.x, this.y, this.z, this.letterField.getText().trim()));
			this.mc.displayGuiScreen(null);
		}
		else if (button.id == 12)
			this.mc.displayGuiScreen(null);
	}

	@Override
	protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws java.io.IOException
	{
		super.mouseClicked(mouseX, mouseY, mouseButton);
		if (this.searchField != null)
		{
			int oldPage = this.page;
			this.searchField.mouseClicked(mouseX, mouseY, mouseButton);
			if (this.page != oldPage)
				this.refreshRecipientButtons();
		}
		if (this.letterField != null)
			this.letterField.mouseClicked(mouseX, mouseY, mouseButton);
	}

	@Override
	protected void keyTyped(char typedChar, int keyCode) throws java.io.IOException
	{
		if (keyCode == Keyboard.KEY_ESCAPE)
		{
			this.mc.displayGuiScreen(null);
			return;
		}
		if (this.searchField != null && this.searchField.textboxKeyTyped(typedChar, keyCode))
		{
			this.page = 0;
			this.refreshRecipientButtons();
			return;
		}
		if (this.letterField != null && this.letterField.textboxKeyTyped(typedChar, keyCode))
		{
			this.sendLetterButton.enabled = this.selected != null && this.letterField.getText().trim().length() > 0;
			return;
		}
		super.keyTyped(typedChar, keyCode);
	}

	@Override
	public void drawScreen(int mouseX, int mouseY, float partialTicks)
	{
		this.drawDefaultBackground();
		int left = this.width / 2 - 190;
		int top = this.height / 2 - 105;
		this.drawString(this.fontRendererObj, StatCollector.translateToLocal("gui.cfm.mailbox.recipients"), left, top - 10, 0xFFFFFF);
		this.drawString(this.fontRendererObj, StatCollector.translateToLocal("gui.cfm.mailbox.search"), left, top + 4, 0xCCCCCC);
		this.drawString(this.fontRendererObj, StatCollector.translateToLocal("gui.cfm.mailbox.write_letter"), left + 160, top + 30, 0xCCCCCC);
		if (this.selected != null)
			this.drawString(this.fontRendererObj, StatCollector.translateToLocal("gui.cfm.mailbox.selected") + " " + this.selected.name, left + 160, top + 78, 0xFFFFFF);
		if (this.loaded && this.filteredRecipients().isEmpty())
			this.drawString(this.fontRendererObj, StatCollector.translateToLocal("gui.cfm.mailbox.no_recipients"), left, top + 48, 0xAAAAAA);
		this.searchField.drawTextBox();
		this.letterField.drawTextBox();
		super.drawScreen(mouseX, mouseY, partialTicks);
	}
}

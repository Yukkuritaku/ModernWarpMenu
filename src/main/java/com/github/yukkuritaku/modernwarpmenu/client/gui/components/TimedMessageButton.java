package com.github.yukkuritaku.modernwarpmenu.client.gui.components;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;


public class TimedMessageButton extends Button {
    private Component originalMessage;
    private long timedMessageExpiryTime;

    public TimedMessageButton(int x, int y, Component message, OnPress onPress, CreateNarration createNarration) {
        super(x, y, BIG_WIDTH, DEFAULT_HEIGHT, message, onPress, createNarration);
    }


    /**
     * Set a temporary label text for this button that will revert to the original label text after the given
     * time has elapsed.
     *
     * @param message the temporary label text
     * @param time the time in milliseconds this label text should be shown for
     */
    public void setTimedMessage(Component message, int time) {
        // Clicking again while the temporary text is shown must not make it the original one
        if (this.timedMessageExpiryTime <= 0) {
            this.originalMessage = this.getMessage();
        }
        this.timedMessageExpiryTime = Util.getMillis() + time;
        this.setMessage(message);
    }

    @Override
    protected void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        this.checkTimedMessage();
        this.extractDefaultSprite(graphics);
        this.extractDefaultLabel(graphics.textRendererForWidget(this, GuiGraphicsExtractor.HoveredTextEffects.NONE));
    }

    private void checkTimedMessage() {
        if (this.timedMessageExpiryTime > 0 && Util.getMillis() > this.timedMessageExpiryTime) {
            this.timedMessageExpiryTime = -1;
            this.setMessage(this.originalMessage);
        }
    }
}

package com.hero.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public final class HeroMenuScreen extends Screen {
    private TextFieldWidget playerName;
    private TextFieldWidget amount;
    private String status = "Choose a shortcut or send a payment";

    public HeroMenuScreen() { super(Text.literal("HERO CLIENT")); }

    @Override
    protected void init() {
        int cx = width / 2;
        int top = height / 2 - 105;
        int w = 118;
        int gap = 8;
        String[] commands = {"ah", "sell", "shop", "shardshop"};
        for (int i = 0; i < commands.length; i++) {
            final String cmd = commands[i];
            int col = i % 2, row = i / 2;
            addDrawableChild(ButtonWidget.builder(Text.literal("/" + cmd), b -> {
                HeroClient.runServerCommand(cmd);
                close();
            }).dimensions(cx - w - gap / 2 + col * (w + gap), top + row * 27, w, 22).build());
        }

        int formY = top + 64;
        playerName = new TextFieldWidget(textRenderer, cx - 122, formY, 244, 20, Text.literal("Player name"));
        playerName.setPlaceholder(Text.literal("Player name"));
        addDrawableChild(playerName);
        amount = new TextFieldWidget(textRenderer, cx - 122, formY + 27, 244, 20, Text.literal("Amount"));
        amount.setPlaceholder(Text.literal("Amount"));
        amount.setMaxLength(16);
        addDrawableChild(amount);
        addDrawableChild(ButtonWidget.builder(Text.literal("SEND PAY"), b -> sendPay())
                .dimensions(cx - 122, formY + 55, 244, 23).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("CLOSE"), b -> close())
                .dimensions(cx - 50, formY + 85, 100, 20).build());
    }

    private void sendPay() {
        String name = playerName.getText().trim();
        String value = amount.getText().trim();
        if (!name.matches("[A-Za-z0-9_]{1,16}")) { status = "Enter a valid player name"; return; }
        if (!value.matches("[1-9][0-9]{0,14}")) { status = "Enter a positive whole-number amount"; return; }
        HeroClient.runServerCommand("pay " + name + " " + value);
        status = "Payment command sent";
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int cx = width / 2;
        int top = height / 2 - 125;
        context.fill(cx - 145, top, cx + 145, top + 235, 0xEE111323);
        context.fill(cx - 145, top, cx + 145, top + 3, 0xFF9B5CFF);
        context.drawCenteredTextWithShadow(textRenderer, "HERO CLIENT", cx, top + 12, 0xFFB9F7FF);
        context.drawCenteredTextWithShadow(textRenderer, "SERVER: " + serverAddress(), cx, top + 31, 0xFFB7A6FF);
        context.drawCenteredTextWithShadow(textRenderer, status, cx, top + 215, 0xFF9FEAFF);
        super.render(context, mouseX, mouseY, delta);
    }

    private String serverAddress() {
        var client = net.minecraft.client.MinecraftClient.getInstance();
        if (client.getCurrentServerEntry() == null) return "Singleplayer / Not connected";
        return client.getCurrentServerEntry().address;
    }

    @Override public boolean shouldPause() { return false; }
}

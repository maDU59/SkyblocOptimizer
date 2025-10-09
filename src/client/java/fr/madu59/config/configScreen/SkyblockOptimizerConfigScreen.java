package fr.madu59.config.configScreen;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;

import fr.madu59.config.SettingsManager;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

public class SkyblockOptimizerConfigScreen extends Screen {
    private MyConfigListWidget list;

    private final String INDENT = " ⤷  ";

    protected SkyblockOptimizerConfigScreen(Screen parent) {
        super(Text.literal("Skyblock Optimizer config"));
        this.parent = parent;
    }

    private final Screen parent;

    @Override
    protected void init() {
        super.init();
        // Create the scrolling list
        this.list = new MyConfigListWidget(this.client, this.width, this.height - 80, 40, 26);

        // Example: Add categories + buttons
        list.addCategory("fresh-loot-highlight.config.category_slot_highlighter");
        list.addButton(SettingsManager.ENABLE_HIDING_AFK_PLAYERS, btn -> {
            SettingsManager.ENABLE_HIDING_AFK_PLAYERS.setToNextValue();
        });
        

        ButtonWidget doneButton = ButtonWidget.builder(Text.literal("Done"), b -> {
            this.client.setScreen(this.parent);
            SettingsManager.saveSettings(SettingsManager.ALL_OPTIONS);
        }).dimensions(this.width / 2 - 50, this.height - 30, 100, 20).build();

        this.addDrawableChild(this.list);
        this.addDrawableChild(doneButton);
    }

    @Override
    public void close() {
        this.client.setScreen(this.parent);
        SettingsManager.saveSettings(SettingsManager.ALL_OPTIONS);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.list.render(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 15, 0xFFFFFF);
    }
}
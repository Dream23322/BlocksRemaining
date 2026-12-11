package com.blocksremaining;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import org.polyfrost.oneconfig.api.config.v1.annotations.Dropdown;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;
import org.polyfrost.oneconfig.api.config.v1.annotations.Slider;
import org.polyfrost.oneconfig.api.config.v1.annotations.Text;
import org.polyfrost.compose.render.PolyColor;
import org.polyfrost.oneconfig.api.hud.v1.Hud;
import org.polyfrost.oneconfig.api.hud.v1.HudManager;
import org.polyfrost.oneconfig.api.hud.v1.TextRun;
import org.polyfrost.oneconfig.api.hud.v1.TextHud;

public final class BlocksHud extends TextHud {
    @Text(title = "Text format", description = "Use %blocks% for the number of blocks.")
    public String format = "[%blocks%]";

    @Dropdown(title = "Count scope", options = {"Entire inventory", "Hotbar", "Selected stack"})
    public int scope = 0;

    @Switch(title = "Only count selected block type", description = "Counts matching blocks only. Hold a block to use this option.")
    public boolean selectedOnly = false;

    @Switch(title = "Hide when empty")
    public boolean hideWhenEmpty = false;

    @Switch(title = "Yellow when low", description = "Use yellow text below the yellow threshold.", category = "Thresholds")
    public boolean yellowEnabled = false;

    @Slider(title = "Yellow below", description = "Turns yellow when the count is less than this value.", min = 0, max = 2305, step = 1, category = "Thresholds")
    public int yellowBelow = 64;

    @Switch(title = "Red when very low", description = "Use red text below the red threshold. Red takes priority over yellow.", category = "Thresholds")
    public boolean redEnabled = false;

    @Slider(title = "Red below", description = "Turns red when the count is less than this value.", min = 0, max = 2305, step = 1, category = "Thresholds")
    public int redBelow = 16;

    @Switch(title = "Only show below threshold", description = "Hide the HUD unless the count is below the visibility threshold.", category = "Thresholds")
    public boolean onlyShowBelow = false;

    @Slider(title = "Show below", description = "Show the HUD when the count is less than this value.", min = 0, max = 2305, step = 1, category = "Thresholds")
    public int showBelow = 64;

    private static final PolyColor YELLOW = new PolyColor(0xFFFFFF55);
    private static final PolyColor RED = new PolyColor(0xFFFF5555);
    private int count;

    public BlocksHud() {
        super("blocksremaining.json", "Blocks Remaining", Hud.Category.getPLAYER(), "", "");
        setBgColor(0xFF000000);
        setBgRadius(0f);
        setTextColor(0xFFFFFFFF);
        setShowBackground(true);
    }

    @Override
    protected String getText() {
        if (!isReal()) { count = 64; return format.replace("%blocks%", "64"); }
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) { count = 0; return format.replace("%blocks%", "0"); }
        Inventory inventory = mc.player.inventory;
        ItemStack held = mc.player.getMainHandItem();
        count = BlockCounter.count(scope, selectedOnly, snapshot(held), i -> snapshot(inventory.getItem(i)));
        return format.replace("%blocks%", Integer.toString(count));
    }

    @Override
    protected List<TextRun> getTextRuns() {
        String text = getText();
        PolyColor color = switch (Thresholds.color(count, yellowEnabled, yellowBelow, redEnabled, redBelow)) {
            case YELLOW -> YELLOW;
            case RED -> RED;
            case NORMAL -> null;
        };
        return List.of(new TextRun(text, color, false, false, false));
    }

    private static BlockCounter.Stack snapshot(ItemStack stack) {
        if (stack == null) return null;
        return new BlockCounter.Stack(stack.getItem() instanceof BlockItem, stack.getItem(), stack.getDamageValue(), stack.count);
    }

    @Override public boolean shouldShow() {
        return !isReal() || HudManager.isPreviewing(this) || Thresholds.visible(count, hideWhenEmpty, onlyShowBelow, showBelow);
    }
    @Override public boolean showByDefault() { return true; }
    @Override public long updateFrequency() { return 50_000_000L; }
}

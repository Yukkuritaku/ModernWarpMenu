package com.github.yukkuritaku.modernwarpmenu.state;

import com.github.yukkuritaku.modernwarpmenu.client.gui.screens.ModernWarpScreen;
import com.github.yukkuritaku.modernwarpmenu.data.layout.Layout;
import com.github.yukkuritaku.modernwarpmenu.data.skyblockconstants.menu.Menu;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;

public class ModernWarpMenuState {
    private static Layout overworldLayout;
    // null when a resource pack replaces only the normal layout
    private static Layout overworldLayout219;
    private static Layout overworldLayout329;
    private static Layout riftLayout;
    private static boolean openConfigMenuRequested;

    /**
     * Gets the constants corresponding to the given SkyBlock menu.
     *
     * @param menu the SkyBlock menu to get a constants for
     * @return {@code riftLayout} if {@code Menu.PORHTAL} is provided, {@code overworldLayout} otherwise
     */
    public static Layout getLayoutForMenu(Menu menu) {
        if (menu == Menu.PORHTAL) {
            return getRiftLayout();
        } else {
            return getOverworldLayout();
        }
    }

    /**
     * Gets the overworld layout that fits the current window best.
     * The limits are about halfway between 16:9 (1.78), 21:9 (2.39) and 32:9 (3.56).
     */
    public static Layout getOverworldLayout() {
        Window window = Minecraft.getInstance().getWindow();
        double aspectRatio = (double) window.getWidth() / window.getHeight();
        if (aspectRatio > 3.0 && overworldLayout329 != null) return overworldLayout329;
        if (aspectRatio > 2.1 && overworldLayout219 != null) return overworldLayout219;
        return overworldLayout;
    }

    /**
     * Gets the name of the given layout for the debug overlay
     */
    public static String getLayoutName(Layout layout) {
        if (layout == overworldLayout329) return "32:9";
        if (layout == overworldLayout219) return "21:9";
        return layout == riftLayout ? "Rift" : "16:9";
    }

    public static Layout getRiftLayout() {
        return riftLayout;
    }

    public static boolean isModernWarpMenuOpen() {
        return Minecraft.getInstance().gui.screen() instanceof ModernWarpScreen;
    }

    public static boolean isOpenConfigMenuRequested() {
        return openConfigMenuRequested;
    }

    public static void setOverworldLayout(Layout overworldLayout) {
        ModernWarpMenuState.overworldLayout = overworldLayout;
    }

    public static void setWideOverworldLayouts(Layout layout219, Layout layout329) {
        overworldLayout219 = layout219;
        overworldLayout329 = layout329;
    }

    public static void setRiftLayout(Layout riftLayout) {
        ModernWarpMenuState.riftLayout = riftLayout;
    }

    public static void setOpenConfigMenuRequested(boolean openConfigMenuRequested) {
        ModernWarpMenuState.openConfigMenuRequested = openConfigMenuRequested;
    }
}

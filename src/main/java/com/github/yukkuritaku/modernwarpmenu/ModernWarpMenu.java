package com.github.yukkuritaku.modernwarpmenu;

import com.github.yukkuritaku.modernwarpmenu.client.resources.LayoutManager;
import com.github.yukkuritaku.modernwarpmenu.client.resources.SkyBlockConstantsManager;
import com.github.yukkuritaku.modernwarpmenu.commands.ModernWarpMenuCommand;
import com.github.yukkuritaku.modernwarpmenu.compat.modmenu.UpdateDetection;
import com.github.yukkuritaku.modernwarpmenu.data.settings.SettingsManager;
import com.github.yukkuritaku.modernwarpmenu.listeners.ChatListener;
import com.github.yukkuritaku.modernwarpmenu.listeners.SkyBlockJoinListener;
import com.github.yukkuritaku.modernwarpmenu.listeners.WarpMenuListener;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;

public class ModernWarpMenu implements ClientModInitializer {

	public static final String MOD_ID = "modernwarpmenu";
	private static ModernWarpMenu instance;
    private final KeyMapping.Category category = KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MOD_ID, "modern_warp_menu"));
	private final KeyMapping keyOpenWarpMenu = KeyMappingHelper.registerKeyMapping(new KeyMapping("modernwarpmenu.key.openWarpMenu",
			InputConstants.KEY_M, this.category));

	private final SkyBlockConstantsManager skyBlockConstantsManager = new SkyBlockConstantsManager();
	private final LayoutManager layoutManager = new LayoutManager();

	public ModernWarpMenu(){
		instance = this;
	}

	@Override
	public void onInitializeClient() {
		SettingsManager.init();
		ModernWarpMenuCommand.registerCommands();
		FabricLoader.getInstance().getModContainer(MOD_ID).ifPresent(modContainer -> ResourceLoader.registerBuiltinPack(Identifier.fromNamespaceAndPath(MOD_ID, "ultra_wide_layout_219"),
                modContainer,
                Component.literal("21:9 Ultra wide layout pack"),
                PackActivationType.NORMAL));
		//TODO Port 32:9 layout then enable it
		/*FabricLoader.getInstance().getModContainer(MOD_ID).ifPresent(modContainer -> ResourceLoader.registerBuiltinPack(Identifier.fromNamespaceAndPath(MOD_ID, "ultra_wide_layout_329"),
				modContainer,
				Component.literal("32:9 Ultra wide layout pack"),
				PackActivationType.NORMAL));*/
		ResourceLoader.get(PackType.CLIENT_RESOURCES).registerReloadListener(Identifier.fromNamespaceAndPath(MOD_ID, "skyblock_constants"), this.skyBlockConstantsManager);
		ResourceLoader.get(PackType.CLIENT_RESOURCES).registerReloadListener(Identifier.fromNamespaceAndPath(MOD_ID, "layouts"), this.layoutManager);
		new ChatListener().registerEvents();
		new SkyBlockJoinListener().registerEvents();
		new WarpMenuListener().registerEvents();
	}

	public static boolean updateAvailable(){
		if (FabricLoader.getInstance().isModLoaded("modmenu")){
			return new UpdateDetection().hasUpdateAvailable();
		}
		return false;
	}

	public SkyBlockConstantsManager getSkyBlockConstantsManager() {
		return skyBlockConstantsManager;
	}

	/**
	 * Returns the given language key path with the mod ID prepended
	 */
	public static String getFullLanguageKey(String path) {
		return MOD_ID + "." + path;
	}

	public static ModernWarpMenu getInstance() {
		return instance;
	}


	public KeyMapping getKeyOpenWarpMenu() {
		return this.keyOpenWarpMenu;
	}
}

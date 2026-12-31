package com.github.yukkuritaku.modernwarpmenu.client.resources;

import com.github.yukkuritaku.modernwarpmenu.ModernWarpMenu;
import com.github.yukkuritaku.modernwarpmenu.data.layout.Layout;
import com.github.yukkuritaku.modernwarpmenu.data.layout.Warp;
import com.github.yukkuritaku.modernwarpmenu.data.layout.WarpIcon;
import com.github.yukkuritaku.modernwarpmenu.state.ModernWarpMenuState;
import com.google.common.collect.ImmutableMap;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import org.slf4j.Logger;

import java.io.Reader;
import java.util.Map;

public class LayoutManager extends SimplePreparableReloadListener<LayoutManager.LayoutList> implements PreparableReloadListener {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final Identifier LAYOUT = Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID, "layouts/layout.json");
    private static final Identifier LAYOUT_219 = Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID, "layouts/layout_219.json");
    private static final Identifier LAYOUT_329 = Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID, "layouts/layout_329.json");

    private static boolean isWideLayout(Identifier location) {
        return location.equals(LAYOUT_219) || location.equals(LAYOUT_329);
    }

    private static boolean isBuiltIn(Resource resource) {
        return resource.sourcePackId().equals(ModernWarpMenu.MOD_ID);
    }

    private static void loadLayout(Resource resource, Identifier layoutId, ImmutableMap.Builder<Identifier, Layout> builder) {
        try (Reader reader = resource.openAsReader()) {
            JsonElement jsonElement = GSON.fromJson(reader, JsonElement.class);
            Layout layout = Layout.CODEC.codec().parse(JsonOps.INSTANCE, jsonElement).getOrThrow(JsonParseException::new);
            builder.put(layoutId, layout);
        } catch (Exception e) {
            handleLoadException(resource, layoutId, e);
        }
    }

    private static void handleLoadException(Resource resource, Identifier location, Exception e) {
        CrashReport crashReport = new CrashReport("Your Modern Warp Menu resource pack may be outdated", e);
        CrashReportCategory resourceCategory = crashReport.addCategory("Resource");
        CrashReportCategory resourcePackCategory = crashReport.addCategory("Resource Pack");
        resourceCategory.setDetail("Path", location.toString());
        resourcePackCategory.setDetail("Name", resource.source().location().title().getString());
        throw new ReportedException(crashReport);
    }

    @Override
    protected LayoutList prepare(ResourceManager resourceManager, ProfilerFiller profiler) {
        ImmutableMap.Builder<Identifier, Layout> layoutBuilder = ImmutableMap.builder();
        Map<Identifier, Resource> resources = resourceManager.listResources("layouts",
                Identifier ->
                        Identifier.getNamespace().equalsIgnoreCase(ModernWarpMenu.MOD_ID) &&
                                Identifier.getPath().endsWith(".json"));

        // A resource pack that only replaces layout.json is used on every screen, instead of the built-in wide layouts
        boolean customLayout = resources.containsKey(LAYOUT) && !isBuiltIn(resources.get(LAYOUT));
        for (var entry : resources.entrySet()) {
            Identifier location = entry.getKey();
            if (customLayout && isWideLayout(location) && isBuiltIn(entry.getValue())) continue;
            loadLayout(entry.getValue(), location, layoutBuilder);
        }
        return new LayoutList(layoutBuilder.build());
    }

    @Override
    protected void apply(LayoutList object, ResourceManager resourceManager, ProfilerFiller profiler) {
        ModernWarpMenuState.setWideOverworldLayouts(object.layouts.get(LAYOUT_219), object.layouts.get(LAYOUT_329));
        for (var layoutEntry : object.layouts.entrySet()) {
            if (isWideLayout(layoutEntry.getKey())) continue;
            WarpIcon icon = layoutEntry.getValue().warpIcon();
            Warp.setWarpIcon(icon);
            Layout layout = layoutEntry.getValue();
            switch (layout.layoutType()) {
                case OVERWORLD -> ModernWarpMenuState.setOverworldLayout(layout);
                case RIFT -> ModernWarpMenuState.setRiftLayout(layout);
            }
        }
        object.layouts.forEach((key, value) -> LOGGER.info("Layout loaded {}", key));
    }

    public record LayoutList(Map<Identifier, Layout> layouts) {
    }
}

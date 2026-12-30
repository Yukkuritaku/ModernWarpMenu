package com.github.yukkuritaku.modernwarpmenu.data.layout;

import com.github.yukkuritaku.modernwarpmenu.ModernWarpMenu;
import com.github.yukkuritaku.modernwarpmenu.data.layout.texture.LayoutTexture;
import com.mojang.serialization.JsonOps;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;

import java.nio.file.Path;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class LayoutProvider implements DataProvider {

    private final List<LayoutFile> layouts = Collections.synchronizedList(new LinkedList<>());

    private final PackOutput.PathProvider pathProvider;
    private final String modid;
    private final CompletableFuture<HolderLookup.Provider> lookupProvider;

    public LayoutProvider(FabricPackOutput output, String modid, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        this.pathProvider = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "layouts");
        this.modid = modid;
        this.lookupProvider = lookupProvider;
    }

    public record LayoutFile(Layout layout, String fileName) {
    }

    protected Path getPath(Identifier id) {
        return this.pathProvider.json(id);
    }

    private CompletableFuture<?> generateLayouts(CachedOutput cache) {
        CompletableFuture<?>[] completableFutures = new CompletableFuture<?>[this.layouts.size()];
        int size = 0;
        for (var layout : this.layouts) {
            var target = getPath(Identifier.fromNamespaceAndPath(this.modid, layout.fileName));
            completableFutures[size++] = DataProvider.saveStable(cache, Layout.CODEC.codec().encodeStart(JsonOps.INSTANCE, layout.layout).getOrThrow(), target);
        }
        return CompletableFuture.allOf(completableFutures);
    }

    private void addLayouts() {
        this.layouts.add(new LayoutFile(new Layout(Layout.LayoutType.OVERWORLD, Layout.EMPTY,
                List.of(
                        new Island("Crimson Isle",
                                new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                        "textures/gui/islands/crimson_isle.png"), 926, 656),
                                14.31f, 0.24f, 2, 0.255f,
                                List.of(
                                        new Warp(4, 30, "Spawn", "isle"),
                                        new Warp(22, 8, "Skull", "skull"),
                                        new Warp(27, 14, "Tomb", "smold"),
                                        new Warp(12, 12, "Wasteland", "wasteland", List.of("bingo")),
                                        new Warp(11, 2, "Dragontail", "dragontail", List.of("bingo")),
                                        new Warp(21, 24, "Scarleton", "scarleton", List.of("bingo"))
                                )),
                        new Island("Jerry's Workshop", new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                "textures/gui/islands/jerrys_workshop.png"), 890, 602),
                                2.35f, 26.5f, 2, 0.128f,
                                List.of(new Warp(22, 16, "Jerry", "jerry",
                                        List.of("jerry")))),
                        new Island("Galatea", new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                "textures/gui/islands/galatea.png"), 1129, 871),
                                7.71f, 18.67f, 0, 0.15f,
                                List.of(new Warp(8, 22, "Spawn", "galatea"),
                                        new Warp(20, 7.5f, "Murkwater", "murkwater"),
                                        new Warp(30, 22.5f, "Restless", "restless"))),
                        new Island("Spider's Den",
                                new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                        "textures/gui/islands/spiders_den.png"), 1502, 1068),
                                17.3f, 13.29f, 1, 0.145f,
                                List.of(
                                        new Warp(23, 23, "Spawn", "spider"),
                                        new Warp(31, 3.5f, "Top", "top"),
                                        new Warp(6, 16, "Arachne", "arachne")
                                )),
                        new Island("Torrhus Canyon", new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                "textures/gui/islands/canyon.png"), 756, 616),
                                1.15f, 11.66f, 0, 0.154f,
                                List.of(new Warp(13, 26.5f, "Spawn", "torrhus"),
                                        new Warp(25.5f, 6.5f, "Springs", "springs"),
                                        new Warp(12, 12.5f, "Critter Safari", "safari"))),
                        new Island("The End",
                                new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                        "textures/gui/islands/end.png"), 1400, 1320),
                                0.66f, 0, 2, 0.18f,
                                List.of(
                                        new Warp(27, 19, "Spawn", "end"),
                                        new Warp(13, 29, "Nest", "drag"),
                                        new Warp(23, 29, "Void", "void")
                                )
                        ),
                        new Island("Crystal Hollows", new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                "textures/gui/islands/crystal_hollows.png"), 1249, 1346),
                                41.16f, 0.98f, 1, 0.113f,
                                List.of(new Warp(17.4f, 24, "Entrance", "ch"),
                                        new Warp(16.82f, 9.24f, "Nucleus", "nucleus"))
                        ),
                        new Island("Golemforge",
                                new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                        "textures/gui/islands/golemforge.png"), 1559, 1109),
                                27.96f, 12.17f, 1, 0.144f,
                                List.of(new Warp(11, 25, "Spawn", "gold"))
                        ),
                        new Island("Deep Caverns",
                                new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                        "textures/gui/islands/deep_caverns.png"), 1217, 1531),
                                32.16f, 0.8f, 2, 0.119f,
                                List.of(
                                        new Warp(4, 16, "Spawn", "deep"),
                                        new Warp(30.5f, 11, "Dwarven\nMines", "dwarves"),
                                        new Warp(17, 2, "Forge", "forge"),
                                        new Warp(17, 26, "Base Camp", "basecamp")
                                )),
                        new Island("Hub",
                                new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                        "textures/gui/islands/hub.png"),
                                        1504, 961),
                                23.72f, 20.1f, 0, 0.268f,
                                List.of(
                                        new Warp(16.5f, 10.5f, "Spawn", "hub"),
                                        new Warp(18, 22, "Museum", "museum"),
                                        new Warp(3, 11, "Crypts", "crypts"),
                                        new Warp(27, 10.5f, "Wizard", "wizard"),
                                        new Warp(33.5f, 15.5f, "Sirius (DA)", "da"),
                                        new Warp(8, 24, "Ruins", "castle")
                                )
                        ),
                        new Island("Home", new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                "textures/gui/islands/private_island.png"), 414, 488),
                                42.79f, 25.42f, 1, 0.058f,
                                List.of(new Warp(3, 3, "Spawn", "home"))
                        ),
                        new Island("Garden", new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                "textures/gui/islands/garden.png"), 941, 569),
                                48.57f, 25.85f, 2, 0.103f,
                                List.of(new Warp(10, 8, "Spawn", "garden"))),
                        new Island("The Barn", new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                "textures/gui/islands/barn.png"), 1424, 1466),
                                41.2f, 12.4f, 1, 0.101f,
                                List.of(new Warp(1, 19, "Spawn", "barn"))
                        ),
                        new Island("Mushroom Desert", new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                "textures/gui/islands/mushroom_desert.png"), 1523, 1116),
                                50.6f, 12.6f, 2, 0.167f,
                                List.of(new Warp(14, 25, "Spawn", "desert"),
                                        new Warp(8, 4.5f, "Trapper", "trapper"),
                                        new Warp(25, 11, "Mushroom Cave", "glowing"))
                        ),
                        new Island("The Park", new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                "textures/gui/islands/park.png"), 1371, 1028),
                                14.03f, 25.97f, 0, 0.152f,
                                List.of(new Warp(34.5f, 27, "Spawn", "park"),
                                        new Warp(30, 13, "Howling", "howl"),
                                        new Warp(13.5f, 8, "Jungle", "jungle"),
                                        new Warp(2, 14.5f, "Soul", "soul"),
                                        new Warp(22, 0.5f, "Spirit", "spirit"))),
                        new Island("Lotus", new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                "textures/gui/islands/lotus.png"), 1000, 1000),
                                56.67f, 0.37f, 0, 0.121f,
                                List.of(new Warp(7, 33, "Spawn", "lotus"))),
                        new Island("Bayou", new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                "textures/gui/islands/bayou.png"), 951, 875),
                                49.67f, 2.3f, 0, 0.107f,
                                List.of(new Warp(5, 3, "Spawn", "bayou"))),
                        new Island("Dungeon Hub", new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                                "textures/gui/islands/dungeon_hub.png"), 256, 512),
                                57.59f, 24.92f, 2, 0.039f,
                                List.of(new Warp(6, 15, "Spawn", "dungeons"))
                        )

                ),
                new WarpIcon(new LayoutTexture(Identifier.fromNamespaceAndPath(
                        ModernWarpMenu.MOD_ID, "textures/gui/portal.png"), 207, 256),
                        0.02f),
                new Button(new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                        "icon.png"), 512, 512), 62, 34, 0.03f
                ),
                new Button(new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                        "textures/gui/regular_warp_menu.png"), 128, 64), 57, 34.5f, 0.03f
                ),
                new Button(new LayoutTexture(Identifier.fromNamespaceAndPath("minecraft", "textures/item/blaze_powder.png"), 16, 16), 59.5f, 34, 0.03f)
        ),
                "layout"));
        this.layouts.add(new LayoutFile(new Layout(
                Layout.LayoutType.RIFT,
                Layout.EMPTY,
                List.of(
                        new Island("Rift", new LayoutTexture(Identifier.fromNamespaceAndPath(
                                ModernWarpMenu.MOD_ID, "textures/gui/islands/rift.png"), 974, 1051),
                                21, 6, 0, 0.35f,
                                List.of(
                                        new Warp(18, 25, "Wizard Tower", 10),
                                        new Warp(8, 23, "Lagoon Hut", 11),
                                        new Warp(18, 11, "Dreadfarm", 12),
                                        new Warp(22, 19, "Plaza", 13),
                                        new Warp(11, 18, "Colosseum", 14),
                                        new Warp(31, 28, "Stillgore Château", 15),
                                        new Warp(24, 23, "Mountaintop", 16)
                                ))
                ),
                new WarpIcon(new LayoutTexture(Identifier.fromNamespaceAndPath(
                        ModernWarpMenu.MOD_ID, "textures/gui/portal.png"), 207, 256),
                        0.02f),
                new Button(new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                        "icon.png"), 512, 512), 60, 31, 0.05f
                ),
                new Button(new LayoutTexture(Identifier.fromNamespaceAndPath(ModernWarpMenu.MOD_ID,
                        "textures/gui/regular_warp_menu.png"), 128, 64), 60, 29, 0.05f
                ),
                new Button(new LayoutTexture(Identifier.fromNamespaceAndPath("minecraft", "textures/item/blaze_powder.png"), 16, 16), 60, 26, 0.03f)), "rift_layout"));
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        this.addLayouts();
        return CompletableFuture.allOf(generateLayouts(output));
    }

    @Override
    public String getName() {
        return "layouts";
    }
}

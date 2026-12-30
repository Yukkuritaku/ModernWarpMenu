# Resource pack guide

How to make a resource pack that changes the warp menu layout, the island images, or both.

Porting a pack from Fancy Warp Menu? Read the [migration guide](fwm_to_mwm_migration_guide.md) first.

- [Pack setup](#pack-setup)
- [Layout format](#layout-format)
- [Positions and sizes](#positions-and-sizes)
- [Draw order](#draw-order)
- [Warps](#warps)
- [Textures](#textures)

## Pack setup

```
my_pack/
├── pack.mcmeta
├── pack.png (optional)
└── assets/modernwarpmenu/
    ├── layouts/
    │   ├── layout.json       (overworld warp menu)
    │   ├── layout_219.json   (overworld on 21:9 screens)
    │   ├── layout_329.json   (overworld on 32:9 screens)
    │   └── rift_layout.json  (rift warp menu)
    └── textures/gui/islands/
        └── hub.png, ...
```

Only include the files you want to change. A layout file replaces the whole layout, so it must be complete.

`pack.mcmeta` for Minecraft 26.3:

```json
{
  "pack": {
    "description": "My warp menu layout",
    "min_format": 97,
    "max_format": 97
  }
}
```

The easiest way to start is to copy an existing layout and edit it:

- [Default layout](../src/main/generated/assets/modernwarpmenu/layouts/layout.json)
- [Default rift layout](../src/main/generated/assets/modernwarpmenu/layouts/rift_layout.json)
- [21:9 layout](../src/main/resources/assets/modernwarpmenu/layouts/layout_219.json)
- [32:9 layout](../src/main/resources/assets/modernwarpmenu/layouts/layout_329.json)

Press F3 + T in game to reload your changes. If a layout has a mistake or a missing required field, it fails to load and the error is written to the game log.

## Layout format

Every field is required unless it is marked optional.

```json5
{
  "type": "overworld", // "overworld" or "rift"
  "background": "modernwarpmenu:textures/gui/my_background.png", // optional. repeated as a 32x32 tile, not stretched. leave out to show the dimmed world
  "island_list": [ // at least one island
    {
      "name": "Dungeon Hub", // label under the island
      "texture": {
        "width": 256, // image width in pixels
        "height": 512, // image height in pixels
        "location": "modernwarpmenu:textures/gui/islands/dungeon_hub.png"
      },
      "hover_effect_texture": { // drawn on top while hovered. can be the same as texture
        "width": 256,
        "height": 512,
        "location": "modernwarpmenu:textures/gui/islands/dungeon_hub.png"
      },
      "grid_x": 57.59, // 0 to 64
      "grid_y": 24.92, // 0 to 36
      "z_level": 2, // 0 to 9. see "Draw order"
      "width_percentage": 0.039, // 0 to 1
      "warp_list": [ // at least one warp
        {
          "display_name": "Spawn",
          "command_name": "dungeons", // runs /warp dungeons
          "grid_x": 6, // 0 to 40
          "grid_y": 15 // 0 to 40
        }
      ]
    }
  ],
  "warp_icon": { // the icon used for every warp
    "texture": {
      "width": 207,
      "height": 256,
      "location": "modernwarpmenu:textures/gui/portal.png"
    },
    "hover_effect_texture": {
      "width": 207,
      "height": 256,
      "location": "modernwarpmenu:textures/gui/portal.png"
    },
    "width_percentage": 0.02
  },
  "config_button": { // opens the mod settings
    "grid_x": 62,
    "grid_y": 34,
    "texture": {
      "width": 512,
      "height": 512,
      "location": "modernwarpmenu:icon.png"
    },
    "width_percentage": 0.03
  },
  "regular_warp_menu_button": { // switches to the normal Hypixel menu
    "grid_x": 57,
    "grid_y": 34.5,
    "texture": {
      "width": 128,
      "height": 64,
      "location": "modernwarpmenu:textures/gui/regular_warp_menu.png"
    },
    "width_percentage": 0.03
  },
  "island_browser_button": { // opens the island browser. not shown in the rift, but still required there
    "grid_x": 59.5,
    "grid_y": 34,
    "texture": {
      "width": 16,
      "height": 16,
      "location": "minecraft:textures/item/blaze_powder.png"
    },
    "width_percentage": 0.03
  }
}
```

## Positions and sizes

- Islands and buttons are placed on a grid that covers the screen: `grid_x` goes from 0 to 64 and `grid_y` from 0 to 36.
- Warps are placed on a grid that covers their island: both go from 0 to 40.
- A position is the **top left corner** of the image, not its center.
- Decimals such as `14.31` are allowed.
- `width_percentage` is the width as a part of the screen width, so `0.25` is a quarter of the screen. The height is worked out from the texture's `width` and `height`.

Because sizes follow the screen width, a layout made for 16:9 will not fit a wider screen well. The mod picks `layout.json`, `layout_219.json` or `layout_329.json` from the shape of the game window. If your pack only has `layout.json`, it is used on every screen.

## Draw order

Islands are drawn in the order they are listed in `island_list`. Later islands are on top, and get the click where two overlap.

`z_level` is required, but it does not change which island is on top. Reorder the list instead.

## Warps

| Field | Used for |
|---|---|
| `display_name` | Required. Label under the icon. Use `\n` for a new line. |
| `grid_x`, `grid_y` | Required. Position on the island. |
| `command_name` | Overworld warps. `"dungeons"` runs `/warp dungeons`, so leave out `/warp`. |
| `slot_index` | Rift warps. The slot to click in the Hypixel menu, counted from 0. |
| `tags` | Optional. `["bingo"]` hides the warp while `Hide Unobtainable Warps` is on. `["jerry"]` shows it only in late winter or in December. |

Clicking an island, instead of one of its icons, uses the first warp in its `warp_list`.

`hide_button` on warps and `default_warp_index` on islands are accepted, but do nothing at the moment.

## Textures

To replace only an image, add a file with the same path as the original, for example `assets/modernwarpmenu/textures/gui/islands/hub.png`. Keep the same proportions as the original, or it will look stretched. If you want different proportions, include a layout with the new `width` and `height`.

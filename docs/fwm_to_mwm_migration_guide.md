# Resource pack migration from FWM

This only covers what changed from Fancy Warp Menu. For everything else, see the [resource pack guide](resource_pack_guide.md).

- [Added and changed fields](#added-and-changed-fields)
- [Json keys are now changed to lower cases (snake_cases)](#json-keys-are-now-changed-to-lower-cases-snake_cases)
- [Json format](#json-format)

## Added and changed fields

#### type

This field is required for specify the overworld warp or rift warp menu.
- `type` (string) -> `"overworld"` or `"rift"`.
```json5
{
  "type": "overworld",
  "island_list": [
    {
      // ...
    }
    ],
  // ...
}
```

#### texture

`texturePath` is changed to `texture`, now required to specify the image width, height and location.
- `texture`
  - `width` (int)
  - `height` (int)
  - `location` (string)

```json5
{
  "type": "overworld",
  "island_list": [
    {
      // ...
    }
  ],
  "warp_icon": {
    "texture": {
      "width": 207,
      "height": 256,
      "location": "modernwarpmenu:textures/gui/portal.png"
    },
    // ...
  }
}
```

#### hover_effect_texture
now requires to specify the texture when mouse is hovered, but can be specified the same as [texture](#texture).

```json5
{
  "type": "overworld",
  "island_list": [
    {
      // ...
    }
  ],
  "warp_icon": {
    // ...
    "hover_effect_texture": {
      "width": 207,
      "height": 256,
      "location": "modernwarpmenu:textures/gui/portal.png"
    },
  }
}
```

#### tags (optional)
`requiresSpecialGameMode` are now changed to `tags`, and required type is changed to array string from boolean.
this field is optional, and current available tags are `jerry` or `bingo` (requires disable the `Hide Unobtainable Warps` option).
```json5
{
  // ...
  "island_list": [
    {
      // ...
      "warp_list": [
        {
          // ...
          "tags": [
            "bingo"
          ]
        }
      ]
    }
  ],
  // ...
}
```

#### island changes
islands are now requires to specify [hover_effect_texture](#hover_effect_texture), can be specified the same as [texture](#texture).

```json5
{
  "type": "overworld",
  "island_list": [
    {
      // ...
      "texture": {
        "width": 256,
        "height": 512,
        "location": "modernwarpmenu:textures/gui/islands/dungeon_hub.png"
      },
      "hover_effect_texture": {
        "width": 256,
        "height": 512,
        "location": "modernwarpmenu:textures/gui/islands/dungeon_hub.png"
      },
      // ...
    }
  ],
  // ...
}
```

#### config_button and regular_warp_menu_button changes
config_button and regular_warp_menu_button are now requires [texture](#texture).

```json5
{
  "type": "overworld",
  "island_list": [
    {
      // ...
    }
  ],
  "config_button": {
    //...
    "texture": {
      "width": 512,
      "height": 512,
      "location": "modernwarpmenu:icon.png"
    },
    // ...
  },
  "regular_warp_menu_button": {
    // ...
    "texture": {
      "width": 128,
      "height": 64,
      "location": "modernwarpmenu:textures/gui/regular_warp_menu.png"
    },
    // ...
  },
}
```

#### island_browser_button

This button is new and required in every layout. It has the same fields as `config_button`.

```json5
{
  // ...
  "island_browser_button": {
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

#### warp_icon changes
warp_icon are now requires [texture](#texture) and [hover_effect_texture](#hover_effect_texture).

```json5
{
  "type": "overworld",
  "island_list": [
    {
      // ...
    }
  ],
  "warp_icon": {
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
  }
}
```

## Json keys are now changed to lower cases (snake_cases)

---

- `islandList` -> `island_list`
  - `name` -> `name` (nothing to change)
  - `texturePath` -> `texture` (requires to add some fields, changes are [here](#texture))
  - `gridX` -> `grid_x`
  - `gridY` -> `grid_y`
  - `zLevel` -> `z_level`
  - `widthPercentage` -> `width_percentage`
  - `warpList` -> `warp_list`
    - `displayName` -> `display_name`
    - `commandName` -> `command_name`
    - `gridX` -> `grid_x`
    - `gridY` -> `grid_y`
    - `requiresSpecialGameMode` -> `tags` (requires to change, changes are [here](#tags-optional))
- `warpIcon` -> `warp_icon`
    - `texturePath` -> `texture` (requires to add some fields, changes are [here](#texture))
    - `widthPercentage` -> `width_percentage`
    - `heightPercentage` -> unneeded, can be removed
- `configButton` -> `config_button` (requires to add some fields, changes are [here](#config_button-and-regular_warp_menu_button-changes))
    - `gridX` -> `grid_x`
    - `gridY` -> `grid_y`
    - `widthPercentage` -> `width_percentage`
- `regularWarpMenuButton` -> `regular_warp_menu_button` (requires to add some fields, changes are [here](#config_button-and-regular_warp_menu_button-changes))
    - `gridX` -> `grid_x`
    - `gridY` -> `grid_y`
    - `widthPercentage` -> `width_percentage`
- `island_browser_button` is new and has to be added (see [here](#island_browser_button))


## Json format

The full layout format is in the [resource pack guide](resource_pack_guide.md#layout-format).

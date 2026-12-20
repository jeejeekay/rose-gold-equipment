# Developing Rose Gold Equipment

(Everything the README used to say: layout, settings details, versions, testing and porting.)

## Layout

Each loader is its own separate Gradle project — open each folder on its own in IntelliJ.

| Folder      | Loader   |
|-------------|----------|
| `neoforge/` | NeoForge |
| `fabric/`   | Fabric   |

## Settings

In game: **Mods -> Rose Gold Equipment -> Config**. NeoForge has this screen built in; on Fabric it needs
[Mod Menu](https://modrinth.com/mod/modmenu) + [Cloth Config](https://modrinth.com/mod/cloth-config)
(optional - without them, edit the file). Files: NeoForge `config/rosegoldequipment-startup.toml`,
Fabric `config/rosegoldequipment.json`.

These are read when the game starts, before the items exist, so **restart Minecraft after changing them**,
and use the same values on a server and on every player's game.

| Setting | Default | |
|---|---|---|
| Bonus attack damage (`bonus_attack_damage`) | 0 | added to every rose golden tool (sword, spear jab, pickaxe, shovel, axe, hoe). 0 = sword 6 like iron; 1 = 7 (diamond); 2 = 8 (netherite) |
| Not hungry (`not_hungry`) | off | on = the rose gold foods are left out of the game entirely (no items, recipes or creative tab entries). Use the same value on a server and every player's game, or players can't join. Food items already in a world disappear |
| Rose diamonds (`rose_diamonds`) | off | on = diamond durability (tools 1561 uses instead of 466, armor x33 instead of x20) and diamond armor protection (3/8/6/3 armor + 2 toughness per piece instead of 3/7/5/2 + 0) |

## Rose gold spear

Sits between the iron and diamond spears. Crafted like any spear (ingot, stick, stick on the diagonal).

| | Iron | **Rose gold** | Diamond |
|---|---|---|---|
| Jab damage | 3 | **3** | 4 |
| Jab cooldown | 0.95 s | **1.0 s** | 1.05 s |
| Charge multiplier | 0.95 | **1.0** | 1.075 |
| Charge delay | 0.6 s | **0.55 s** | 0.5 s |
| Total hold time | 11.25 s | **11 s** | 10 s |

The numbers are one line in `item/ModItems.java` (`ROSE_GOLDEN_SPEAR`). Its texture is a placeholder
(vanilla golden spear recoloured): `textures/item/rose_golden_spear.png` (16x16, inventory) and
`rose_golden_spear_in_hand.png` (32x32, held).

## Wooden handles resource pack

The mod ships an optional resource pack, **Rose Gold: Wooden Handles**, that gives the rose gold tools and spear
normal brown wooden handles instead of the rose-tinted ones. It is off by default: Options -> Resource Packs,
move it to the right. Its pictures are in `src/main/resources/resourcepacks/wooden_handles/` (same file names as the
normal ones in `textures/item/`); they were made by copying the wood pixels from the vanilla tools.

## Branches = Minecraft versions

One jar per loader per branch. The jar name says the loader and the Minecraft versions it is for, e.g.
`rosegoldequipment-fabric-mc1.21.9-1.21.10-1.12.1.jar`.

| Branch | NeoForge / Forge jar | Fabric jar | Loader versions | Java |
|---|---|---|---|---|
| `mc/1.19.2`  | Forge 1.19-1.19.2    | 1.19-1.19.2    | Forge 43.5.2, Fabric API 0.77.0      | 17 |
| `mc/1.19.4`  | Forge 1.19.4         | 1.19.4         | Forge 45.4.5, Fabric API 0.87.2      | 17 |
| `mc/1.20.1`  | Forge 1.20-1.20.1    | 1.20-1.20.1    | Forge 47.4.29, Fabric API 0.92.12    | 17 |
| `mc/1.20.4`  | NeoForge 1.20.4      | 1.20.3-1.20.4  | NeoForge 20.4.253, Fabric API 0.97.3 | 17 |
| `mc/1.20.6`  | NeoForge 1.20.6      | 1.20.5-1.20.6  | NeoForge 20.6.144, Fabric API 0.100.8 | 21 |
| `mc/1.21.1`  | NeoForge 1.21.1      | 1.21-1.21.1    | NeoForge 21.1.268, Fabric API 0.116.18 | 21 |
| `mc/1.21.3`  | NeoForge 1.21.3      | 1.21.2-1.21.3  | NeoForge 21.3.100, Fabric API 0.114.1 | 21 |
| `mc/1.21.4`  | NeoForge 1.21.4      | 1.21.4         | NeoForge 21.4.161, Fabric API 0.119.4 | 21 |
| `mc/1.21.5`  | NeoForge 1.21.5      | 1.21.5         | NeoForge 21.5.101, Fabric API 0.128.2 | 21 |
| `mc/1.21.8`  | NeoForge 1.21.8      | 1.21.6-1.21.8  | NeoForge 21.8.57, Fabric API 0.136.1  | 21 |
| `mc/1.21.10` | NeoForge 1.21.10     | 1.21.9-1.21.10 | NeoForge 21.10.64, Fabric API 0.138.4 | 21 |
| `mc/1.21.11` | NeoForge 1.21.11     | 1.21.11        | NeoForge 21.11.48, Fabric API 0.141.6 | 21 |
| `mc/26.1`    | NeoForge 26.1        | 26.1           | NeoForge 26.1.2.125, Fabric API 0.155.3 | 25 |
| `mc/26.2`    | NeoForge 26.2        | 26.2           | NeoForge 26.2.0.66, Fabric API 0.161.0 | 25 |
| `mc/26.3`    | NeoForge 26.3        | 26.3           | NeoForge 26.3.0.100, Fabric API 0.165.2 | 25 |
| `mc/26.4`    | NeoForge 26.4-26.4.1 (beta) | 26.4-26.4.1    | built on 26.4.1: NeoForge 26.4.1.4-beta, Fabric API 0.170.0 | 25 |

All branches have the same items, blocks, foods and settings. Only some versions have:
the spear (1.21.11+, it's new in that Minecraft version), armor trims (1.20+), and the in-game
settings screen: built into NeoForge 21.0+; everywhere else it needs Cloth Config (and Mod Menu on Fabric).
Before 1.19.3 every rose gold item is in the mod's own creative tab only.
Every branch builds and passes its automated in-game tests on GitHub; the older ones still need a look in game.

`archive/1.20-fabric` is the original 2024 code, kept for history.

To work on a version: `git switch mc/<version>` (IntelliJ: bottom-right branch menu).

## Testing
Every push is built and tested automatically: GitHub → **Actions** tab. See `docs/TESTING.md`.

## Docs
- `docs/TESTING.md` — the in-game test script (trims, foods, tools, …)
- `docs/ports/` — one checklist per loader per version, with what changed
- `docs/port-checklist.md` — blank template for the next Minecraft version
- `docs/review-and-port-plan.md` — the original code review

## Porting to the next version
1. `git switch mc/<newest>` then `git switch -c mc/<next>`
2. Copy `docs/port-checklist.md` to `docs/ports/` for each loader and work through it.
3. Re-run the trim asset generator against the new Minecraft jar:
   `python tools/gen_trim_assets.py --vanilla <path to <version>.jar> --out <loader>/src/main/resources --palette <palette png>`
   (palette: `assets/rosegoldequipment/textures/palettes/trim/rose_gold.png`, or `textures/trims/color_palettes/` before 26.3)

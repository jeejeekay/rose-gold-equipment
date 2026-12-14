# Rose Gold Equipment: datapack (Minecraft 26.3)

The Rose Gold Equipment mod as a datapack + resource pack: no mod loader needed, works on vanilla servers.
Everything a datapack can do, nothing more: no blocks, no settings, no creative tab.

## Installing

Download the zips from GitHub -> Actions -> latest "datapack" run -> Artifacts.

| File | Where it goes |
|---|---|
| `rosegoldequipment-datapack-26.3-*.zip` | the world's `datapacks` folder |
| `rosegoldequipment-resourcepack-26.3-*.zip` | `resourcepacks`, then turn it on. **Needed**, or the items show as purple/black squares |
| `rosegoldequipment-wooden-handles-26.3-*.zip` | optional, `resourcepacks`, above the main one: brown wooden tool handles |

`/function rosegoldequipment:give_all` gives every item.

## Good to know

Rose gold tools and armor are iron underneath, so:
- Don't repair two of them together in the crafting grid (you get a plain iron tool). Use an anvil with rose gold ingots.
- Smelting them gives iron nuggets, and iron gear advancements count them.

Items from the mod and from the datapack are different items and don't convert into each other.
Working on the packs: [docs/DEVELOPING.md](docs/DEVELOPING.md).

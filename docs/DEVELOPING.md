# Developing the Rose Gold Equipment datapack

This branch only holds the packs. The mod itself is on the `mc/*` branches; the packs are made from
`mc/26.3` by `tools/gen_datapack.py`.

## How it works, and its quirks

A datapack can't add items, so every rose gold item is a vanilla item with its name, model and stats
changed. Things that look at the item's *type* still see the vanilla item:

- **Ingot, nugget, raw rose gold, gilded beetroot, gilded mushroom** are built on operator-only blocks
  (command block, chain command block, repeating command block, structure block, jigsaw) and the other
  foods on the test instance block. Survival players can never get those, so a normal vanilla item can
  never be used in place of a rose gold one in a recipe. In **creative**, an op holding a rose gold
  ingot can place it as a command block.
- **Tools and armor are iron tools and armor underneath.** So:
  - **Don't repair two rose gold tools by putting them together in the crafting grid**: the game makes
    a plain iron tool from them. Use an anvil with rose gold ingots (or Mending).
  - In an anvil, a real iron tool can be used to repair a rose gold one of the same kind (and the other way round).
  - Smelting rose gold tools/armor gives **iron** nuggets.
  - Advancements for iron gear ("Isn't It Iron Pick", "Suit Up") count rose gold gear.
- Other mods/datapacks that check for "iron pickaxe" etc. will see rose gold gear as iron.
- Existing worlds: items from the mod and from the datapack are different items and don't convert into each other.

## Updating the packs after changing the mod

```
python3 tools/gen_datapack.py <path to RGE folder on mc/26.3>
python3 tools/check_packs.py
```

then commit. The GitHub check fails if the packs are out of date with `mc/26.3`, if a model or texture
is missing, or if anything fails to load on a real vanilla 26.3 server.

New Minecraft version: change `MC`, `DATA_FORMAT`, `RESOURCE_FORMAT` at the top of `tools/gen_datapack.py`
and `MC`/`MOD_BRANCH` in `.github/workflows/datapack.yml`, on a new `datapack/<version>` branch.

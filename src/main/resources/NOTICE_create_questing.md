# Create Questing (Unofficial NeoForge 1.21.1 Port)

Original work: Create Questing by ElocinDev (nvb-uy)
Source of the original: https://modrinth.com/mod/create-questing
Original license as listed on Modrinth: Creative Commons Attribution-ShareAlike 4.0 International
License text: https://creativecommons.org/licenses/by-sa/4.0/

This port is licensed under CC-BY-SA-4.0. It is not made or endorsed by the original author.
The license includes a disclaimer of warranties (Section 5).

## Changes from the original

- Ported from Forge 1.20.1 to NeoForge 1.21.1.
- Packages renamed from `forge` to `neoforge`.
- The blueprint background is now drawn inside the current FTB Quests background instead of replacing the whole method.
- Chapter names are matched against the visible title text.
- The quest shape resource pack is registered through NeoForge, with texture blur metadata added.
- Colour, opacity and scale settings are limited to valid ranges.
- The unused widget textures of the original theme are now an optional setting, using 1.21.1 sprites.
- The Blueprint item appears in the Tools and Utilities creative tab.

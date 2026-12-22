# Brainless Spawners

An upgrade that makes mod spawners create mobs without AI (similar to Apotheosis in newer versions), for Minecraft 1.7.10. Mob farms keep working and the server
stops paying for mobs that think, hopefully achieving a better TPS performance.

## Features

- Right-click a supported spawner with an Eye of Ender (by default, can be changed on config), and the mobs it spawns from then on have no AI.
- Mobs without AI don't walk, pick targets or attack. Gravity, knockback, water and despawning still affect them, so
farm designs that push or drop mobs keep working.
- The upgrade drops when the spawner is broken.
- Endermen without AI don't teleport, and slimes without AI don't hurt on contact. Both are configurable.
- Everything is configurable, including the upgrade item and which mobs can lose their AI.
- An API for mods that want their own spawner, or their own mobs, to support it.

## Supported Spawners

- [Draconic Evolution](https://github.com/GTNewHorizons/Draconic-Evolution): Stabilized Mob Spawner

For now it is mainly focused on DE stabilized mob spawners, since they already have augmentation capabilities.

## Configuration

The config file is `config/brainlessspawners.cfg`.

- **general**: upgrade items, mob blacklist or whitelist, bosses, and whether breaking the spawner returns the upgrade.
- **behavior**: enderman teleporting, slime contact damage, and whether split slimes stay without AI.
- **integrations**: one toggle per supported mod.

## API

Everything is in `tiago.brainlessspawners.api`.

- Implement `IBrainlessSpawner` on a spawner's tile entity to make it accept the upgrade. Save the upgrade stack with the
tile, call `BrainlessAPI.onSpawnerSpawn` right before spawning a mob, and `BrainlessAPI.dropUpgrade` when the block
breaks.
- Use `BrainlessAPI.setBrainless` and `BrainlessAPI.isBrainless` to change or check any single mob.

## Hard Dependencies

- [GTNHLib](https://github.com/GTNewHorizons/GTNHLib)
- [UniMixins](https://github.com/LegacyModdingMC/UniMixins)

## Optional Dependencies

- [Draconic Evolution](https://github.com/GTNewHorizons/Draconic-Evolution) (Stabilized Mob Spawner support)


### AI Disclosure
The code is written with the help of Claude, an AI by Anthropic, and is reviewed and tested by a human. The mod
contains no AI-generated art.

# Immersive Worldborder

A better and lighter world border for Minecraft 1.20.1 (Forge). It works together with [Immersive Nature](https://github.com/LarnenN/Immersive-Nature) and on its own. The mod is in development.

## What it does
Beyond the world border nature stands still:
- Nothing grows there: grass, crops, leaves and everything else that needs random ticks. The server does not spend time on chunks that players can't reach.

With Immersive Nature 2.5.0 or newer also:
- No moss, cracks, rust, leaf piles, soot, puddles, erosion, snow or melting beyond the border.
- Water and lava stand still there, and the border is a wall for them: a lake at the border does not run out through it.
- Fire there leaves no charred wood or ash, lightning leaves no fulgurite, mobs wear down no paths.
- When the border moves out, everything goes on in the new land: water flows, snow and leaf piles fall, plants grow.

World generation is not changed. Mobs, redstone and commands work beyond the border as in the game.

## Authors
- [LarnenN](https://github.com/LarnenN) (Immersive Studio Team), main author

## Build
Put the jar of Immersive Nature (see `immersive_nature_version` in `gradle.properties`) into `compile_libs`, then run `./gradlew build` with Java 17 or 21. The jar is in `build/libs`.

## License
GPL-3.0-or-later, see [LICENSE](LICENSE).

# Infinite Mirror Room (Fabric 1.21.1)

- **Mirror Block**: glowing reflective-looking block (craft: 8 glass around 1 iron ingot -> 8 blocks).
- **Mirror Room Wand**: right-click builds a 13x13x13 hollow mirror cube around you with scattered glow lights and a doorway (craft: 4 mirror blocks + ender pearl + stick). 32 uses.

## Build
Requirements: JDK 21.
    gradle wrapper --gradle-version 8.8   # once, if there is no ./gradlew
    ./gradlew build
The jar is in build/libs/infinite-mirror-1.0.0.jar -> put it in .minecraft/mods with Fabric Loader + Fabric API 0.105.0+1.21.1.

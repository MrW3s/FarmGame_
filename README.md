# Farm Game

A simple farming game built with Java and libGDX where you can grow flowers and earn points!

## Features

- **Three Crop Types:**
  - Tulips (10 points, 3 seconds growth)
  - Roses (15 points, 4.5 seconds growth)
  - Sunflowers (20 points, 6 seconds growth)

- **Farm Management:**
  - Till land to prepare for planting
  - Plant different types of flowers
  - Harvest crops when fully grown
  - Earn points from harvested crops

- **Shop System:**
  - Buy house items with your earned points
  - Various items from chairs to grand pianos

## How to Play

### Controls
- **Right-click:** Till a plot of land
- **Left-click:** Plant seeds (on tilled land) or harvest crops (when fully grown)
- **1, 2, 3 keys:** Select crop type (Tulip, Rose, Sunflower)

### Gameplay Loop
1. Right-click an empty plot to till the land (turns brown)
2. Select a crop type using number keys 1, 2, or 3
3. Left-click the tilled plot to plant seeds
4. Wait for the crop to grow (watch the circle expand)
5. When fully grown, left-click to harvest and earn points
6. Use points to buy house items from the shop

## Building and Running

### Prerequisites
- Java 11 or higher
- Gradle (or use the included wrapper)

### Run the game
```bash
./gradlew desktop:run
```

### Build a JAR
```bash
./gradlew desktop:dist
```

The JAR will be in `desktop/build/libs/`

## Project Structure

```
FarmGame_/
├── core/
│   └── src/com/farmgame/
│       ├── FarmGame.java          # Main game class
│       ├── models/                # Game logic
│       │   ├── Crop.java
│       │   ├── CropType.java
│       │   ├── Farm.java
│       │   ├── FarmPlot.java
│       │   ├── Player.java
│       │   ├── HouseItem.java
│       │   └── Shop.java
│       └── screens/               # Game screens
│           └── GameScreen.java
└── desktop/
    └── src/com/farmgame/desktop/
        └── DesktopLauncher.java   # Desktop entry point
```

## Future Enhancements

Some ideas for extending the game:
- Shop UI for purchasing house items
- House view to see purchased items
- More crop varieties
- Seasons and weather effects
- Save/load functionality
- Animations and sound effects
- Tool upgrades (faster tilling, auto-harvest, etc.)

# Maze-Finder

A 2D top-down adventure and maze exploration game built with Java and Swing. In this game, your objective is to explore the world, collect keys, unlock doors, interact with objects, and find the hidden treasure!

## Features

- **2D Tile-based World**: Explore a retro-style top-down environment.
- **Player Movement & Collision**: Smooth directional movement with solid object and tile collision detection.
- **Items & Objects**: Collect keys to unlock doors and find the final treasure chest to win the game.
- **NPCs**: Encounter and interact with non-playable characters within the game world.
- **Sound Effects & Music**: Enjoy background music and sound effects for picking up items, unlocking doors, and winning the game.
- **Interactive UI**: Includes a start menu, in-game dialogues, and status messages.

## Controls

- **Up Arrow / W**: Move Up
- **Down Arrow / S**: Move Down
- **Left Arrow / A**: Move Left
- **Right Arrow / D**: Move Right

## Getting Started

### Prerequisites

- [Java Development Kit (JDK)](https://www.oracle.com/java/technologies/downloads/) 8 or higher.

### Running the Game

1. Clone the repository:
   ```bash
   git clone https://github.com/28paranoid/Maze-Finder.git
   ```
2. Open the project in your favorite IDE (like IntelliJ IDEA, Eclipse, or VS Code). Ensure `Main` is set as your source root if necessary.
3. Locate `Main.java` within the `Main` package.
4. Run the `Main` class. A window will pop up with the Game Menu; click **Start Game** to begin playing.

## Project Structure

- `src/Main/` : Contains the core game engine classes (`Main`, `Gamepanel`, `CollisionChecker`, `KeyHandler`, `Sound`, `UI`, `AssetSetter`).
- `src/Entity/` : Contains the logic for the `Player` and `NPC`s.
- `src/object/` : Contains classes for interactable entities like `Chest`, `Door`, `Key`, and `Superobject`.
- `src/tile/` : Contains the tile manager responsible for rendering the map backend.
- `res/` : Contains the game assets including images, tile sets, and audio resources.

## Author

- [28paranoid](https://github.com/28paranoid)

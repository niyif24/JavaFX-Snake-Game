# JavaFX Snake Game

**Author:** Oluniyi Fakoyede

This project is a classic Snake Game implemented in Java. The game provides a simple yet entertaining experience where players control a snake to eat food and grow longer while avoiding collisions with the walls and the snake's own tail.

## Getting Started

### Requirements

- JDK 20 or later, with the `JAVA_HOME` environment variable pointing to it

Maven and JavaFX don't need to be installed separately. The included Maven wrapper downloads them on the first run.

### Installation

```bash
git clone https://github.com/niyif24/JavaFX-Snake-Game
cd JavaFX-Snake-Game
```

### Running the Game

Run these commands from the project's root folder, as the game loads its sounds and high scores using paths relative to it.

On Windows:

```bash
.\mvnw.cmd javafx:run
```

On macOS or Linux:

```bash
sh mvnw javafx:run
```

You can also open the project in an IDE such as IntelliJ IDEA as a Maven project and run `SnakeMain`.

## How to Play

Enter a name on the main menu, or leave it blank to be given one, then press **Start**.

| Key | Action |
| --- | --- |
| Arrow keys | Change the snake's direction |
| P | Pause or resume the game |

- Each piece of fruit is worth one point and makes the snake longer.
- The snake speeds up every 10 points.
- The game ends if the snake hits a wall or its own tail.
- The top 10 scores are saved and shown on the main menu.

## Credits

- Sound effects from [Voicy](https://www.voicy.network/)

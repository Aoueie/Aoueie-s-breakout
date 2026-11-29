# Breakout Game — Phase 01 (Advanced Programming)

A Java implementation of the classic **Breakout** arcade game core, built around **MVC architecture**, **60 Hz game loop**, **AABB collision detection**, and clean object-oriented design.

---

## Tech Stack & How to Run

* **Language:** Java 11 (LTS)
* **Graphics Library:** Swing + ACM (`lib/acm.jar`)
* **Running in IntelliJ IDEA:**
  1. Ensure **Project SDK** and **Language Level** are set to `11`.
  2. Verify `lib/acm.jar` is added as a project library.
  3. Run `breakout.controller.BreakoutApp.main()`.

---

## Controls

| Key | Action |
| :---: | :--- |
| `←` / `→` | Move paddle horizontally |
| `Space` | Launch ball from `READY` state |
| `P` | Pause / Resume (`PAUSED` state) |
| `R` | Reset game in any state (preserves high score) |
| `S` | Dynamically switch high-score storage between `RAM` and `FILE` |

---

## Architecture (MVC)

The codebase separates game logic from rendering and input handling:

* **`breakout.util`**
  * `Constants`: Centralizes canvas dimensions (`800×600`), speeds, brick grid layout, and gameplay constants (no magic numbers).
* **`breakout.model`**
  * `Paddle`: Paddle position and movement clamped to `[0, 700]`.
  * `Ball`: Position, velocity vector, wall reflections, and angled paddle bounce (`±60°`) preserving total speed.
  * `Brick`: Bounding box, row index, and hit points with `hit()`.
  * `GameState`: Finite state machine enum (`READY`, `RUNNING`, `PAUSED`, `GAME_OVER`, `VICTORY`).
* **`breakout.model.storage`**
  * `HighScoreStorage`: Storage interface (`loadHighScore`, `saveHighScore`).
  * `InMemoryScoreStorage`: Volatile in-memory high-score storage.
  * `FileScoreStorage`: Persistent text-file high-score storage (`highscore.txt`).
* **`breakout.view`**
  * `BreakoutCanvas`: Renders the canvas, paddle, ball, bricks, top HUD bar, and state messages without any game logic.
* **`breakout.controller`**
  * `GameEngine`: 60 Hz update/render cycle, keyboard state handling, AABB collision resolution, and score/life management.
  * `BreakoutApp`: `GraphicsProgram` entry point, window setup, and frame-rate timing.

---

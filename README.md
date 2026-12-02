# Clash of Minds

A fullscreen terminal quiz-battler written in Java featuring 24-bit truecolor pixel-art CLI sprites. Four stages, four professors, one semester.

*OOP101 - Group 1*

Answer Java and OOP questions to damage your opponent. A wrong answer lets them hit back. Clear three students and a professor in each stage, then graduate.

## Requirements

- JDK 8 or newer
<<<<<<< HEAD
- Windows Terminal (recommended, auto-launched in fullscreen by `run.bat`) or any UTF-8 / 24-bit ANSI terminal with a monospace font supporting Unicode block and box-drawing characters (`Cascadia Mono`, `Consolas`, or `JetBrains Mono`).
- Optional (only for converting new PNG/JPG character art): Python 3 + Pillow (`pip install pillow`).
=======
- A UTF-8 terminal with a font that supports box-drawing characters. Consolas, Cascadia Mono and JetBrains Mono all cover them.
>>>>>>> 656b7e139e8886231d35475a63b7840c3c9c6bd2

## Run

Windows: run `run.bat` from the project root.

```bat
run.bat
```

<<<<<<< HEAD
The script launches Windows Terminal in fullscreen (`wt -F`, with a `cmd.exe` Alt+Enter fallback), switches the console to UTF-8 (`chcp 65001`), detects the live terminal dimensions to center the UI, compiles with `-encoding UTF-8`, and starts the game.
=======
The script switches the console to UTF-8, compiles with `-encoding UTF-8`, and starts the game.
>>>>>>> 656b7e139e8886231d35475a63b7840c3c9c6bd2

Manual run:

```bat
chcp 65001
javac -encoding UTF-8 *.java
<<<<<<< HEAD
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 Main
```

If the screen shows `?` instead of borders or blocks, the console is not in UTF-8. Run `chcp 65001` before `java Main`, or use `run.bat`.
=======
java -Dstdout.encoding=UTF-8 Main
```

If the screen shows `?` instead of borders, the console is not in UTF-8. Run `chcp 65001` in that window before `java Main`, or use `run.bat`.
>>>>>>> 656b7e139e8886231d35475a63b7840c3c9c6bd2

## Controls

| Input | Action |
|---|---|
| `1` - `4` | Pick a hero, answer a question, or choose a menu option |
| `1` / `2` | Accept or decline the Lucky Guess prompt |
| `ENTER` | Continue past a title, encounter, battle, or stage screen |

## How a run works

1. Choose one of four heroes on the `1x4` fullscreen hero select screen (auto-switches to `2x2` on narrow terminals).
2. Each stage contains three unique students (`BATTLE 1/4` – `BATTLE 3/4`) followed by the stage's professor boss (`★ BOSS (4/4)`).
3. Students ask easy questions; professors ask hard questions.
4. A correct answer deals your attack damage. A wrong answer costs you the enemy's attack power (reduced by `CodeKnight`'s perk).
5. Clearing a stage restores 30% of your max HP.
6. Defeat all four professors to graduate. Lose all HP and the run ends, with the option to retry.

## Heroes

| Hero | Sprite | HP | ATK | Perk |
|---|---|---:|---:|---|
| CodeKnight | `sprites/code_knight.txt` | 140 | 22 | Iron Focus - takes 30% less damage from every hit |
| QuickCoder | `sprites/quick_coder.txt` | 100 | 20 | Critical Mind - 25% chance to deal double damage |
| WiseScholar | `sprites/wise_scholar.txt` | 110 | 20 | Deep Focus - recovers 20% of max HP after every won battle |
| LuckyRookie | `sprites/lucky_rookie.txt` | 100 | 20 | Lucky Guess - 3 charges per run, each removes 2 wrong choices |

## Stages & Bosses

| Stage | Topic | Boss | Boss Sprite |
|---:|---|---|---|
| 1 | Java Basics | Professor Syntax | `sprites/professor.txt` |
| 2 | Control Flow | Professor Loopwell | `sprites/professor_loopwell.txt` |
| 3 | Methods and Arrays | Professor Stacksmann | `sprites/professor_stacksmann.txt` |
| 4 | Object-Oriented Programming | Dr. NullPointer | `sprites/professor_nullpointer.txt` |

<<<<<<< HEAD
## Visuals & CLI Sprite Pipeline

- **Truecolor Half-Block Pixel Art**: All 14 game assets render at `34x17` terminal cells (`34x34` effective pixels using `▀` / `▄` / `█` with 24-bit ANSI foreground/background RGB).
- **14 Total Assets (`sprites/`)**:
  - 4 playable heroes (`code_knight`, `quick_coder`, `wise_scholar`, `lucky_rookie`)
  - 4 distinct student enemies (`student`, `student_2`, `student_3`, `student_4`) rotated without repeats within each stage
  - 4 distinct stage professor bosses (`professor`, `professor_loopwell`, `professor_stacksmann`, `professor_nullpointer`)
  - 2 end-screen icons (`victory_icon` golden graduation trophy, `gameover_icon` cracked red `F` exam paper)
- **Centered Fullscreen UI**: Every panel, banner, encounter card, split-pane battle arena, and word-wrapped question card is centered to an `84`-column viewport using ANSI-aware width alignment, with dynamic green/yellow/red HP bars and automatic inline fallback if any sprite file is missing.
- **Adding or Replacing Sprites**: Convert any character image on a transparent or `#FF00FF` magenta background with:

```powershell
python tools\img2cli.py <input.png> --mode halfblock --cols 34 --rows 17 --tolerance 70 --crisp -o sprites\<sprite_id>.txt
=======
<<<<<<< HEAD
=======
## Roster

All sprites are 10 lines tall, at most 25 columns wide, with the eyes fixed on line 5. Hero selection shows them in a 2x2 grid; battles place them in split panes with a center divider. The battle HUD shows the stage, labels your hero as `YOU`, tags enemy difficulty, and puts compact HP bars under each fighter.

### CodeKnight

```text
          ^
         ╱ ╲
        ╱___╲     ╔═════╗
       │     │    ║█████║
       │ o o │    ║█████║
       │  -  │    ║█████║
      ╱│═════│╲   ║█████║
     ╱ │ ### │ ╲  ╚═════╝
    ╱  │_____│  ╲
         d   b
```

### QuickCoder

```text
         .-.
          │
        ╱^^^╲
       │     │    ╔════╗
       │ o o │    ║[##]║
       │  >  │══> ╚════╝
      ╱│═════│╲
     ╱ │ ### │ ╲
    ╱  │     │  ╲
       d     b
```

### WiseScholar

```text
          ^
         ╱ ╲
        ╱___╲       ╔═══╗
       │     │      ║ ▓ ║
       │ o o │      ║ ▓ ║
       │  _  │      ║ ▓ ║
      ╱│═════│╲     ║ ▓ ║
     ╱ │ ### │ ╲    ╚═══╝
    ╱  │_____│  ╲
         d   b
```

### LuckyRookie

```text
       * * *
        ╲│╱
         │
        ╱ ╲       ╔════╗
       │ o o │    ║ o  ║
       │  w  │    ║  o ║
      ╱│═════│╲   ╚════╝
     ╱ │ ### │ ╲
    ╱  │_____│  ╲
         d   b
```

### Student

```text
        ___
       ╱   ╲
      │     │
      │     │    ╔═════╗
      │ o o │    ║ []  ║
      │  .  │    ║     ║
     ╱│═════│╲   ╚═════╝
    ╱ │ ### │ ╲
   ╱  │     │  ╲
      d     b
```

### Professor

```text
        ___
       ╱   ╲      ╔═══╗
      ╱     ╲     ║ ▓ ║
     │       │    ║ ▓ ║
     │ o   o │    ║ ▓ ║
     │  ~~~  │    ║ ▓ ║
    ╱│═══════│╲   ╚═══╝
   ╱ │  │#│  │ ╲
  ╱  │       │  ╲
     ╚══╤═╤══╝
>>>>>>> 656b7e139e8886231d35475a63b7840c3c9c6bd2
```

>>>>>>> 35a25f8 (feat: upgrade battle arena HUD, 1x4 hero select, battle progress counter, and end-screen sprites)
## Question bank

<<<<<<< HEAD
- 55 easy questions covering OOP 101 Lessons 3–7 fundamentals (Functions & Arrays, Exception Handling, Encapsulation, Inheritance, Polymorphism & Abstraction).
- 40 hard questions covering deeper OOP 101 mechanics (pass-by-value, recursion tracing, `System.arraycopy`, catch ordering, custom exceptions, constructor chaining, `protected` / `inherited != directly accessible`, upcasting, runtime polymorphism, SOLID, abstract classes vs. interfaces).
=======
- 55 easy questions covering Java basics.
- 35 hard questions covering OOP and deeper Java.
>>>>>>> 656b7e139e8886231d35475a63b7840c3c9c6bd2
- Questions are drawn randomly without repeating until a pool is exhausted, then the pool refills.

## Project structure

| File / Folder | Responsibility |
|---|---|
| `Main.java` | Entry point; handles a closed input stream |
<<<<<<< HEAD
| `Game.java` | Run flow, `1x4`/`2x2` hero select, stages, student rotation, healing, end screens |
| `BattleManager.java` | One battle: encounter card, arena HUD, word-wrapped questions, Lucky Guess, damage |
=======
| `Game.java` | Run flow, hero grid, stages, healing, end screens |
| `BattleManager.java` | One battle: questions, turns, Lucky Guess, damage, arena HUD |
>>>>>>> 656b7e139e8886231d35475a63b7840c3c9c6bd2
| `Player.java` | Abstract hero: HP, attack, perk hooks, art contract |
| `Enemy.java` | Abstract enemy: HP, attack, difficulty, art contract |
| `Student.java` | Normal enemy: 30 HP, 12 ATK, easy questions, 4 rotating student sprites |
| `Professor.java` | Boss: 80 HP, 22 ATK, hard questions, subject line, 4 unique boss sprites |
| `CodeKnight.java` | Tank hero: 30% damage reduction |
| `QuickCoder.java` | Critical hero: 25% chance of double damage |
| `WiseScholar.java` | Sustain hero: heals after each win |
| `LuckyRookie.java` | Utility hero: three Lucky Guess charges |
| `Question.java` | One multiple-choice question and its difficulty |
| `QuestionBank.java` | Question pools and no-repeat random draw |
<<<<<<< HEAD
| `ConsoleUtil.java` | Fullscreen centering, ANSI-safe width/alignment, double-line frames, color HP bars, input |
| `SpriteLoader.java` | Loads UTF-8 ANSI pixel sprites from `sprites/` with inline fallback |
| `sprites/` | 14 truecolor half-block `.txt` sprites (heroes, students, bosses, end screens) |
| `tools/` | Python sprite conversion & sprite-sheet slicing utilities (`img2cli.py`, `slice_*.py`) |
| `run.bat` | Fullscreen Windows Terminal launcher, UTF-8 setup, compile and run |
=======
| `ConsoleUtil.java` | Shared input, Unicode boxes, HP bars, screen clearing |
>>>>>>> 656b7e139e8886231d35475a63b7840c3c9c6bd2

## OOP concepts in use

- **Abstraction** - `Player` and `Enemy` define the shared contracts.
- **Inheritance** - Four hero subclasses, two enemy subclasses.
- **Polymorphism** - `getArt()`, `getDamageRoll()`, `takeDamage()` and `onBattleWon()` change behavior per subclass.
- **Encapsulation** - HP is private; damage and healing go through methods.
- **Composition** - `Game` owns a `QuestionBank`; `BattleManager` receives the player, enemy and bank.
- **Enums** - `Question.Difficulty` separates easy and hard pools.
- **Collections** - `QuestionBank` uses `ArrayList` pools and used-question tracking; `Game` tracks per-stage student and sprite pools without repeats.

## Notes

<<<<<<< HEAD
- Zero external Java dependencies or build tools; `run.bat` compiles and launches directly.
- Hero names are fixed; student names and sprites are drawn without repeats per stage.
=======
- No build tool or external dependency. `run.bat` compiles and runs.
- The Unicode roster is the only UI asset; the terminal needs a font that covers box-drawing characters.
- Hero names are fixed; student names are drawn from a pool of eight.
>>>>>>> 656b7e139e8886231d35475a63b7840c3c9c6bd2

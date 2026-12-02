# Clash of Minds

> **Defeat the students. Survive the professors. Graduate.**

A fullscreen Java terminal RPG quiz-battler built for **IT OOP 101 — Object-Oriented Programming**, turning Java and OOP exam review into a four-stage turn-based battle with 24-bit truecolor pixel-art CLI sprites, unique hero classes, custom question authoring, and live accuracy tracking.

---

## Project Features

- **4 Playable Hero Classes with Distinct Perks**:
  - **CodeKnight** (`140 HP` / `22 ATK`) — *Iron Focus*: reduces incoming damage by `30%`.
  - **QuickCoder** (`100 HP` / `20 ATK`) — *Critical Mind*: `25%` chance to land a double-damage critical answer.
  - **WiseScholar** (`110 HP` / `20 ATK`) — *Deep Focus*: recovers `20%` of max HP after every battle won.
  - **LuckyRookie** (`100 HP` / `20 ATK`) — *Lucky Guess*: `3` charges per run to eliminate `2` wrong choices from a question.
- **4-Stage Semester Campaign (16 Total Battles)**:
  - Each stage features **3 unique Student battles** (`BATTLE 1/4` – `BATTLE 3/4`, rotated with distinct sprites, names, and taunts) followed by a **Stage Professor Boss** (`★ BOSS (4/4)`):
    - Stage 1 (*Java Basics*) — **Professor Syntax**
    - Stage 2 (*Control Flow*) — **Professor Loopwell**
    - Stage 3 (*Methods and Arrays*) — **Professor Stacksmann**
    - Stage 4 (*Object-Oriented Programming*) — **Dr. NullPointer**
  - Rest between stages restores `30%` of max HP.
- **95 Built-in OOP 101 Questions + Custom Question System**:
  - **55 Easy** and **40 Hard** questions aligned directly to OOP 101 Lessons 3–7 (*Functions & Arrays*, *Exception Handling*, *Encapsulation*, *Inheritance*, *Polymorphism & Abstraction*), drawn without repeats until the pool refills.
  - **Add & Manage Custom Questions** directly from the Main Menu, saved automatically to `custom_questions.txt` (UTF-8).
  - **Question Mode Toggle**: play with **Built-in + Custom** or **Custom Only** (with automatic cross-difficulty fallback if only Easy or only Hard custom questions exist).
- **24-Bit Truecolor Pixel-Art CLI & Fullscreen Centered UI**:
  - **14 custom `34×17` (`34×34 px`) half-block pixel-art CLI sprites** (4 heroes, 4 students, 4 stage bosses, Victory trophy, Game Over cracked `F` exam paper) loaded via `SpriteLoader` with inline fallback.
  - Auto-launches in fullscreen Windows Terminal (`wt -F`), detects live terminal dimensions, centers every screen to an `84`-column viewport, adapts Hero Select (`1×4` fullscreen / `2×2` narrow), and tracks run accuracy and battles cleared.

---

## OOP Principles Applied

| Principle | How It Is Applied in Clash of Minds |
|---|---|
| **Encapsulation** | Core state (`hp`, `maxHp`, `attackPower`, `luckCharges`, question pools, and `QuestionMode`) is declared `private` inside `Player`, `Enemy`, `LuckyRookie`, `Question`, and `QuestionBank`. External classes cannot mutate HP or pools directly; all updates go through validated methods (`takeDamage()`, `heal()`, `useLuckCharge()`, `addCustomQuestion()`, `removeCustomQuestion()`). |
| **Inheritance** | `CodeKnight`, `QuickCoder`, `WiseScholar`, and `LuckyRookie` extend `Player`; `Student` and `Professor` extend `Enemy`. Shared fields (`name`, `hp`, `maxHp`, `attackPower`) and behaviors (`isDefeated()`, `heal()`, `takeDamage()`) live once in the superclasses, while subclasses call `super(...)` and add specialized state (`luckCharges`, `spriteId`, `subject`). |
| **Polymorphism** | `Game` and `BattleManager` operate exclusively on `Player` and `Enemy` references (implicit upcasting). At runtime, Java dynamically dispatches overridden methods—`getArt()`, `getDamageRoll()`, `takeDamage()`, `onBattleWon()`, `canUseLuck()`, `getHudBadge()`, `getQuestionDifficulty()`, and `getIntroLine()`—so each hero and enemy behaves differently through the same battle loop. |
| **Abstraction** | `Player` and `Enemy` are `abstract` classes that cannot be instantiated directly and define abstract contracts (`getArt()`, `getQuestionDifficulty()`, `getIntroLine()`) that concrete subclasses must implement. Supporting modules (`ConsoleUtil`, `SpriteLoader`, `QuestionBank`) hide ANSI escape math, UTF-8 file I/O, and exception handling behind clean method interfaces. |

Additional OOP 101 concepts demonstrated: **Enums** (`Question.Difficulty`, `QuestionBank.QuestionMode`), **Composition** (`Game` owns `QuestionBank`; `BattleManager` composes `Player`, `Enemy`, and `QuestionBank`), **Collections** (`ArrayList`), and **Exception Handling & File I/O** (`try/catch` in `QuestionBank`, `SpriteLoader`, `ConsoleUtil`, and `Main`).

---

## Project Structure

### Folder Structure

```text
Clash_Of_Minds-OOP101-Group1/
├── Main.java                 # Entry point; launches Game and handles closed input stream
├── Game.java                 # Main menu, custom question manager, hero select, 4-stage loop, run summary
├── BattleManager.java        # Turn-based battle loop, arena HUD, Lucky Guess, accuracy tracking
├── Player.java               # Abstract hero base class (HP, ATK, perk hooks, art contract)
├── CodeKnight.java           # Tank hero: 30% damage reduction
├── QuickCoder.java           # Critical hero: 25% chance for 2x damage
├── WiseScholar.java          # Sustain hero: heals 20% max HP after each win
├── LuckyRookie.java          # Utility hero: 3 Lucky Guess charges per run
├── Enemy.java                # Abstract enemy base class (HP, ATK, difficulty, intro, art)
├── Student.java              # Normal enemy: 4 rotating student sprites & matching taunts
├── Professor.java            # Stage boss: 4 unique professor sprites & subject line
├── Question.java             # Immutable multiple-choice question model + Difficulty enum
├── QuestionBank.java         # 95 OOP 101 questions + custom_questions.txt persistence + QuestionMode
├── ConsoleUtil.java          # Fullscreen centering, ANSI-safe boxes, color HP bars, validated input
├── SpriteLoader.java         # Loads UTF-8 ANSI pixel sprites from sprites/ with inline fallback
├── run.bat                   # Fullscreen Windows Terminal launcher, UTF-8 setup, compile & run
├── sprites/                  # 14 truecolor half-block .txt CLI sprites
│   ├── code_knight.txt
│   ├── quick_coder.txt
│   ├── wise_scholar.txt
│   ├── lucky_rookie.txt
│   ├── student.txt / student_2.txt / student_3.txt / student_4.txt
│   ├── professor.txt / professor_loopwell.txt / professor_stacksmann.txt / professor_nullpointer.txt
│   └── victory_icon.txt / gameover_icon.txt
├── tools/                    # Python/Pillow sprite conversion & sheet-slicing utilities
│   ├── img2cli.py
│   ├── slice_and_convert.py
│   └── slice_expanded_sheet.py
└── README.md
```

### UML Class Diagram

```mermaid
classDiagram
    class Main {
        +main(String[] args) void
    }

    class Game {
        -QuestionBank questionBank
        -Random random
        -int runQuestionsAsked
        -int runCorrectAnswers
        -int runEnemiesDefeated
        +start() void
        -runGameLoop() void
        -chooseHero() Player
        -playAllStages(Player) void
        -playStage(Player, int) boolean
        -runBattle(Player, Enemy, int, String) boolean
        -addCustomQuestionMenu() void
        -manageCustomQuestionsMenu() void
    }

    class BattleManager {
        -Player player
        -Enemy enemy
        -QuestionBank questionBank
        -String stageLabel
        -int questionsAsked
        -int correctAnswers
        +run() boolean
        +getQuestionsAsked() int
        +getCorrectAnswers() int
    }

    class Player {
        <<abstract>>
        -String name
        -int maxHp
        -int attackPower
        -String perkDescription
        -int hp
        +isDefeated() boolean
        +heal(int) void
        +getDamageRoll() int
        +takeDamage(int) void
        +onBattleWon() void
        +canUseLuck() boolean
        +useLuckCharge() void
        +getHudBadge() String
        +getArt()* String
    }

    class CodeKnight {
        +takeDamage(int) void
        +getArt() String
    }

    class QuickCoder {
        +getDamageRoll() int
        +getArt() String
    }

    class WiseScholar {
        +onBattleWon() void
        +getArt() String
    }

    class LuckyRookie {
        -int luckCharges
        +canUseLuck() boolean
        +useLuckCharge() void
        +getHudBadge() String
        +getArt() String
    }

    class Enemy {
        <<abstract>>
        -String name
        -int maxHp
        -int attackPower
        -int hp
        +isDefeated() boolean
        +takeDamage(int) void
        +getQuestionDifficulty()* Difficulty
        +getIntroLine()* String
        +getArt()* String
    }

    class Student {
        -String spriteId
        +getQuestionDifficulty() Difficulty
        +getIntroLine() String
        +getArt() String
    }

    class Professor {
        -String subject
        +getSubject() String
        +getQuestionDifficulty() Difficulty
        +getIntroLine() String
        +getArt() String
    }

    class Question {
        -String text
        -String[] choices
        -int answerIndex
        -Difficulty difficulty
        +getText() String
        +getChoices() String[]
        +getAnswerIndex() int
        +getDifficulty() Difficulty
    }

    class Difficulty {
        <<enumeration>>
        EASY
        HARD
    }

    class QuestionBank {
        -List~Question~ easyPool
        -List~Question~ hardPool
        -List~Question~ customQuestions
        -QuestionMode mode
        +getRandomQuestion(Difficulty) Question
        +addCustomQuestion(Question) boolean
        +removeCustomQuestion(int) boolean
        +setMode(QuestionMode) void
    }

    class QuestionMode {
        <<enumeration>>
        BUILT_IN_AND_CUSTOM
        CUSTOM_ONLY
    }

    class ConsoleUtil {
        +printGameTitle() void
        +printBox(String, String[], String) void
        +printDoubleBox(String, String[], String) void
        +buildBar(int, int) String
        +readChoice(String, int, int) int
        +readNonEmptyLine(String) String
    }

    class SpriteLoader {
        +load(String, String) String
    }

    Main --> Game : launches
    Game *-- QuestionBank : owns
    Game ..> BattleManager : creates
    Game ..> Player : creates
    Game ..> Enemy : creates
    BattleManager --> Player : uses
    BattleManager --> Enemy : uses
    BattleManager --> QuestionBank : draws from
    Player <|-- CodeKnight : extends
    Player <|-- QuickCoder : extends
    Player <|-- WiseScholar : extends
    Player <|-- LuckyRookie : extends
    Enemy <|-- Student : extends
    Enemy <|-- Professor : extends
    QuestionBank o-- Question : manages
    QuestionBank --> QuestionMode : uses
    Question --> Difficulty : uses
    Player ..> SpriteLoader : loads sprites
    Enemy ..> SpriteLoader : loads sprites
    Game ..> ConsoleUtil : renders UI
    BattleManager ..> ConsoleUtil : renders HUD
```

---

## How to Run the Program

### Requirements
- **JDK 8 or newer** (`javac` and `java` available on `PATH`).
- **Windows Terminal** (recommended — auto-launched in fullscreen by `run.bat`) or any UTF-8 / 24-bit ANSI terminal with a box-drawing monospace font (`Cascadia Mono`, `Consolas`, or `JetBrains Mono`).

### Quick Launch (Recommended — Fullscreen)
Open Command Prompt or PowerShell in the project folder and run:

```bat
run.bat
```

`run.bat` launches Windows Terminal in fullscreen (`wt -F`, with a `cmd.exe` Alt+Enter fallback), switches the console to UTF-8 (`chcp 65001`), measures the live console size to center the game, compiles all `.java` files, and starts `Main`.

### Manual Compile & Run

```bat
chcp 65001
javac -encoding UTF-8 *.java
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 Main
```

---

## Sample Screenshots / Output / Highlights

### Title Splash & Main Menu

```text
╔════════════════════════════════ OOP101 • GROUP 1 ════════════════════════════════╗
║                                                                                  ║
║                     ██████╗██╗      █████╗ ███████╗██╗  ██╗                      ║
║                     ██╔════╝██║     ██╔══██╗██╔════╝██║  ██║                     ║
║                     ██║     ██║     ███████║███████╗███████║                     ║
║                     ██║     ██║     ██╔══██║╚════██║██╔══██║                     ║
║                     ╚██████╗███████╗██║  ██║███████║██║  ██║                     ║
║                      ╚═════╝╚══════╝╚═╝  ╚═╝╚══════╝╚═╝  ╚═╝                     ║
║                     ═══════════════   O F   ═══════════════                      ║
║                     ███╗   ███╗██╗███╗   ██╗██████╗ ███████╗                     ║
║                     ████╗ ████║██║████╗  ██║██╔══██╗██╔════╝                     ║
║                     ██╔████╔██║██║██╔██╗ ██║██║  ██║███████╗                     ║
║                     ██║╚██╔╝██║██║██║╚██╗██║██║  ██║╚════██║                     ║
║                     ██║ ╚═╝ ██║██║██║ ╚████║██████╔╝███████║                     ║
║                     ╚═╝     ╚═╝╚═╝╚═╝  ╚═══╝╚═════╝ ╚══════╝                     ║
║                                                                                  ║
║                         J A V A   Q U I Z   B A T T L E                          ║
║           ────────────────────────────────────────────────────────────           ║
║             Defeat the students.  Survive the professors.  Graduate.             ║
║                                                                                  ║
╚══════════════════════════════════════════════════════════════════════════════════╝

┌─────────────────────────────────── MAIN MENU ────────────────────────────────────┐
│     Question Mode: BUILT-IN + CUSTOM   |   Custom saved: 0 (0 Easy, 0 Hard)      │
│  ──────────────────────────────────────────────────────────────────────────────  │
│    [1] Play Game                                                                 │
│    [2] Add Custom Question                                                       │
│    [3] Manage Custom Questions                                                   │
│    [4] Switch Mode  (Built-in + Custom  <->  Custom Only)                        │
│    [5] Quit                                                                      │
└──────────────────────────────────────────────────────────────────────────────────┘
```

### Key Highlights
- **`1×4` Fullscreen Hero Select**: All 4 heroes render side-by-side in color-accented cards with 24-bit pixel-art sprites, HP/ATK stats, and perks on a single screen without scrolling.
- **Split-Pane Battle Arena HUD**: Displays `STAGE X/4 • TOPIC • BATTLE Y/4`, side-by-side centered pixel-art combatants, dynamic green/yellow/red HP bars, live perk/charge badges, and word-wrapped question cards.
- **Custom Question Persistence**: Questions added in-game save to `custom_questions.txt` (`DIFFICULTY|question|a|b|c|d|answerIndex`) and work in both `Built-in + Custom` and `Custom Only` modes.
- **Run Summary**: Victory and Game Over screens display custom pixel-art icons (`victory_icon.txt` / `gameover_icon.txt`) alongside final quiz accuracy and battles cleared.

---

## Thank You Message

Thank you for playing **Clash of Minds**! We built this project to make reviewing Java and Object-Oriented Programming genuinely fun, visual, and interactive—right inside the terminal. May your code compile cleanly and your semester end with honors!

---

## Team Members

**BSIT — OOP 101 (Group 1)**

| Member | Role / Contributions |
|---|---|
| **Acebron** | Core CLI engine, fullscreen launcher (`run.bat`), ANSI-safe centered UI, sprite loader & pixel-art pipeline, custom question system |
| **Casilag** | Playable hero classes (`Player`, `CodeKnight`, `QuickCoder`, `WiseScholar`, `LuckyRookie`) & hero perks/sprites |
| **De Guzman** | Enemy & boss hierarchy (`Enemy`, `Student`, `Professor`), question bank curation & gameplay balance |
| **Maligaya** | Battle manager, stage progression, game flow, testing, and documentation |

---

## Acknowledgment

We sincerely thank **Ms. Fatima Marie P. Agdon, MSCS**, our OOP 101 Course Facilitator at **Batangas State University — College of Informatics and Computing Sciences (CICS)**, for her engaging lectures, clear lesson materials (*Lessons 1–7*), and guidance throughout the semester. Every core mechanic and built-in quiz question in **Clash of Minds** was directly inspired by her lessons.

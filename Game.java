import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Controls the whole game aka. the actual main code. It has hero select, the 4 stages which is 3 students + 1
 * professor each stage, healing between stages and the win/lose screens.
 */
public class Game {

    private static final int TOTAL_STAGES = 4;
    private static final int STUDENTS_PER_STAGE = 3;
    private static final int HEAL_PERCENT_BETWEEN_STAGES = 30;

    // Bosses, in stage order.
    private static final String[] PROFESSOR_NAMES = {
            "Professor Syntax", "Professor Loopwell", "Professor Stacksmann", "Dr. NullPointer"
    };
    private static final String[] STAGE_TOPICS = {
            "Java Basics", "Control Flow", "Methods and Arrays", "Object-Oriented Programming"
    };
    private static final String[] STUDENT_NAMES = {
            "Chad the Crammer", "Mika the Auditory Learner", "Ravi the Rote-Learner",
            "Tessa the Terminologist", "Ben the Blueprint Maker", "Nina the Notetaker",
            "Omar the Overconfident", "Lia the Last-Minute"
    };

    private final QuestionBank questionBank = new QuestionBank();
    private final Random random = new Random();

    private int runQuestionsAsked = 0;
    private int runCorrectAnswers = 0;
    private int runEnemiesDefeated = 0;

    /** Starts the game via the main menu, offering retries and custom question management. */
    public void start() {
        while (true) {
            ConsoleUtil.printGameTitle();
            printMainMenu();

            int menuChoice = ConsoleUtil.readChoice("  ▸ Select an option (1-5) > ", 1, 5);
            if (menuChoice == 1) {
                if (questionBank.getMode() == QuestionBank.QuestionMode.CUSTOM_ONLY
                        && questionBank.getCustomCount() == 0) {
                    ConsoleUtil.println();
                    ConsoleUtil.printBox(null, new String[]{
                        ConsoleUtil.FG_RED + ConsoleUtil.ANSI_BOLD
                            + ConsoleUtil.centerLine("✖ No custom questions yet! Add at least 1 before playing Custom Only mode.")
                    }, ConsoleUtil.FG_RED);
                    ConsoleUtil.println();
                    ConsoleUtil.pressEnter("  Press ENTER to return to menu... ");
                    continue;
                }
                runGameLoop();
            } else if (menuChoice == 2) {
                addCustomQuestionMenu();
            } else if (menuChoice == 3) {
                manageCustomQuestionsMenu();
            } else if (menuChoice == 4) {
                toggleQuestionMode();
            } else {
                ConsoleUtil.println(ConsoleUtil.FG_CYAN + "  Thanks for playing Clash of Minds!");
                return;
            }
        }
    }

    private void runGameLoop() {
        while (true) {
            questionBank.resetUsedPools();
            runQuestionsAsked = 0;
            runCorrectAnswers = 0;
            runEnemiesDefeated = 0;
            Player player = chooseHero();

            playAllStages(player);

            if (!player.isDefeated()) {
                printVictoryScreen(player);
                ConsoleUtil.pressEnter("  Press ENTER to return to main menu... ");
                return;
            }

            printDefeatScreen(player);
            int choice = ConsoleUtil.readChoice("  [1] Try again   [2] Main Menu  > ", 1, 2);
            if (choice == 2) {
                return;
            }
        }
    }

    private void printMainMenu() {
        boolean customOnly = questionBank.getMode() == QuestionBank.QuestionMode.CUSTOM_ONLY;
        String modeLabel = customOnly
                ? ConsoleUtil.FG_GOLD + ConsoleUtil.ANSI_BOLD + "CUSTOM ONLY"
                : ConsoleUtil.FG_GREEN + ConsoleUtil.ANSI_BOLD + "BUILT-IN + CUSTOM";
        String customStats = ConsoleUtil.FG_MUTED + "Custom saved: "
                + ConsoleUtil.FG_WHITE + ConsoleUtil.ANSI_BOLD + questionBank.getCustomCount()
                + ConsoleUtil.FG_MUTED + " (" + questionBank.getCustomEasyCount() + " Easy, "
                + questionBank.getCustomHardCount() + " Hard)";

        String[] lines = {
            ConsoleUtil.centerLine(ConsoleUtil.FG_MUTED + "Question Mode: " + modeLabel
                    + ConsoleUtil.FG_MUTED + "   |   " + customStats),
            ConsoleUtil.FG_MUTED + "  " + ConsoleUtil.repeat('─', ConsoleUtil.BOX_WIDTH - 4),
            "    " + ConsoleUtil.FG_CYAN + ConsoleUtil.ANSI_BOLD + "[1]" + ConsoleUtil.FG_WHITE + " Play Game",
            "    " + ConsoleUtil.FG_CYAN + ConsoleUtil.ANSI_BOLD + "[2]" + ConsoleUtil.FG_WHITE + " Add Custom Question",
            "    " + ConsoleUtil.FG_CYAN + ConsoleUtil.ANSI_BOLD + "[3]" + ConsoleUtil.FG_WHITE + " Manage Custom Questions",
            "    " + ConsoleUtil.FG_CYAN + ConsoleUtil.ANSI_BOLD + "[4]" + ConsoleUtil.FG_WHITE
                    + " Switch Mode  " + ConsoleUtil.FG_MUTED + "(Built-in + Custom  <->  Custom Only)",
            "    " + ConsoleUtil.FG_CYAN + ConsoleUtil.ANSI_BOLD + "[5]" + ConsoleUtil.FG_WHITE + " Quit"
        };
        ConsoleUtil.printBox(ConsoleUtil.FG_GOLD + ConsoleUtil.ANSI_BOLD + "MAIN MENU" + ConsoleUtil.ANSI_RESET,
                lines, ConsoleUtil.FG_BLUE);
        ConsoleUtil.println();
    }

    private void toggleQuestionMode() {
        if (questionBank.getMode() == QuestionBank.QuestionMode.BUILT_IN_AND_CUSTOM) {
            questionBank.setMode(QuestionBank.QuestionMode.CUSTOM_ONLY);
        } else {
            questionBank.setMode(QuestionBank.QuestionMode.BUILT_IN_AND_CUSTOM);
        }
    }

    private void addCustomQuestionMenu() {
        ConsoleUtil.clearConsole();
        ConsoleUtil.printBanner("ADD CUSTOM QUESTION", ConsoleUtil.FG_GOLD);
        ConsoleUtil.println();

        int diffChoice = ConsoleUtil.readChoice("  ▸ Difficulty [1=EASY (Students) / 2=HARD (Professors)] > ", 1, 2);
        Question.Difficulty difficulty = (diffChoice == 2) ? Question.Difficulty.HARD : Question.Difficulty.EASY;

        String text = ConsoleUtil.readNonEmptyLine("  ▸ Question text > ");
        String[] choices = new String[4];
        for (int i = 0; i < 4; i++) {
            choices[i] = ConsoleUtil.readNonEmptyLine("  ▸ Choice " + (i + 1) + " > ");
        }
        int correct = ConsoleUtil.readChoice("  ▸ Correct choice (1-4) > ", 1, 4) - 1;

        Question created = new Question(text, choices, correct, difficulty);
        boolean saved = questionBank.addCustomQuestion(created);

        ConsoleUtil.println();
        if (saved) {
            ConsoleUtil.printBox(null, new String[]{
                ConsoleUtil.FG_GREEN + ConsoleUtil.ANSI_BOLD
                    + ConsoleUtil.centerLine("✓ Custom " + difficulty + " question saved to custom_questions.txt!")
            }, ConsoleUtil.FG_GREEN);
        } else {
            ConsoleUtil.printBox(null, new String[]{
                ConsoleUtil.FG_YELLOW + ConsoleUtil.ANSI_BOLD
                    + ConsoleUtil.centerLine("Added to session, but could not write custom_questions.txt.")
            }, ConsoleUtil.FG_YELLOW);
        }
        ConsoleUtil.println();
        ConsoleUtil.pressEnter("  Press ENTER to return to main menu... ");
    }

    private void manageCustomQuestionsMenu() {
        while (true) {
            ConsoleUtil.clearConsole();
            ConsoleUtil.printBanner("MANAGE CUSTOM QUESTIONS", ConsoleUtil.FG_CYAN);
            ConsoleUtil.println();

            List<Question> list = questionBank.getCustomQuestions();
            if (list.isEmpty()) {
                ConsoleUtil.printBox(null, new String[]{
                    ConsoleUtil.FG_MUTED + ConsoleUtil.centerLine("No custom questions saved yet. Use [2] Add Custom Question from Main Menu.")
                }, ConsoleUtil.FG_MUTED);
                ConsoleUtil.println();
                ConsoleUtil.pressEnter("  Press ENTER to return to main menu... ");
                return;
            }

            List<String> lines = new ArrayList<>();
            for (int i = 0; i < list.size(); i++) {
                Question q = list.get(i);
                String tag = (q.getDifficulty() == Question.Difficulty.HARD)
                        ? ConsoleUtil.FG_RED + "[HARD]" : ConsoleUtil.FG_GREEN + "[EASY]";
                String ans = q.getChoices()[q.getAnswerIndex()];
                String entry = "  " + ConsoleUtil.FG_CYAN + ConsoleUtil.ANSI_BOLD + (i + 1) + ") "
                        + tag + " " + ConsoleUtil.FG_WHITE + q.getText()
                        + ConsoleUtil.FG_MUTED + "  (Ans: " + ans + ")";
                lines.add(entry);
            }
            ConsoleUtil.printBox(ConsoleUtil.FG_GOLD + ConsoleUtil.ANSI_BOLD + "SAVED IN custom_questions.txt (" + list.size() + ")" + ConsoleUtil.ANSI_RESET,
                    lines.toArray(new String[0]), ConsoleUtil.FG_CYAN);

            ConsoleUtil.println();
            int del = ConsoleUtil.readChoice("  ▸ Enter question # to delete (or 0 to go back) > ", 0, list.size());
            if (del == 0) {
                return;
            }
            questionBank.removeCustomQuestion(del - 1);
            ConsoleUtil.println(ConsoleUtil.FG_YELLOW + "  ✓ Question #" + del + " deleted.");
            ConsoleUtil.pressEnter("  Press ENTER to continue... ");
        }
    }

    // ------------------------------------------------------------------
    // Hero selection
    // ------------------------------------------------------------------

    private Player chooseHero() {
        Player[] heroes = {
                new CodeKnight("Sir Compile-lot"),
                new QuickCoder("Zippy the Quick"),
                new WiseScholar("Sage Mindwell"),
                new LuckyRookie("Dice the Lucky")
        };

        ConsoleUtil.clearConsole();
        ConsoleUtil.printBanner("CHOOSE YOUR HERO", ConsoleUtil.FG_GOLD);
        printHeroGrid(heroes);

        ConsoleUtil.println();
        int choice = ConsoleUtil.readChoice("  ▸ Choose a hero (1-4) > ", 1, 4);
        Player hero = heroes[choice - 1];

        ConsoleUtil.println();
        ConsoleUtil.printBox(null, new String[]{
            ConsoleUtil.FG_GREEN + ConsoleUtil.ANSI_BOLD
                + ConsoleUtil.centerLine("Selected: " + hero.getClass().getSimpleName() + " — " + hero.getName())
        }, ConsoleUtil.FG_GREEN);
        ConsoleUtil.println();
        ConsoleUtil.pressEnter("  Press ENTER to begin your exams... ");
        return hero;
    }

    /** Prints heroes side-by-side (1x4) in fullscreen so everything fits without scrolling; falls back to 2x2 on narrow terminals. */
    private void printHeroGrid(Player[] heroes) {
        final String[] accents = {
            ConsoleUtil.FG_CYAN, ConsoleUtil.FG_GREEN, ConsoleUtil.FG_PURPLE, ConsoleUtil.FG_GOLD
        };

        int termCols = ConsoleUtil.getTermCols();
        boolean singleRow = termCols >= 151;
        int cardsPerRow = singleRow ? 4 : 2;
        int cardInner = singleRow ? (termCols >= 160 ? 36 : 35) : 38;
        String gutter = singleRow ? (termCols >= 160 ? "  " : " ") : "    ";
        int totalRowWidth = cardsPerRow * (cardInner + 2) + (cardsPerRow - 1) * gutter.length();
        String rowMargin = ConsoleUtil.repeat(' ', Math.max(0, (termCols - totalRowWidth) / 2));

        String[][] arts = new String[heroes.length][];
        int artHeight = 0;
        for (int i = 0; i < heroes.length; i++) {
            String[] raw = heroes[i].getArt().split("\n");
            arts[i] = new String[raw.length];
            for (int j = 0; j < raw.length; j++) {
                arts[i][j] = ConsoleUtil.centerInWidth(ConsoleUtil.trimTrailingVisible(raw[j]), cardInner)
                        + ConsoleUtil.ANSI_RESET;
            }
            artHeight = Math.max(artHeight, raw.length);
        }

        for (int start = 0; start < heroes.length; start += cardsPerRow) {
            int end = Math.min(start + cardsPerRow, heroes.length);

            if (singleRow) {
                ConsoleUtil.println();
            }

            // Card top borders
            StringBuilder topRow = new StringBuilder();
            for (int i = start; i < end; i++) {
                if (i > start) topRow.append(gutter);
                String title = " [" + (i + 1) + "] " + heroes[i].getClass().getSimpleName() + " ";
                topRow.append(cardTop(title, cardInner, accents[i]));
            }
            System.out.println(rowMargin + topRow + ConsoleUtil.ANSI_RESET);

            // Sprite rows
            for (int line = 0; line < artHeight; line++) {
                StringBuilder sb = new StringBuilder();
                for (int i = start; i < end; i++) {
                    if (i > start) sb.append(gutter);
                    String art = (line < arts[i].length) ? arts[i][line] : ConsoleUtil.repeat(' ', cardInner);
                    sb.append(accents[i]).append("│").append(ConsoleUtil.ANSI_RESET)
                            .append(art)
                            .append(accents[i]).append("│").append(ConsoleUtil.ANSI_RESET);
                }
                System.out.println(rowMargin + sb + ConsoleUtil.ANSI_RESET);
            }

            // Stats row
            StringBuilder statsRow = new StringBuilder();
            for (int i = start; i < end; i++) {
                if (i > start) statsRow.append(gutter);
                String stats = ConsoleUtil.FG_GREEN + ConsoleUtil.ANSI_BOLD + "HP " + heroes[i].getMaxHp()
                        + ConsoleUtil.FG_MUTED + "  •  "
                        + ConsoleUtil.FG_YELLOW + ConsoleUtil.ANSI_BOLD + "ATK " + heroes[i].getAttackPower();
                statsRow.append(accents[i]).append("│").append(ConsoleUtil.ANSI_RESET)
                        .append(ConsoleUtil.centerInWidth(stats, cardInner))
                        .append(accents[i]).append("│").append(ConsoleUtil.ANSI_RESET);
            }
            System.out.println(rowMargin + statsRow + ConsoleUtil.ANSI_RESET);

            // Wrapped perk rows
            List<List<String>> perks = new ArrayList<>();
            int maxPerkLines = 0;
            for (int i = start; i < end; i++) {
                List<String> wrapped = ConsoleUtil.wrapPlain(heroes[i].getPerkDescription(), cardInner - 2);
                perks.add(wrapped);
                maxPerkLines = Math.max(maxPerkLines, wrapped.size());
            }
            for (int line = 0; line < maxPerkLines; line++) {
                StringBuilder sb = new StringBuilder();
                for (int idx = 0; idx < perks.size(); idx++) {
                    int i = start + idx;
                    if (idx > 0) sb.append(gutter);
                    String text = (line < perks.get(idx).size()) ? ConsoleUtil.FG_MUTED + perks.get(idx).get(line) : "";
                    sb.append(accents[i]).append("│").append(ConsoleUtil.ANSI_RESET)
                            .append(ConsoleUtil.centerInWidth(text, cardInner))
                            .append(accents[i]).append("│").append(ConsoleUtil.ANSI_RESET);
                }
                System.out.println(rowMargin + sb + ConsoleUtil.ANSI_RESET);
            }

            // Card bottom borders
            StringBuilder botRow = new StringBuilder();
            for (int i = start; i < end; i++) {
                if (i > start) botRow.append(gutter);
                botRow.append(accents[i]).append("└").append(ConsoleUtil.repeat('─', cardInner))
                        .append("┘").append(ConsoleUtil.ANSI_RESET);
            }
            System.out.println(rowMargin + botRow + ConsoleUtil.ANSI_RESET);
        }
    }

    private String cardTop(String title, int innerWidth, String color) {
        int leftLen = Math.max(0, (innerWidth - title.length()) / 2);
        int rightLen = Math.max(0, innerWidth - title.length() - leftLen);
        return color + "┌" + ConsoleUtil.repeat('─', leftLen)
                + ConsoleUtil.ANSI_BOLD + ConsoleUtil.FG_WHITE + title + ConsoleUtil.ANSI_RESET
                + color + ConsoleUtil.repeat('─', rightLen) + "┐" + ConsoleUtil.ANSI_RESET;
    }

    // ------------------------------------------------------------------
    // Stage progression
    // ------------------------------------------------------------------

    private void playAllStages(Player player) {
        for (int stage = 1; stage <= TOTAL_STAGES; stage++) {
            boolean stageCleared = playStage(player, stage);
            if (!stageCleared) {
                return;
            }
            if (stage < TOTAL_STAGES) {
                restBetweenStages(player, stage);
            }
        }
    }

    /** Runs one stage: 3 normal students, then the professor boss. */
    private boolean playStage(Player player, int stage) {
        ConsoleUtil.clearConsole();
        ConsoleUtil.printBanner("STAGE " + stage + " OF " + TOTAL_STAGES
                + "  •  " + STAGE_TOPICS[stage - 1].toUpperCase(), ConsoleUtil.FG_CYAN);
        ConsoleUtil.println();
        ConsoleUtil.pressEnter("  Press ENTER to enter the exam hall... ");

        List<String> pool = new ArrayList<>();
        for (String s : STUDENT_NAMES) {
            pool.add(s);
        }
        List<String> spritePool = new ArrayList<>();
        spritePool.add("student");
        spritePool.add("student_2");
        spritePool.add("student_3");
        spritePool.add("student_4");
        for (int i = 1; i <= STUDENTS_PER_STAGE; i++) {
            String studentName = pool.remove(random.nextInt(pool.size()));
            String spriteId = spritePool.remove(random.nextInt(spritePool.size()));
            String battleTag = "BATTLE " + i + "/" + (STUDENTS_PER_STAGE + 1);
            if (!runBattle(player, new Student(studentName, spriteId), stage, battleTag)) {
                return false;
            }
        }

        Professor boss = new Professor(PROFESSOR_NAMES[stage - 1], STAGE_TOPICS[stage - 1]);
        ConsoleUtil.clearConsole();
        ConsoleUtil.printBanner("★ BOSS FIGHT: " + boss.getName().toUpperCase()
                + " (" + boss.getSubject() + ") ★", ConsoleUtil.FG_RED);
        ConsoleUtil.println();
        ConsoleUtil.pressEnter("  Press ENTER to face the professor... ");
        String bossTag = "★ BOSS (" + (STUDENTS_PER_STAGE + 1) + "/" + (STUDENTS_PER_STAGE + 1) + ")";
        return runBattle(player, boss, stage, bossTag);
    }

    private boolean runBattle(Player player, Enemy enemy, int stage, String battleTag) {
        String stageLabel = "STAGE " + stage + "/" + TOTAL_STAGES + "  •  "
                + STAGE_TOPICS[stage - 1].toUpperCase() + "  •  " + battleTag;
        BattleManager battle = new BattleManager(player, enemy, questionBank, stageLabel);
        boolean playerWon = battle.run();
        runQuestionsAsked += battle.getQuestionsAsked();
        runCorrectAnswers += battle.getCorrectAnswers();

        if (playerWon) {
            runEnemiesDefeated++;
            player.onBattleWon();
            ConsoleUtil.println();
            ConsoleUtil.pressEnter("  Press ENTER to continue... ");
        }
        return playerWon;
    }

    private void restBetweenStages(Player player, int stageCleared) {
        int healed = player.getMaxHp() * HEAL_PERCENT_BETWEEN_STAGES / 100;
        player.heal(healed);
        ConsoleUtil.clearConsole();
        ConsoleUtil.printDoubleBox(
                ConsoleUtil.FG_GREEN + ConsoleUtil.ANSI_BOLD + "STAGE " + stageCleared + " CLEARED" + ConsoleUtil.ANSI_RESET,
                new String[]{
                    "",
                    ConsoleUtil.FG_GREEN + ConsoleUtil.ANSI_BOLD
                        + ConsoleUtil.centerLine("★ You rest between exams and recover " + healed + " HP! ★"),
                    "",
                    ConsoleUtil.centerLine(ConsoleUtil.FG_MUTED + "Current HP: " + ConsoleUtil.buildBar(player.getHp(), player.getMaxHp())),
                    ""
                },
                ConsoleUtil.FG_GREEN);
        ConsoleUtil.println();
        ConsoleUtil.pressEnter("  Press ENTER for the next stage... ");
    }

    // ------------------------------------------------------------------
    // End screens
    // ------------------------------------------------------------------

    private void printVictoryScreen(Player player) {
        ConsoleUtil.clearConsole();
        String fallback = ""
                + "  ___________\n"
                + " '._==_==_=._'\n"
                + " .-\\:      /-.\n"
                + "| (|:.     |) |\n"
                + " '-|:.     |-'\n"
                + "   \\::.    /\n"
                + "    '::::.'\n"
                + "      )(\n"
                + "    _.'~~'._\n";
        String art = SpriteLoader.load("victory_icon", fallback);
        List<String> lines = new ArrayList<>();
        lines.add("");
        for (String row : art.split("\n")) {
            lines.add(ConsoleUtil.centerLine(row) + ConsoleUtil.ANSI_RESET);
        }
        lines.add("");
        lines.add(ConsoleUtil.FG_GREEN + ConsoleUtil.ANSI_BOLD
                + ConsoleUtil.centerLine(player.getName() + " defeated all four professors and graduates with honors!"));
        lines.add(ConsoleUtil.FG_CYAN + ConsoleUtil.centerLine(buildRunSummary()));
        lines.add("");
        ConsoleUtil.printDoubleBox(
                ConsoleUtil.FG_GOLD + ConsoleUtil.ANSI_BOLD + "★ VICTORY • GRADUATED ★" + ConsoleUtil.ANSI_RESET,
                lines.toArray(new String[0]), ConsoleUtil.FG_GOLD);
        ConsoleUtil.println();
    }

    private void printDefeatScreen(Player player) {
        ConsoleUtil.clearConsole();
        String fallback = ""
                + "  _______\n"
                + " /       \\\n"
                + "|  x   x  |\n"
                + "|    L    |\n"
                + " \\_______/\n";
        String art = SpriteLoader.load("gameover_icon", fallback);
        List<String> lines = new ArrayList<>();
        lines.add("");
        for (String row : art.split("\n")) {
            lines.add(ConsoleUtil.centerLine(row) + ConsoleUtil.ANSI_RESET);
        }
        lines.add("");
        lines.add(ConsoleUtil.FG_WHITE + ConsoleUtil.ANSI_BOLD
                + ConsoleUtil.centerLine(player.getName() + " failed the semester. The professors showed no mercy."));
        lines.add(ConsoleUtil.FG_MUTED + ConsoleUtil.centerLine(buildRunSummary()));
        lines.add("");
        ConsoleUtil.printDoubleBox(
                ConsoleUtil.FG_RED + ConsoleUtil.ANSI_BOLD + "✖ GAME OVER ✖" + ConsoleUtil.ANSI_RESET,
                lines.toArray(new String[0]), ConsoleUtil.FG_RED);
        ConsoleUtil.println();
    }

    private String buildRunSummary() {
        int accuracy = (runQuestionsAsked > 0) ? (runCorrectAnswers * 100 / runQuestionsAsked) : 0;
        int totalBattles = TOTAL_STAGES * (STUDENTS_PER_STAGE + 1);
        return "Accuracy: " + accuracy + "% (" + runCorrectAnswers + "/" + runQuestionsAsked
                + ")   •   Battles Cleared: " + runEnemiesDefeated + "/" + totalBattles;
    }
}

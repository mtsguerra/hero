import controller.ArenaController;
import gui.GUI;
import gui.LanternaGUI;
import model.Position;
import model.arena.Arena;
import viewer.ArenaViewer;

import java.io.IOException;
import java.util.List;

public class Game {
    private GUI gui;
    private final ArenaViewer arenaViewer = new ArenaViewer();
    private ArenaController arenaController;
    private Arena arena;
    private final List<String> levelFiles = List.of("levels/level1.txt", "levels/level2.txt");
    private int currentLevelIndex = 0;
    private boolean gameWon = false;
    private int heroHealth = 100;

    //scoring fields
    private int accumulatedScore = 0;
    private long levelStartTimeMs;
    private static final int INITIAL_TIME_BONUS = 1000;
    private static final int TIME_PENALTY_PER_SEC = 10;

    /**
     * Initializes the game.
     */
    public Game() throws IOException {
        loadCurrentLevel();
        this.gui = new LanternaGUI(arena.getWidth(), arena.getHeight());
    }
    private void loadCurrentLevel() {
        this.arena = new Arena(levelFiles.get(currentLevelIndex), this.heroHealth);
        this.arenaController = new ArenaController(arena);
        this.levelStartTimeMs = System.currentTimeMillis();
    }

    private void restartGame() {
        this.currentLevelIndex = 0;
        this.accumulatedScore = 0;
        this.heroHealth = 100;
        this.gameWon = false;
        loadCurrentLevel();
    }

    private int getCurrentTimeBonus() {
        if (gameWon || arena.verifyGameOver()) {
            return 0;
        }
        long elapsedSeconds = (System.currentTimeMillis() - levelStartTimeMs) / 1000;
        return (int) Math.max(0, INITIAL_TIME_BONUS - (elapsedSeconds * TIME_PENALTY_PER_SEC));
    }
    private int getTotalCurrentScore() {
        if (gameWon) {
            return accumulatedScore;
        }
        return accumulatedScore
                + (arena.getCoinsCollected() * 100)
                + (arena.getMonstersKilled() * 150)
                + getCurrentTimeBonus();
    }

    private void nextLevel() {
        // Bank the current level's score plus bonuses into the persistent bank
        accumulatedScore += (arena.getCoinsCollected() * 100)
                + (arena.getMonstersKilled() * 150)
                + getCurrentTimeBonus()
                + 500
                + (arena.getHero().getHealth() * 5);

        heroHealth = Math.min(arena.getHero().getHealth() + 10, 100);
        currentLevelIndex++;
        if (currentLevelIndex < levelFiles.size()) {
            loadCurrentLevel();
        } else {
            this.gameWon = true;
        }
    }

    /**
     * Draws the game state.
     * @throws IOException If an I/O error occurs.
     */
    private void draw() throws IOException {
        gui.clear();
        arenaViewer.draw(arena, gui, getTotalCurrentScore(), getCurrentTimeBonus());

        if (gameWon) {
            String winMsg = "VICTORY! Final Score: " + accumulatedScore + " (R: Restart | Q: Quit)";
            int startX = Math.max(1, (arena.getWidth() - winMsg.length()) / 2);
            gui.drawText(new Position(startX, arena.getHeight() / 2), winMsg, "#FFFFFF", "#008800");
        }

        gui.refresh();
    }
    /**
     * Runs the game.
     */
    public void run() {
        try {
            while (true) {
                draw();
                GUI.ACTION action = gui.getNextAction();
                if (action == GUI.ACTION.QUIT) {
                    gui.close();
                    break;
                }

                if (arena.verifyGameOver() || gameWon) {
                    if (action == GUI.ACTION.RESTART) {
                        restartGame();
                    }
                    continue;
                }

                arenaController.step(action);

                if (arena.isLevelCompleted()) {
                    nextLevel();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
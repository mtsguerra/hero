package game;

import controller.ArenaController;
import gui.GUI;
import gui.LanternaGUI;
import model.Position;
import model.arena.Arena;
import state.*;
import viewer.ArenaViewer;
import model.Hero;
import viewer.Palette;

import java.util.Random;
import java.io.IOException;
import java.util.List;

public class Game {
    private GUI gui;
    private static final int INITIAL_BONUS = 1000;
    private static final int PENALTY_PER_TURN = 5;
    private final ArenaViewer arenaViewer = new ArenaViewer();
    private ArenaController arenaController;
    private Arena arena;
    private final List<String> levelFiles = List.of(
            "levels/level1.txt",
            "levels/level2.txt",
            "levels/level3.txt",
            "levels/level4.txt",
            "levels/level5.txt");
    private List<Palette> palettes;
    private final Random random = new Random();
    private int currentLevelIndex = 0;
    private Hero carriedHero;
    private State state = new MenuState();
    private int accumulatedScore = 0;

    /**
     * Starts the game.
     */
    public Game() throws IOException {
        this.palettes = Palette.randomRun(random);
        loadCurrentLevel();
        this.gui = new LanternaGUI(arena.getWidth(), arena.getHeight() + ArenaViewer.HUD_ROWS);
    }

    private void loadCurrentLevel() {
        this.arena = new Arena(levelFiles.get(currentLevelIndex));
        if (carriedHero != null) {
            arena.getHero().copyStatsFrom(carriedHero);
        }
        this.arenaController = new ArenaController(arena);
        arena.addMessage("Level " + getCurrentLevel() + "/" + getLevelCount() + ": find the key");
    }

    public void restartGame() {
        this.currentLevelIndex = 0;
        this.accumulatedScore = 0;
        this.carriedHero = null;
        this.state = new PlayingState();
        this.palettes = Palette.randomRun(random);
        this.state = new PlayingState();
        loadCurrentLevel();
    }

    /**
     * Gets the bonus of the current level, which shrinks with every turn spent.
     * @return The current bonus, never below zero.
     */
    private int getCurrentTimeBonus() {
        if (state.isFinished()) {
            return 0;
        }
        return Math.max(0, INITIAL_BONUS - arena.getTurns() * PENALTY_PER_TURN);
    }

    public int getTotalCurrentScore() {
        if (state.isVictory()) {
            return accumulatedScore;
        }
        return accumulatedScore
                + (arena.getCoinsCollected() * 100)
                + (arena.getMonstersKilled() * 150)
                + getCurrentTimeBonus();
    }

    public int getCurrentLevel() {
        return currentLevelIndex + 1;
    }

    public int getLevelCount() {
        return levelFiles.size();
    }

    public void setState(State state) {
        this.state = state;
    }

    public ArenaController getArenaController() {
        return arenaController;
    }

    public Arena getArena() {
        return arena;
    }

    public int getAccumulatedScore() {
        return accumulatedScore;
    }

    public void nextLevel() {
        // Bank the current level's score plus bonuses into the persistent bank
        accumulatedScore += (arena.getCoinsCollected() * 100)
                + (arena.getMonstersKilled() * 150)
                + getCurrentTimeBonus()
                + 500
                + (arena.getHero().getHealth() * 5);

        carriedHero = arena.getHero();
        carriedHero.heal(10);
        currentLevelIndex++;
        if (currentLevelIndex < levelFiles.size()) {
            loadCurrentLevel();
        } else {
            setState(new VictoryState());
        }
    }

    /**
     * Draws the game state.
     * @throws IOException If an I/O error occurs.
     */
    private void draw() throws IOException {
        gui.clear();
        int last = palettes.size() - 1;
        arenaViewer.draw(arena, gui, getTotalCurrentScore(), getCurrentTimeBonus(),
                palettes.get(Math.min(currentLevelIndex, last)));
        state.drawOverlay(this);
        gui.refresh();
    }

    public void drawBanner(String message, String fg, String bg) {
        int startX = Math.max(1, (arena.getWidth() - message.length()) / 2);
        gui.drawText(new Position(startX, arena.getHeight() / 2), message, fg, bg);
    }

    public int getScreenWidth() {
        return arena.getWidth();
    }

    public int getScreenHeight() {
        return arena.getHeight() + ArenaViewer.HUD_ROWS;
    }

    /**
     * Fills the whole window with a background colour.
     * @param bg The colour of the background.
     */
    public void fillScreen(String bg) {
        gui.fillBackground(getScreenWidth(), getScreenHeight(), bg);
    }

    /**
     * Writes a text at a position of the window.
     * @param x The column where the text starts.
     * @param y The row of the text.
     * @param text The text to write.
     * @param fg The colour of the text.
     * @param bg The colour behind the text.
     */
    public void drawAt(int x, int y, String text, String fg, String bg) {
        gui.drawText(new Position(x, y), text, fg, bg);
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
                state.handle(this, action);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
package game;

import controller.ArenaController;
import gui.GUI;
import gui.LanternaGUI;
import model.Position;
import model.arena.Arena;
import state.*;
import viewer.ArenaViewer;
import model.Hero;

import java.io.IOException;
import java.util.List;

public class Game {
    private GUI gui;
    private final ArenaViewer arenaViewer = new ArenaViewer();
    private ArenaController arenaController;
    private Arena arena;
    private final List<String> levelFiles = List.of(
            "levels/level1.txt",
            "levels/level2.txt",
            "levels/level3.txt",
            "levels/level4.txt",
            "levels/level5.txt");    private int currentLevelIndex = 0;
    private State state = new PlayingState();
    private Hero carriedHero;
    //scoring fields
    private int accumulatedScore = 0;
    private long levelStartTimeMs;
    private static final int INITIAL_TIME_BONUS = 1000;
    private static final int TIME_PENALTY_PER_SEC = 10;

    /**
     * Starts the game.
     */
    public Game() throws IOException {
        loadCurrentLevel();
        this.gui = new LanternaGUI(arena.getWidth(), arena.getHeight() + ArenaViewer.HUD_ROWS);
    }

    private void loadCurrentLevel() {
        this.arena = new Arena(levelFiles.get(currentLevelIndex));
        if (carriedHero != null) {
            arena.getHero().copyStatsFrom(carriedHero);
        }
        this.arenaController = new ArenaController(arena);
        this.levelStartTimeMs = System.currentTimeMillis();
    }

    public void restartGame() {
        this.currentLevelIndex = 0;
        this.accumulatedScore = 0;
        this.carriedHero = null;
        this.state = new PlayingState();
        loadCurrentLevel();
    }

    private int getCurrentTimeBonus() {
        if (state.isFinished()) {
            return 0;
        }
        long elapsedSeconds = (System.currentTimeMillis() - levelStartTimeMs) / 1000;
        return (int) Math.max(0, INITIAL_TIME_BONUS - (elapsedSeconds * TIME_PENALTY_PER_SEC));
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

    public void setState(State state) { this.state = state; }
    public ArenaController getArenaController() { return arenaController; }
    public Arena getArena() { return arena; }
    public int getAccumulatedScore() { return accumulatedScore; }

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
        arenaViewer.draw(arena, gui, getTotalCurrentScore(), getCurrentTimeBonus());
        state.drawOverlay(this);
        gui.refresh();
    }

    public void drawBanner(String message, String fg, String bg) {
        int startX = Math.max(1, (arena.getWidth() - message.length()) / 2);
        gui.drawText(new Position(startX, arena.getHeight() / 2), message, fg, bg);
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
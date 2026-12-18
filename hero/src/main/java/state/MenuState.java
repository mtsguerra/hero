package state;

import game.Game;
import gui.GUI;
import model.Difficulty;

public class MenuState implements State {
    private static final String BG = "#0F3D1A";
    private static final String TREE = "#2E7D32";
    private static final String GOLD = "#FFD54F";
    private static final String TEXT = "#C5E1A5";
    private static final String WHITE = "#FFFFFF";

    @Override
    public void handle(Game game, GUI.ACTION action) {
        switch (action) {
            case SELECT -> game.restartGame();
            case LEFT -> game.previousDifficulty();
            case RIGHT -> game.nextDifficulty();
            default -> { }
        }    }

    @Override
    public void drawOverlay(Game game) {
        game.fillScreen(BG);

        String trees = "\u2663 ".repeat(game.getScreenWidth() / 2);
        game.drawAt(0, 0, trees, TREE, BG);
        game.drawAt(0, game.getScreenHeight() - 1, trees, TREE, BG);

        drawCentered(game, 2, "\u2554" + "\u2550".repeat(36) + "\u2557", TEXT, BG);
        drawCentered(game, 3, "\u2551" + " ".repeat(36) + "\u2551", TEXT, BG);
        drawCentered(game, 4, "\u255A" + "\u2550".repeat(36) + "\u255D", TEXT, BG);
        drawCentered(game, 3, "F O R E S T   H E R O", GOLD, BG);

        drawCentered(game, 6, "Find the key \u2666 of each level,", TEXT, BG);
        drawCentered(game, 7, "reach the stairs \u2261 and survive.", TEXT, BG);

        drawCentered(game, 9, "- CONTROLS -", GOLD, BG);
        drawControl(game, 10, "Arrows", "move / attack");
        drawControl(game, 11, "H", "drink potion");
        drawControl(game, 12, "R", "restart");
        drawControl(game, 13, "Q", "quit");

        drawCentered(game, 15, "- ITEMS -", GOLD, BG);
        drawLegend(game, 16, 6, "\u2665", "#FF5252", "potion");
        drawLegend(game, 16, 16, "\u2020", "#CFD8DC", "weapon");
        drawLegend(game, 16, 26, "\u03A6", "#4DD0E1", "armor");
        drawLegend(game, 17, 7, "\u2666", "#CE93D8", "key");
        drawLegend(game, 17, 15, "\u2261", "#F06292", "stairs");
        drawLegend(game, 17, 26, "O", "#FFEB3B", "coin");

        drawCentered(game, 19, "- MONSTERS -", GOLD, BG);
        drawLegend(game, 20, 5, "R", "#E040FB", "random");
        drawLegend(game, 20, 16, "P", "#64B5F6", "patrol");
        drawLegend(game, 20, 27, "T", "#FF9800", "hunter");
        drawCentered(game, 21, "Some P are not what they seem...", "#7FA073", BG);
        Difficulty difficulty = game.getDifficulty();
        String color = switch (difficulty) {
            case EASY -> "#81C784";
            case NORMAL -> WHITE;
            case HARD -> "#FF5252";
        };
        String hint = switch (difficulty) {
            case EASY -> "Weaker monsters, more healing";
            case NORMAL -> "The standard adventure";
            case HARD -> "Stronger monsters, no healing";
        };
        drawCentered(game, 22, "- DIFFICULTY (Left / Right) -", GOLD, BG);
        drawCentered(game, 23, "<  " + difficulty.getLabel() + "  >", color, BG);
        drawCentered(game, 24, hint, TEXT, BG);

        drawCentered(game, 26, " PRESS ENTER TO START ", BG, GOLD);
    }

    /**
     * Writes a text centred on a row of the window.
     */
    private void drawCentered(Game game, int y, String text, String fg, String bg) {
        game.drawAt((game.getScreenWidth() - text.length()) / 2, y, text, fg, bg);
    }
    /**
     * Writes a key and what it does, aligned in two columns.
     */
    private void drawControl(Game game, int y, String key, String action) {
        int left = (game.getScreenWidth() - 40) / 2;
        game.drawAt(left + 10, y, key, WHITE, BG);
        game.drawAt(left + 18, y, action, TEXT, BG);
    }

    /**
     * Writes an item symbol in its own colour, followed by its name.
     */
    private void drawLegend(Game game, int y, int x, String symbol, String color, String label) {
        int left = (game.getScreenWidth() - 40) / 2;
        game.drawAt(left + x, y, symbol, color, BG);
        game.drawAt(left + x + 2, y, label, TEXT, BG);
    }

    @Override
    public boolean isFinished() { return false; }

    @Override
    public boolean isVictory() { return false; }
}
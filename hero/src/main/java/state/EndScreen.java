package state;

import game.Game;

import java.util.List;

/**
 * Draws the full-screen layout shared by the game over and victory screens.
 */
final class EndScreen {
    private static final String TEXT = "#FFFFFF";

    private EndScreen() { }
    /**
     * Fills the window with a framed title, some lines of detail and the controls.
     * @param game The game to draw on.
     * @param title The title inside the frame.
     * @param bg The colour of the background.
     * @param accent The colour of the frame, the title and the trees.
     * @param lines The detail lines, shown below the frame.
     */
    static void draw(Game game, String title, String bg, String accent, List<String> lines) {
        game.fillScreen(bg);

        String trees = "\u2663 ".repeat(game.getScreenWidth() / 2);
        int last = game.getScreenHeight() - 1;
        game.drawAt(0, 0, trees, accent, bg);
        game.drawAt(0, last, trees, accent, bg);

        drawCentered(game, 5, "\u2554" + "\u2550".repeat(36) + "\u2557", accent, bg);
        drawCentered(game, 6, "\u2551" + " ".repeat(36) + "\u2551", accent, bg);
        drawCentered(game, 7, "\u255A" + "\u2550".repeat(36) + "\u255D", accent, bg);
        drawCentered(game, 6, title, accent, bg);

        int row = 10;
        for (String line : lines) {
            drawCentered(game, row++, line, TEXT, bg);
        }

        drawCentered(game, last - 3, " R: RESTART    Q: QUIT ", bg, accent);
    }

    private static void drawCentered(Game game, int y, String text, String fg, String bg) {
        game.drawAt((game.getScreenWidth() - text.length()) / 2, y, text, fg, bg);
    }
}
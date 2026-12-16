package viewer;

import gui.GUI;
import model.Coin;
import model.Monster;
import model.Position;
import model.Wall;
import model.arena.Arena;

public class ArenaViewer {
    private final HeroViewer heroViewer = new HeroViewer();
    private final WallViewer wallViewer = new WallViewer();
    private final CoinViewer coinViewer = new CoinViewer();
    private final DoorViewer doorViewer = new DoorViewer();
    private final MonsterViewer monsterViewer = new MonsterViewer();

    /**
     * Draws the arena elements on the screen.
     * In order: fills the background, draw the walls, door, coins, monster,
     * and lastly the hero. Also, draws the health points, coins collected,
     * and the score on the top wall.
     * @param arena The arena to draw.
     * @param gui The GUI to draw on.
     * @param totalScore The current total score.
     * @param timeBonus The current time bonus.
     */
    public void draw(Arena arena, GUI gui, int totalScore, int timeBonus) {
        // background
        gui.fillBackground(arena.getWidth(), arena.getHeight(), "#96e072");
        // arena elements
        for (Wall wall : arena.getWalls()) wallViewer.draw(wall, gui);
        if (arena.getDoor() != null) doorViewer.draw(arena.getDoor(), gui);
        for (Coin coin : arena.getCoins()) coinViewer.draw(coin, gui);
        for (Monster monster : arena.getMonsters()) monsterViewer.draw(monster, gui);
        heroViewer.draw(arena.getHero(), gui);

        drawHud(arena, gui, totalScore, timeBonus);

        // end game message
        if (arena.verifyGameOver()) {
            drawCenterBanner(arena, gui,
                    "GAME OVER! Score: " + totalScore + " (R: Restart | Q: Quit)",
                    "#AA0000", "#FFFFFF");
        }
    }

    /**
     * Draws the health points, coins collected, and the score on the top wall.
     * @param arena The arena to read the values from.
     * @param gui The GUI to draw on.
     * @param totalScore The current total score.
     * @param timeBonus The current time bonus.
     */
    // hud on top wall.
    private void drawHud(Arena arena, GUI gui, int totalScore, int timeBonus) {
        String hpText = " HP:" + arena.getHero().getHealth() + " ";
        String coinText = arena.getDoor() != null && arena.getDoor().isOpen()
                ? " [DOOR OPEN] "
                : " Coins:" + arena.getCoinsCollected() + "/5 ";
        String scoreText = " Score:" + totalScore + " (TimeBonus: " + timeBonus + ") ";

        gui.drawText(new Position(1, 0), hpText, "#FFFFFF", "#333333");
        gui.drawText(new Position(hpText.length() + 2, 0), coinText, "#FFFFFF", "#333333");
        gui.drawText(new Position(Math.max(1, arena.getWidth() - scoreText.length() - 1), 0),
                scoreText, "#FFFFFF", "#333333");
    }

    /**
     * Draws a centered banner on the screen.
     * @param arena The arena, used to find the center of the screen.
     * @param gui The GUI to draw on.
     * @param message The message to display in the banner.
     * @param bgColor The background color of the banner.
     * @param fgColor The foreground color of the banner.
     */
    private void drawCenterBanner(Arena arena, GUI gui, String message, String bgColor, String fgColor) {
        int startX = Math.max(1, (arena.getWidth() - message.length()) / 2);
        int startY = arena.getHeight() / 2;
        gui.drawText(new Position(startX, startY), message, fgColor, bgColor);
    }
}
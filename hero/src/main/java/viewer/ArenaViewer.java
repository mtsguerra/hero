package viewer;

import gui.GUI;
import model.Coin;
import model.Monster;
import model.Position;
import model.Wall;
import model.arena.Arena;
import model.Item;
import model.Hero;

public class ArenaViewer {
    private final HeroViewer heroViewer = new HeroViewer();
    private final WallViewer wallViewer = new WallViewer();
    private final CoinViewer coinViewer = new CoinViewer();
    private final StairsViewer stairsViewer = new StairsViewer();
    private final MonsterViewer monsterViewer = new MonsterViewer();
    private final ItemViewer itemViewer = new ItemViewer();
    public static final int HUD_ROWS = 3;

    /**
     * Draws the arena elements on the screen in the colours of the first level.
     * In order: fills the background, draws the walls, stairs, coins, items,
     * monsters, and lastly the hero, followed by the status panel below the arena.
     * @param arena The arena to draw.
     * @param gui The GUI to draw on.
     * @param totalScore The current total score.
     * @param timeBonus The current time bonus.
     */
    public void draw(Arena arena, GUI gui, int totalScore, int timeBonus) {
        draw(arena, gui, totalScore, timeBonus, 0);
    }

    /**
     * Draws the arena in the colours of the given level.
     * @param arena The arena to draw.
     * @param gui The GUI to draw on.
     * @param totalScore The current total score.
     * @param timeBonus The current bonus.
     * @param levelIndex The index of the level, which picks the colours.
     */
    public void draw(Arena arena, GUI gui, int totalScore, int timeBonus, int levelIndex) {
        draw(arena, gui, totalScore, timeBonus, Palette.forLevel(levelIndex));
    }

    /**
     * Draws the arena in the colours of the given palette.
     * @param arena The arena to draw.
     * @param gui The GUI to draw on.
     * @param totalScore The current total score.
     * @param timeBonus The current bonus.
     * @param palette The colours and symbols of the scenery.
     */
    public void draw(Arena arena, GUI gui, int totalScore, int timeBonus, Palette palette) {
        // background
        gui.fillBackground(arena.getWidth(), arena.getHeight(), palette.ground());
        drawGrass(arena, gui, palette);
        // arena elements
        for (Wall wall : arena.getWalls()) wallViewer.draw(wall, gui, palette);
        if (arena.getStairs() != null) stairsViewer.draw(arena.getStairs(), gui, arena.getHero().hasKey());
        for (Coin coin : arena.getCoins()) coinViewer.draw(coin, gui, palette);
        for (Item item : arena.getItems()) itemViewer.draw(item, gui);
        for (Monster monster : arena.getMonsters()) monsterViewer.draw(monster, gui);
        heroViewer.draw(arena.getHero(), gui);

        drawHud(arena, gui, totalScore, timeBonus);
    }

    /**
     * Draws the status panel below the arena: hero stats, score and the
     * messages of the last turn (or the controls when there are none).
     * @param arena The arena to read the values from.
     * @param gui The GUI to draw on.
     * @param totalScore The current total score.
     * @param timeBonus The current time bonus.
     */
    private void drawHud(Arena arena, GUI gui, int totalScore, int timeBonus) {
        Hero hero = arena.getHero();
        int y = arena.getHeight();
        drawHudRow(gui, arena, y, " HP:" + hero.getHealth() + " ATK:" + hero.getAttackPower()
                + " DEF:" + hero.getDefense() + " Coins:" + arena.getCoinsCollected()
                + " Pot:" + hero.getPotions() + (hero.hasKey() ? " Key" : ""));
        drawHudRow(gui, arena, y + 1, " Score:" + totalScore + "  Bonus:" + timeBonus);
        String message = arena.getMessages().isEmpty()
                ? " Arrows:move H:potion R:restart Q:quit"
                : " " + String.join(" ", arena.getMessages());
        drawHudRow(gui, arena, y + 2, message);
    }

    /**
     * Scatters tufts of grass over the ground. They are only decoration: the
     * position comes from a fixed formula, so they never move, and everything
     * drawn afterwards covers them.
     * @param arena The arena, used for its size.
     * @param gui The GUI to draw on.
     * @param palette The colours to use.
     */
    private void drawGrass(Arena arena, GUI gui, Palette palette) {
        for (int y = 1; y < arena.getHeight() - 1; y++) {
            for (int x = 1; x < arena.getWidth() - 1; x++) {
                if (Math.floorMod((x * 83492791) ^ (y * 41852203), 11) == 0) {
                    gui.drawCharacter(new Position(x, y), palette.grassSymbol(), palette.grass());
                }
            }
        }
    }

    /**
     * Draws one row of the status panel, padded or cut to the arena width.
     * @param gui The GUI to draw on.
     * @param arena The arena, used to know the width.
     * @param y The row to draw on.
     * @param text The text of the row.
     */
    private void drawHudRow(GUI gui, Arena arena, int y, String text) {
        int width = arena.getWidth();
        String row = String.format("%-" + width + "s", text).substring(0, width);
        gui.drawText(new Position(0, y), row, "#FFFFFF", "#333333");
    }
}
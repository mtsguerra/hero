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
    private static final String HUD_BG = "#333333";
    private static final String LABEL = "#B0BEC5";
    private static final int BAR_LENGTH = 10;

    private record Segment(String text, String color) { }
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
        draw(arena, gui, totalScore, timeBonus, palette, "");
    }

    /**
     * Draws the arena in the colours of the given palette, with the level shown in the panel.
     * @param arena The arena to draw.
     * @param gui The GUI to draw on.
     * @param totalScore The current total score.
     * @param timeBonus The current bonus.
     * @param palette The colours and symbols of the scenery.
     * @param levelLabel The text that tells the level, such as "Lv 3/7".
     */
    public void draw(Arena arena, GUI gui, int totalScore, int timeBonus, Palette palette,
                     String levelLabel) {
        gui.fillBackground(arena.getWidth(), arena.getHeight(), palette.ground());
        drawGrass(arena, gui, palette);
        // arena elements
        for (Wall wall : arena.getWalls()) wallViewer.draw(wall, gui, palette);
        if (arena.getStairs() != null) stairsViewer.draw(arena.getStairs(), gui, arena.getHero().hasKey());
        for (Coin coin : arena.getCoins()) coinViewer.draw(coin, gui, palette);
        for (Item item : arena.getItems()) itemViewer.draw(item, gui);
        for (Monster monster : arena.getMonsters()) monsterViewer.draw(monster, gui);
        heroViewer.draw(arena.getHero(), gui);

        drawHud(arena, gui, totalScore, timeBonus, levelLabel);
    }

    /**
     * Draws the status panel below the arena: health bar and stats, level,
     * coins, key and score, and the messages of the last turn (or the controls
     * when there are none).
     * @param arena The arena to read the values from.
     * @param gui The GUI to draw on.
     * @param totalScore The current total score.
     * @param timeBonus The current time bonus.
     * @param levelLabel The text that tells the level.
     */
    private void drawHud(Arena arena, GUI gui, int totalScore, int timeBonus, String levelLabel) {
        Hero hero = arena.getHero();
        int y = arena.getHeight();
        String health = healthColor(hero.getHealth());
        drawHudSegments(gui, arena, y,
                new Segment(" HP ", LABEL),
                new Segment(healthBar(hero.getHealth(), hero.getMaxHealth()), health),
                new Segment(" " + hero.getHealth(), health),
                new Segment("  ATK ", LABEL),
                new Segment(String.valueOf(hero.getAttackPower()), "#FFA726"),
                new Segment("  DEF ", LABEL),
                new Segment(String.valueOf(hero.getDefense()), "#4DD0E1"),
                new Segment("  Pot ", LABEL),
                new Segment(String.valueOf(hero.getPotions()), "#FF5252"));

        drawHudSegments(gui, arena, y + 1,
                new Segment(" " + levelLabel, "#FFFFFF"),
                new Segment("  Coins ", LABEL),
                new Segment(String.valueOf(arena.getCoinsCollected()), "#FFEB3B"),
                new Segment("  Key ", LABEL),
                new Segment(hero.hasKey() ? "\u2666" : "-", hero.hasKey() ? "#CE93D8" : "#757575"),
                new Segment("  Score ", LABEL),
                new Segment(String.valueOf(totalScore), "#FFFFFF"),
                new Segment("  Bonus ", LABEL),
                new Segment(String.valueOf(timeBonus), "#FFFFFF"));

        if (arena.getMessages().isEmpty()) {
            drawHudSegments(gui, arena, y + 2,
                    new Segment(" Arrows:move  H:potion  R:restart  Q:quit", "#90A4AE"));
        } else {
            drawHudSegments(gui, arena, y + 2,
                    new Segment(" " + String.join("  ", arena.getMessages()), "#FFFFFF"));
        }
    }

    /**
     * Builds the health bar, filled in proportion to the health left.
     * @param health The current health.
     * @param max The maximum health.
     * @return The bar, as a text of filled and empty blocks.
     */
    private String healthBar(int health, int max) {
        int filled = Math.round((float) BAR_LENGTH * health / max);
        return "\u2588".repeat(filled) + "\u2591".repeat(BAR_LENGTH - filled);
    }

    /**
     * Picks the colour of the health: green when healthy, yellow when hurt
     * and red when close to dying.
     * @param health The hero's health.
     * @return The colour to draw the health with.
     */
    private String healthColor(int health) {
        if (health >= 50) return "#7CFC00";
        if (health >= 25) return "#FFEB3B";
        return "#FF5252";
    }

    /**
     * Draws one row of the status panel made of coloured pieces, one after the other.
     * @param gui The GUI to draw on.
     * @param arena The arena, used to know the width.
     * @param y The row to draw on.
     * @param segments The pieces of text and their colours.
     */
    private void drawHudSegments(GUI gui, Arena arena, int y, Segment... segments) {
        drawHudRow(gui, arena, y, ""); // paints the row background first
        int x = 0;
        for (Segment segment : segments) {
            gui.drawText(new Position(x, y), segment.text(), segment.color(), HUD_BG);
            x += segment.text().length();
        }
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
        gui.drawText(new Position(0, y), row, "#FFFFFF", HUD_BG);
    }
}
package viewer;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * The colours and symbols of the scenery in one level.
 * @param ground The colour of the ground.
 * @param tree The colour of the main wall symbol.
 * @param pine The colour of the second wall symbol, scattered among the first.
 * @param grass The colour of the ground decoration.
 * @param coin The colour of the coins, chosen to stand out from the ground.
 * @param treeSymbol The main wall symbol.
 * @param pineSymbol The second wall symbol.
 * @param grassSymbol The ground decoration symbol.
 */
public record Palette(String ground, String tree, String pine, String grass, String coin,
                      char treeSymbol, char pineSymbol, char grassSymbol) {
    private static final char TREE = '\u2663';
    private static final char PINE = '\u2660';
    private static final char GRASS = '"';
    private static final String GOLD = "#ffff3f";

    private static final List<Palette> LEVELS = List.of(
            new Palette("#96e072", "#14521C", "#1B5E20", "#6FBF4A", GOLD, TREE, PINE, GRASS),
            new Palette("#BFDB6E", "#8A4B08", "#6D3A05", "#A3BF4E", GOLD, TREE, PINE, GRASS),
            new Palette("#86D9B0", "#0B4F4A", "#14605A", "#5FBF92", GOLD, TREE, PINE, GRASS),
            new Palette("#A8D8E0", "#2C4F6B", "#1F3F57", "#86BFCB", GOLD, TREE, PINE, GRASS),
            new Palette("#D6C57A", "#5D4037", "#4E342E", "#B8A55A", GOLD, TREE, PINE, GRASS),
            // ocean: sand, waves and sand specks; the coins turn green like coral
            new Palette("#E9DDA6", "#0D47A1", "#1565C0", "#C9B97A", "#00796B", '\u2248', '~', ','),
            // cave: light stone, rocks and pebbles
            new Palette("#CFC8BF", "#37332F", "#4E4A47", "#A8A097", GOLD, '\u25B2', '\u2593', '.'));
    /**
     * Gets the palette of a level.
     * @param levelIndex The index of the level, starting at zero.
     * @return The palette of the level, repeating from the first if there are more levels.
     */
    public static Palette forLevel(int levelIndex) {
        return LEVELS.get(Math.floorMod(levelIndex, LEVELS.size()));
    }

    /**
     * Picks the palettes of one run: the first theme at the start, the last
     * theme at the end, and the others in random order in between.
     * @param random The source of randomness.
     * @return The palettes of the levels of the run, in order.
     */
    public static List<Palette> randomRun(Random random) {
        List<Palette> middle = new ArrayList<>(LEVELS.subList(1, LEVELS.size() - 1));
        Collections.shuffle(middle, random);
        List<Palette> run = new ArrayList<>();
        run.add(LEVELS.get(0));
        run.addAll(middle);
        run.add(LEVELS.get(LEVELS.size() - 1));
        return run;
    }

    /**
     * Gets the background colour of the status panel: a darker shade of the tree colour.
     * @return The colour, as a hex text.
     */
    public String hud() {
        int rgb = Integer.parseInt(tree.substring(1), 16);
        int r = (rgb >> 16 & 0xFF) / 2;
        int g = (rgb >> 8 & 0xFF) / 2;
        int b = (rgb & 0xFF) / 2;
        return String.format("#%02X%02X%02X", r, g, b);
    }
}
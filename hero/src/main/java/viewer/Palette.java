package viewer;

import java.util.List;

/**
 * The colours of the forest in one level.
 * @param ground The colour of the ground.
 * @param tree The colour of the round trees.
 * @param pine The colour of the pointed trees.
 * @param grass The colour of the grass tufts.
 */
public record Palette(String ground, String tree, String pine, String grass) {
    private static final List<Palette> LEVELS = List.of(
            new Palette("#96e072", "#14521C", "#1B5E20", "#6FBF4A"),
            new Palette("#BFDB6E", "#8A4B08", "#6D3A05", "#A3BF4E"),new Palette("#86D9B0", "#0B4F4A", "#14605A", "#5FBF92"),
            new Palette("#A8D8E0", "#2C4F6B", "#1F3F57", "#86BFCB"),
            new Palette("#D6C57A", "#5D4037", "#4E342E", "#B8A55A"));

    /**
     * Gets the palette of a level.
     * @param levelIndex The index of the level, starting at zero.
     * @return The palette of the level, repeating from the first if there are more levels.
     */
    public static Palette forLevel(int levelIndex) {
        return LEVELS.get(Math.floorMod(levelIndex, LEVELS.size()));
    }
}

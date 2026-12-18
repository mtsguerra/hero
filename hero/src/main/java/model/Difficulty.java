package model;

/**
 * The difficulty of a run: how hard the monsters hit, how much the hero heals
 * between levels and how fast the level bonus shrinks.
 */
public enum Difficulty {
    EASY("EASY", 70, 20, 2),
    NORMAL("NORMAL", 100, 10, 3),
    HARD("HARD", 130, 0, 4);

    private final String label;
    private final int damagePercent;
    private final int levelHeal;
    private final int turnPenalty;

    Difficulty(String label, int damagePercent, int levelHeal, int turnPenalty) {
        this.label = label;
        this.damagePercent = damagePercent;
        this.levelHeal = levelHeal;
        this.turnPenalty = turnPenalty;
    }
    public String getLabel() { return label; }
    public int getDamagePercent() { return damagePercent; }
    public int getLevelHeal() { return levelHeal; }
    public int getTurnPenalty() { return turnPenalty; }

    public Difficulty next() {
        return values()[(ordinal() + 1) % values().length];
    }

    public Difficulty previous() {
        return values()[(ordinal() + values().length - 1) % values().length];
    }
}
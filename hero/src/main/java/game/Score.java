package game;

import model.arena.Arena;

/**
 * Keeps the score of a run: what the finished levels gave, and how to count
 * what the current level has given so far.
 */
public class Score {
    private static final int COIN_POINTS = 100;
    private static final int KILL_POINTS = 150;
    private static final int LEVEL_POINTS = 500;
    private static final int HEALTH_POINTS = 5;
    private static final int INITIAL_BONUS = 1000;
    private static final int PENALTY_PER_TURN = 3;

    private int banked = 0;

    /**
     * Gets the points already kept from the finished levels.
     * @return The kept points.
     */
    public int getBanked() {
        return banked;
    }

    /**
     * Forgets everything, to start a new run.
     */
    public void reset() {
        banked = 0;
    }

    /**
     * Gets the bonus of a level, which shrinks with every turn spent.
     * @param arena The arena of the level.
     * @return The bonus, never below zero.
     */
    public int bonus(Arena arena) {
        return Math.max(0, INITIAL_BONUS - arena.getTurns() * PENALTY_PER_TURN);
    }

    /**
     * Counts the points the current level has given so far.
     * @param arena The arena of the level.
     * @param bonus The bonus to add.
     * @return The coins, the kills and the bonus, in points.
     */
    public int levelPoints(Arena arena, int bonus) {
        return arena.getCoinsCollected() * COIN_POINTS
                + arena.getMonstersKilled() * KILL_POINTS
                + bonus;
    }
    /**
     * Keeps the points of a finished level, with the completion points and
     * the points for the health the hero has left.
     * @param arena The arena of the finished level.
     */
    public void bank(Arena arena) {
        banked += levelPoints(arena, bonus(arena))
                + LEVEL_POINTS
                + arena.getHero().getHealth() * HEALTH_POINTS;
    }
}
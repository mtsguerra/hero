package model.arena;

import model.*;

import java.util.List;
import java.util.ArrayList;

public class Arena {

    private final int width;
    private final int height;
    private final Hero hero;
    private final List<Wall> walls;
    private final boolean[][] wallGrid;
    private final List<Coin> coins;
    private final List<Item> items;
    private final List<Monster> monsters;
    private final Stairs stairs;
    private final List<String> messages = new ArrayList<>();

    private boolean levelCompleted;
    private Difficulty difficulty = Difficulty.NORMAL;
    private int coinsCollected = 0;
    private int monstersKilled = 0;
    private int turns = 0;

    /**
     * Generates an arena from a map resource file.
     * @param mapResourcePath The path to the map resource file.
     */
    public Arena(String mapResourcePath) {
        this(mapResourcePath, 100);
    }

    public Arena(String mapResourcePath, int initialHeroHealth) {
        try {
            ArenaLoader loader = new ArenaLoader(mapResourcePath);
            this.width = loader.getWidth();
            this.height = loader.getHeight();
            this.hero = loader.getHero();
            // sets the health carried over from the previous level
            this.hero.setHealth(initialHeroHealth);
            this.walls = loader.getWalls();
            this.wallGrid = loader.getWallGrid();
            this.coins = loader.getCoins();
            this.items = loader.getItems();
            this.monsters = loader.getMonsters();
            this.stairs = loader.getStairs();
        } catch (Exception e) {
            throw new RuntimeException("Error loading map: " + mapResourcePath, e);
        }
    }

    public List<Wall> getWalls() {
        return walls;
    }

    public List<Coin> getCoins() {
        return coins;
    }

    public List<Monster> getMonsters() {
        return monsters;
    }

    public Stairs getStairs() {
        return stairs;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Hero getHero() {
        return hero;
    }

    public List<Item> getItems() {
        return items;
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public int getCoinsCollected() {
        return coinsCollected;
    }

    public int getMonstersKilled() {
        return monstersKilled;
    }

    public Monster getMonsterAt(Position position) {
        for (Monster monster : monsters) {
            if (monster.getPosition().equals(position)) return monster;
        }
        return null;
    }

    /**
     * Checks if an element can move to a given position.
     * Checks if the position is within the arena boundaries and if it is not occupied by a wall.
     * @param position The position to check.
     * @return True if the element can move to the position, false otherwise.
     */
    public boolean canMoveElement(Position position){
        int x = position.getX();
        int y = position.getY();
        if (x < 0 || x >= width || y < 0 || y >= height){
            return false;
        }
        return !wallGrid[x][y];
    }

    public void killMonster(Monster monster) {
        monsters.remove(monster);
        monstersKilled++;
    }

    public void collectCoin(Coin coin) {
        coins.remove(coin);
        coinsCollected++;
    }

    /**
     * Counts one more turn spent by the hero.
     */
    public void incrementTurns() {
        turns++;
    }

    /**
     * Gets the number of turns the hero has spent in this level.
     * @return The number of turns.
     */
    public int getTurns() {
        return turns;
    }

    public void setLevelCompleted(boolean levelCompleted) {
        this.levelCompleted = levelCompleted;
    }

    public boolean verifyGameOver(){
        return hero.isDead();
    }

    public boolean isLevelCompleted() {
        return levelCompleted;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public void addMessage(String message) {
        messages.add(message);
    }

    public void clearMessages() {
        messages.clear();
    }

    public List<String> getMessages() {
        return messages;
    }
}
package controller;

import gui.GUI;
import model.Hero;
import model.Position;
import model.Monster;
import model.Coin;
import model.Item;
import model.arena.Arena;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class HeroControllerTest {

    /**
     * Verifies that the hero cannot move into a blocked position.
     */
    @Test
    public void testCannotMoveThroughWall() {
        Arena arena = mock(Arena.class);
        Hero hero = new Hero(3, 5);

        when(arena.getHero()).thenReturn(hero);
        when(arena.canMoveElement(new Position(4, 5)))
                .thenReturn(false);

        HeroController controller = new HeroController(arena);

        boolean result = controller.processAction(GUI.ACTION.RIGHT);

        assertFalse(result);
        assertEquals(new Position(3, 5), hero.getPosition());
    }

    /**
     * Verifies that the hero moves when the destination is free.
     */
    @Test
    public void testMoveToFreePosition() {
        Arena arena = mock(Arena.class);
        Hero hero = new Hero(3, 5);

        when(arena.getHero()).thenReturn(hero);
        when(arena.canMoveElement(new Position(4, 5)))
                .thenReturn(true);
        when(arena.getCoins()).thenReturn(java.util.Collections.emptyList());
        when(arena.getItems()).thenReturn(java.util.Collections.emptyList());

        HeroController controller = new HeroController(arena);

        boolean result = controller.processAction(GUI.ACTION.RIGHT);

        assertTrue(result);
        assertEquals(new Position(4, 5), hero.getPosition());
    }

    /**
     * Verifies that the hero attacks a monster instead of moving
     * into its position.
     */
    @Test
    public void testAttackMonsterInsteadOfMoving() {
        Arena arena = mock(Arena.class);
        Monster monster = mock(Monster.class);
        Hero hero = new Hero(3, 5);

        Position monsterPosition = new Position(4, 5);

        when(arena.getHero()).thenReturn(hero);
        when(arena.getMonsterAt(monsterPosition)).thenReturn(monster);

        HeroController controller = new HeroController(arena);

        boolean result = controller.processAction(GUI.ACTION.RIGHT);

        assertTrue(result);
        assertEquals(new Position(3, 5), hero.getPosition());

        verify(monster).takeDamage(hero.getAttackPower());
        verify(arena, never()).killMonster(monster);
    }

    /**
     * Verifies that a monster is removed from the arena
     * when the hero's attack kills it.
     */
    @Test
    public void testKillMonster() {
        Arena arena = mock(Arena.class);
        Monster monster = mock(Monster.class);
        Hero hero = new Hero(3, 5);

        Position monsterPosition = new Position(4, 5);

        when(arena.getHero()).thenReturn(hero);
        when(arena.getMonsterAt(monsterPosition)).thenReturn(monster);
        when(monster.isDead()).thenReturn(true);

        HeroController controller = new HeroController(arena);

        boolean result = controller.processAction(GUI.ACTION.RIGHT);

        assertTrue(result);
        assertEquals(new Position(3, 5), hero.getPosition());

        verify(monster).takeDamage(hero.getAttackPower());
        verify(arena).killMonster(monster);
        verify(arena).addMessage("You killed it!");
    }

    /**
     * Verifies that a coin is collected when the hero
     * moves onto its position.
     */
    @Test
    public void testCollectCoin() {
        Arena arena = mock(Arena.class);
        Hero hero = new Hero(3, 5);
        Coin coin = mock(Coin.class);

        Position newPosition = new Position(4, 5);

        when(arena.getHero()).thenReturn(hero);
        when(arena.canMoveElement(newPosition)).thenReturn(true);
        when(arena.getCoins()).thenReturn(java.util.List.of(coin));
        when(coin.getPosition()).thenReturn(newPosition);
        when(arena.getItems()).thenReturn(java.util.Collections.emptyList());

        HeroController controller = new HeroController(arena);

        boolean result = controller.processAction(GUI.ACTION.RIGHT);

        assertTrue(result);
        assertEquals(newPosition, hero.getPosition());
        verify(arena).collectCoin(coin);
    }

    /**
     * Verifies that an item is applied to the hero and
     * removed from the arena when collected.
     */
    @Test
    public void testPickUpItem() {
        Arena arena = mock(Arena.class);
        Hero hero = new Hero(3, 5);
        Item item = mock(Item.class);

        Position newPosition = new Position(4, 5);

        when(arena.getHero()).thenReturn(hero);
        when(arena.canMoveElement(newPosition)).thenReturn(true);
        when(arena.getCoins()).thenReturn(java.util.Collections.emptyList());
        when(arena.getItems()).thenReturn(java.util.List.of(item));
        when(item.getPosition()).thenReturn(newPosition);

        HeroController controller = new HeroController(arena);

        boolean result = controller.processAction(GUI.ACTION.RIGHT);

        assertTrue(result);
        assertEquals(newPosition, hero.getPosition());

        verify(item).applyTo(hero);
        verify(arena).removeItem(item);
    }

    /**
     * Verifies that drinking a potion restores health
     * and consumes one potion.
     */
    @Test
    public void testDrinkPotion() {
        Arena arena = mock(Arena.class);
        Hero hero = new Hero(3, 5);

        hero.decreaseHealth(50);
        hero.addPotion();

        when(arena.getHero()).thenReturn(hero);

        HeroController controller = new HeroController(arena);

        boolean result = controller.processAction(GUI.ACTION.HEAL);

        assertTrue(result);
        assertEquals(80, hero.getHealth());
        assertEquals(0, hero.getPotions());

        verify(arena).addMessage("Potion: +30 HP");
    }
}

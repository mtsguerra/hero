package state;

import game.Game;
import gui.GUI;

public interface State {
    /** Reacts to the player's action in this state. */
    void handle(Game game, GUI.ACTION action);

    /** Draws what this state adds on top of the arena. */
    void drawOverlay(Game game);

    /** True when the run is over (game over or victory). */
    boolean isFinished();

    /** True when the player has won. */
    boolean isVictory();
}
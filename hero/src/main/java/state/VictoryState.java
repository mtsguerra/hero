package state;

import game.Game;
import gui.GUI;

import java.util.List;

public class VictoryState implements State {
    @Override
    public void handle(Game game, GUI.ACTION action) {
        if (action == GUI.ACTION.RESTART) game.restartGame();
    }

    @Override
    public void drawOverlay(Game game) {
        EndScreen.draw(game, "V I C T O R Y", "#0F3D1A", "#FFD54F", List.of(
                "You escaped the forest!",
                "All " + game.getLevelCount() + " levels cleared",
                "",
                "Final score: " + game.getAccumulatedScore()));
    }

    @Override
    public boolean isFinished() { return true; }

    @Override
    public boolean isVictory() { return true; }
}
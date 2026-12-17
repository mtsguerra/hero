package state;

import game.Game;
import gui.GUI;

import java.util.List;

public class GameOverState implements State {
    @Override
    public void handle(Game game, GUI.ACTION action) {
        if (action == GUI.ACTION.RESTART) game.restartGame();
    }

    @Override
    public void drawOverlay(Game game) {
        EndScreen.draw(game, "G A M E   O V E R", "#2B0A0A", "#FF5252", List.of(
                "You died on level " + game.getCurrentLevel() + "/" + game.getLevelCount(),
                "",
                "Score: " + game.getTotalCurrentScore()));
    }

    @Override
    public boolean isFinished() { return true; }

    @Override
    public boolean isVictory() { return false; }
}
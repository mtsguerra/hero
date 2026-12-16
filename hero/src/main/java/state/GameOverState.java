package state;

import game.Game;
import gui.GUI;

public class GameOverState implements State {
    @Override
    public void handle(Game game, GUI.ACTION action) {
        if (action == GUI.ACTION.RESTART) game.restartGame();
    }

    @Override
    public void drawOverlay(Game game) {
        game.drawBanner("GAME OVER! Score: " + game.getTotalCurrentScore()
                + " (R: Restart | Q: Quit)", "#FFFFFF", "#AA0000");
    }

    @Override
    public boolean isFinished() { return true; }

    @Override
    public boolean isVictory() { return false; }
}
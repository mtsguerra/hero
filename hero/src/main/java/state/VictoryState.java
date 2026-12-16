package state;

import game.Game;
import gui.GUI;

public class VictoryState implements State {
    @Override
    public void handle(Game game, GUI.ACTION action) {
        if (action == GUI.ACTION.RESTART) game.restartGame();
    }

    @Override
    public void drawOverlay(Game game) {
        game.drawBanner("VICTORY! Final Score: " + game.getAccumulatedScore() + " (R: Restart | Q: Quit)", "#FFFFFF", "#008800");
    }

    @Override
    public boolean isFinished() { return true; }

    @Override
    public boolean isVictory() { return true; }
}
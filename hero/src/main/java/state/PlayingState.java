package state;

import game.Game;
import gui.GUI;

public class PlayingState implements State {
    @Override
    public void handle(Game game, GUI.ACTION action) {
        game.getArenaController().step(action);
        if (game.getArena().verifyGameOver()) {
            game.setState(new GameOverState());
        } else if (game.getArena().isLevelCompleted()) {
            game.nextLevel();
        }
    }

    @Override
    public void drawOverlay(Game game) { }

    @Override
    public boolean isFinished() { return false; }

    @Override
    public boolean isVictory() { return false; }
}
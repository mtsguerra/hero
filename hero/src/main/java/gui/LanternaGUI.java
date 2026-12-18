package gui;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import model.Position;

import java.io.IOException;

public class LanternaGUI implements GUI {
    private final Screen screen;
    // stores the background color to avoid black squares on characters and
    // elements
    private String background = "#000000";

    /**
     * Starts the terminal screen with the size given.
     * @param width The width of the screen.
     * @param height The height of the screen.
     * @throws IOException If the terminal cannot be created.
     */
    public LanternaGUI(int width, int height) throws IOException {
        Terminal terminal = new DefaultTerminalFactory()
                .setInitialTerminalSize(new TerminalSize(width, height))
                .createTerminal();
        this.screen = new TerminalScreen(terminal);
        this.screen.setCursorPosition(null);
        this.screen.startScreen();
        this.screen.doResizeIfNecessary();
    }

    @Override
    public ACTION getNextAction() throws IOException {
        KeyStroke key = screen.readInput();
        // closing the terminal also ends the game
        if (key.getKeyType() == KeyType.EOF) return ACTION.QUIT;
        if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            if (c == 'q' || c == 'Q') return ACTION.QUIT;
            if (c == 'r' || c == 'R') return ACTION.RESTART;
            if (c == 'h' || c == 'H') return ACTION.HEAL;
            return ACTION.NONE;
        }
        return switch (key.getKeyType()) {
            case ArrowUp -> ACTION.UP;
            case ArrowDown -> ACTION.DOWN;
            case ArrowLeft -> ACTION.LEFT;
            case ArrowRight -> ACTION.RIGHT;
            case Enter -> ACTION.SELECT;
            default -> ACTION.NONE;
        };
    }

    @Override
    public void drawCharacter(Position position, char c, String color) {
        TextGraphics g = screen.newTextGraphics();
        g.setBackgroundColor(TextColor.Factory.fromString(background));
        g.setForegroundColor(TextColor.Factory.fromString(color));
        g.enableModifiers(SGR.BOLD);
        g.putString(new TerminalPosition(position.getX(), position.getY()), String.valueOf(c));
        g.clearModifiers();
    }

    @Override
    public void drawText(Position position, String text, String fgColor, String bgColor) {
        TextGraphics g = screen.newTextGraphics();
        g.setBackgroundColor(TextColor.Factory.fromString(bgColor));
        g.setForegroundColor(TextColor.Factory.fromString(fgColor));
        g.enableModifiers(SGR.BOLD);
        g.putString(new TerminalPosition(position.getX(), position.getY()), text);
        g.clearModifiers();
    }

    @Override
    public void fillBackground(int width, int height, String color) {
        this.background = color;
        TextGraphics g = screen.newTextGraphics();
        g.setBackgroundColor(TextColor.Factory.fromString(color));
        g.fillRectangle(new TerminalPosition(0, 0), new TerminalSize(width, height), ' ');
    }

    @Override
    public void clear() {
        screen.clear();
    }

    @Override
    public void refresh() throws IOException {
        screen.refresh();
    }

    @Override
    public void close() throws IOException {
        screen.close();
    }

}
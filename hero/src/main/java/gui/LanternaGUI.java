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
import com.googlecode.lanterna.terminal.swing.SwingTerminalFontConfiguration;
import model.Position;

import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class LanternaGUI implements GUI {
    private static final int FONT_SIZE = 20;
    // in order of priority; the first one installed that can draw a character is used
    private static final String[] FONT_NAMES = {"Menlo", "DejaVu Sans Mono", "Consolas", Font.MONOSPACED};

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
                .setTerminalEmulatorFontConfiguration(createFontConfiguration())
                .setTerminalEmulatorTitle("Forest Hero")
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

    /**
     * Builds the font configuration of the window: a bigger font, trying the
     * fonts of {@link #FONT_NAMES} that are installed in this computer.
     * @return The font configuration for the terminal window.
     */
    private static SwingTerminalFontConfiguration createFontConfiguration() {
        Set<String> installed = new HashSet<>(Arrays.asList(
                GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames()));
        Font[] fonts = Arrays.stream(FONT_NAMES)
                .filter(name -> installed.contains(name) || name.equals(Font.MONOSPACED))
                .map(name -> new Font(name, Font.PLAIN, FONT_SIZE))
                .toArray(Font[]::new);
        return SwingTerminalFontConfiguration.newInstance(fonts);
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
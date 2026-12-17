package gui;

import model.Position;
import java.io.IOException;

public interface GUI {
    enum ACTION { UP, DOWN, LEFT, RIGHT, HEAL, SELECT, QUIT, RESTART, NONE }

    /**
     * Translates the next key into a game action
     * @return The action corresponding to the key pressed.
     * @throws IOException For I/O errors.
     */
    ACTION getNextAction() throws IOException;
    /**
     * Draws a single character at the specified position.
     * @param position The position of the character.
     * @param c The character to draw.
     * @param color The foreground color of the character.
     */
    void drawCharacter(Position position, char c, String color);
    /**
     * Draws a text starting at the specified position.
     * @param position The position of the start of the text.
     * @param text The text to draw.
     * @param fgColor The foreground color of the text.
     * @param bgColor The background color of the text.
     */
    void drawText(Position position, String text, String fgColor, String bgColor);
    /**
     * Fills the arena starting in the top left corner.
     * @param width The width of the arena.
     * @param height The height of the arena.
     * @param color The background color.
     */
    void fillBackground(int width, int height, String color);
    /**
     * Clears the screen.
     */
    void clear();
    /**
     * Refreshes the screen, displaying everything drawn since the last refresh.
     * @throws IOException If an I/O error occurs.
     */
    void refresh() throws IOException;
    /**
     * Closes the screen.
     * @throws IOException If an I/O error occurs.
     */
    void close() throws IOException;
}
package viewer;

import gui.GUI;
import model.Element;

/**
 * Draws an element of the model using a GUI.
 * @param <T> The type of element this viewer draws.
 */
public interface ElementViewer<T extends Element> {
    /**
     * Draws the element.
     * @param element The element to draw.
     * @param gui The GUI to draw on.
     */
    void draw(T element, GUI gui);
}
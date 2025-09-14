package gamestates;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

/**
 * Interface for better working with game states
 */
public interface Statemethods {
    public void update();

    public void draw(Graphics graphics);

    /**
     * Change MouseOver parameter according to cursor position
     */
    public void mouseMoved(MouseEvent e);

    public void mouseClicked(MouseEvent e);

    /**
     * Change MousePressed parameter according to mouse pressing
     */
    public void mousePressed(MouseEvent e);

    /**
     * Start current button function if button was correctly pressed
     */
    public void mouseReleased(MouseEvent e);

    /**
     * Start some function according to Mouse dragging
     */
    public void mouseDragged(MouseEvent e);

    /**
     * Start some function according to KeyBoard pressing
     */
    public void keyPressed(KeyEvent e);

    /**
     * Start some function according to KeyBoard releasing
     */
    public void keyReleased(KeyEvent e);
}

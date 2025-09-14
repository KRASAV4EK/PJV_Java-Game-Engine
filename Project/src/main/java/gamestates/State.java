package gamestates;

import game.Game;
import ui.MenuButton;
import ui.SoundButton;

import java.awt.event.MouseEvent;

public class State {
    protected Game game;

    /**
     * Structure for states
     */
    public State(Game game) {
        this.game = game;
    }

    /**
     * Check if mouse is in the button hitbox
     *
     * @param mb current button
     * @return True if mouse in, else false
     */
    protected boolean isIn(MouseEvent e, MenuButton mb) {
        return mb.getBounds().contains(e.getX(), e.getY());
    }
    protected boolean isIn(MouseEvent e, SoundButton b) {
        return b.getBounds().contains(e.getX(), e.getY());
    }

    public Game getGame() {
        return game;
    }
}

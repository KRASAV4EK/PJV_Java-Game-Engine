package gamestates;

import game.Game;
import org.junit.jupiter.api.Test;
import ui.OptionsOverlay;

import static org.junit.jupiter.api.Assertions.assertNotEquals;


class MenuTest {
    Game game = new Game();
    Menu menu = new Menu(game);
    OptionsOverlay optionsOverlay = new OptionsOverlay(game);

    /**
     * Check if OptionsOverlay is not null
     */
    @Test
    void getOptionsOverlay() {
        optionsOverlay = menu.getOptionsOverlay();
        assertNotEquals(optionsOverlay, null);
    }
}
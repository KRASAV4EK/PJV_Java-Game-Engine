package game;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    Game game = new Game();

    /**
     * Check if Classes was initialized correctly
     */
    @Test
    void initClasses() {
        game.initClasses();
        assertNotEquals(game.getPlaying(), null);
        assertNotEquals(game.getMenu(), null);
    }
}
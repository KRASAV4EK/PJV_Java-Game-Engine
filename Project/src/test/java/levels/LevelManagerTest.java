package levels;

import game.Game;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LevelManagerTest {
    Game game = new Game();
    LevelManager levelManager = new LevelManager(game);

    /**
     * Check if Next Level was loaded correctly
     */
    @Test
    void loadNextLevel() {
        levelManager.loadNextLevel();
        assertNotEquals(null, levelManager.getCurrentLevel());
    }

    /**
     * Check if Current Level is not null
     */
    @Test
    void getCurrentLevel() {
        assertNotEquals(null, levelManager.getCurrentLevel());
    }

    /**
     * Check if Amount of Levels is not 0
     */
    @Test
    void getAmountOfLevels() {
        assertNotEquals(0, levelManager.getAmountOfLevels());
    }
}
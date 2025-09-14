package objects;

import game.Game;
import gamestates.Playing;
import levels.LevelManager;
import org.junit.jupiter.api.Test;
import utils.Constants;

import static org.junit.jupiter.api.Assertions.*;

class ObjectManagerTest {
    Game game = new Game();
    Playing playing = new Playing(game);
    ObjectManager objectManager = new ObjectManager(playing);

    /**
     * Check if Effect from Object was applied correctly
     */
    @Test
    void applyEffectToPlayer() {
        objectManager.applyEffectToPlayer(Constants.ObjectConstants.RED_POTION);
        assertTrue(playing.getPlayer().getHealthValue() > 0 && playing.getPlayer().getHealthValue() <= playing.getPlayer().getHealthMaxValue());
    }

    /**
     * Check that Objects was loaded correctly
     */
    @Test
    void loadObjects() {
        LevelManager levelManager = new LevelManager(game);
        objectManager.loadObjects(levelManager.getCurrentLevel());
        assertNotEquals(null, objectManager.getPotions());
        assertNotEquals(null, objectManager.getContainers());
        assertNotEquals(null, objectManager.getExit());
    }

    /**
     * Check that Objects was reset correctly
     */
    @Test
    void resetAllObjects() {
        objectManager.resetAllObjects();
        for (Potion potion : objectManager.getPotions())
            assertTrue(potion.active);

        for (GameContainer container : objectManager.getContainers())
            assertTrue(container.active);
    }
}
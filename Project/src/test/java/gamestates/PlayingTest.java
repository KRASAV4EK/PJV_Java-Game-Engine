package gamestates;

import entities.EnemyManager;
import entities.Player;
import game.Game;
import levels.LevelManager;
import objects.ObjectManager;
import org.junit.jupiter.api.Test;
import ui.GameOverOverlay;
import ui.InventoryOverlay;
import ui.LevelCompletedOverlay;
import ui.PauseOverlay;
import utils.Constants;

import static org.junit.jupiter.api.Assertions.*;
import static utils.Constants.PlayerConstants.SPRITE_HEIGHT;
import static utils.Constants.PlayerConstants.SPRITE_WIDTH;
import static utils.Constants.Tiles.GAME_SCALE;

class PlayingTest {
    Game game = new Game();
    Playing playing = new Playing(game);

    /**
     * Check if all Classes was created correctly
     */
    @Test
    void initClasses() {
        playing.initClasses();
        assertNotEquals(playing.getLevelManager(), null);
        assertNotEquals(playing.getEnemyManager(), null);
        assertNotEquals(playing.getObjectManager(), null);

        assertNotEquals(playing.getPlayer(), null);

        assertNotEquals(playing.getOptionsOverlay(), null);
        assertNotEquals(playing.getPauseOverlay(), null);
        assertNotEquals(playing.getGameOverOverlay(), null);
        assertNotEquals(playing.getLevelCompletedOverlay(), null);
        assertNotEquals(playing.getInventoryOverlay(), null);
    }

    /**
     * Check if Player booleans was reset to false
     */
    @Test
    void windowFocusLost() {
        playing.windowFocusLost();
        assertFalse(playing.getPlayer().isLeft());
        assertFalse(playing.getPlayer().isRight());
    }

    /**
     * Check if all Playing booleans and counters were reset correctly
     */
    @Test
    void resetAll() {
        playing.resetAll();
        assertFalse(playing.isGameOver());
        assertFalse(playing.isPaused());
        assertFalse(playing.isInInventory());
        assertFalse(playing.isLevelCompleted());
        assertFalse(playing.isPlayerDying());

        assertEquals(0, playing.getRedPotionValue());
        assertEquals(0, playing.getBluePotionValue());
    }

    /**
     * Check if counters were increased correctly
     */
    @Test
    void increasePotionValue() {
        playing.setRedPotionValue(10);
        playing.increasePotionValue(Constants.ObjectConstants.RED_POTION);
        assertEquals(11, playing.getRedPotionValue());

        playing.setBluePotionValue(10);
        playing.increasePotionValue(Constants.ObjectConstants.BLUE_POTION);
        assertEquals(1, playing.getBluePotionValue());
    }

    /**
     * Check if counters were decreased correctly
     */
    @Test
    void decreasePotionValue() {
        playing.setRedPotionValue(10);
        playing.decreasePotionValue(Constants.ObjectConstants.RED_POTION);
        assertEquals(9, playing.getRedPotionValue());

        playing.setRedPotionValue(0);
        playing.decreasePotionValue(Constants.ObjectConstants.RED_POTION);
        assertEquals(0, playing.getRedPotionValue());

        playing.setBluePotionValue(10);
        playing.decreasePotionValue(Constants.ObjectConstants.BLUE_POTION);
        assertEquals(9, playing.getBluePotionValue());

        playing.setBluePotionValue(0);
        playing.decreasePotionValue(Constants.ObjectConstants.BLUE_POTION);
        assertEquals(0, playing.getBluePotionValue());
    }
}
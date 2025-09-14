package entities;

import game.Game;
import gamestates.Playing;
import levels.LevelManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnemyManagerTest {
    Game game = new Game();
    Playing playing = new Playing(game);
    EnemyManager enemyManager = new EnemyManager(playing);
    LevelManager levelManager = new LevelManager(game);

    /**
     * Check if enemies was loaded successfully
     */
    @Test
    void loadEnemies() {
        levelManager.getCurrentLevel();
        enemyManager.loadEnemies(levelManager.getCurrentLevel());
        assertNotEquals(enemyManager.getCurLevel(), null);
    }

    /**
     * Check if enemies was reset successfully
     */
    @Test
    void resetAllEnemies() {
        enemyManager.loadEnemies(levelManager.getCurrentLevel());
        enemyManager.resetAllEnemies();
        for (Crab crab : enemyManager.getCurLevel().getCrabs())
            assertTrue(crab.isActive());
        for (Shark shark : enemyManager.getCurLevel().getSharks())
            assertTrue(shark.isActive());
    }
}
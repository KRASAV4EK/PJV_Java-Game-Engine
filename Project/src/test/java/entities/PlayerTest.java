package entities;

import game.Game;
import gamestates.Playing;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {
    private final Player player = new Player(0, 0, 32,32, new Playing(new Game()));

    /**
     * Check if Player health was changed correctly
     */
    @Test
    void changeHealth() {
        int prevHealth = player.healthValue;
        player.changeHealth(10);
        assertEquals( prevHealth + 10, player.healthValue);
    }

    /**
     * Check if Player booleans was set to false
     */
    @Test
    void resetDirBooleans() {
        player.resetDirBooleans();
        assertFalse(player.isLeft());
        assertFalse(player.isRight());
    }
}
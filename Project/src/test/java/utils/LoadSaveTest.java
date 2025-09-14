package utils;

import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.*;

class LoadSaveTest {

    /**
     * Check if image with sprites was loaded successfully
     */
    @Test
    void getSpriteAtlas() {
        BufferedImage atlas = LoadSave.GetSpriteAtlas(LoadSave.LEVEL_SPRITES);
        assertNotEquals(atlas, null);
    }

    /**
     * Check if all Levels was loaded successfully
     */
    @Test
    void getAllLevels() {
        BufferedImage[] levels = LoadSave.GetAllLevels();
        assertNotEquals(levels, null);
    }
}
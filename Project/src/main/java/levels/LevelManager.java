package levels;

import gamestates.Gamestate;
import game.Game;
import utils.LoadSave;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import static utils.Constants.Level.*;
import static utils.Constants.Tiles.GAME_TILES_IN_HEIGHT;
import static utils.Constants.Tiles.GAME_TILES_SIZE;
import static utils.Constants.Logs.*;

public class LevelManager {
    private Game game;
    private BufferedImage[] levelSprite;
    private ArrayList<Level> levels; // Array with levels
    private int lvlIndex; // Number of current level

    /**
     * Manage level settings
     */
    public LevelManager(Game game) {
        this.game = game;
        lvlIndex = game.getGameLogs().getLog(CURRENT_LEVEL);
        importOutsideSprites();
        levels = new ArrayList<>();
        buildAllLevels();
    }

    /**
     * Draw background using outside sprites and pixel map
     */
    public void draw(Graphics graphics, int lvlOffset) {
        for (int row = 0; row < GAME_TILES_IN_HEIGHT; row++)
            for (int col = 0; col < levels.get(lvlIndex).getLevelData()[0].length; col++) {
                int index = levels.get(lvlIndex).getSpriteIndex(col, row);
                graphics.drawImage(levelSprite[index], GAME_TILES_SIZE * col - lvlOffset, GAME_TILES_SIZE * row, GAME_TILES_SIZE, GAME_TILES_SIZE, null);
            }
    }

    /**
     * Create Array with all levels
     */
    private void buildAllLevels() {
        BufferedImage[] allLevels = LoadSave.GetAllLevels();
        for (BufferedImage img : allLevels)
            levels.add(new Level(img));
    }

    public void loadNextLevel() {
        lvlIndex++;
        if (lvlIndex >= levels.size()) { // Check if levels ended
            lvlIndex = 0;
            System.out.println("No more levels! game.Game Completed!");
            Gamestate.state = Gamestate.MENU;
        }
        setLogValue(CURRENT_LEVEL, lvlIndex);

        Level newLevel = levels.get(lvlIndex); // Load new Level according to Index of current level
        game.getPlaying().getEnemyManager().loadEnemies(newLevel);
        game.getPlaying().getPlayer().loadLvlData(newLevel.getLevelData());
        game.getPlaying().setMaxLvlOffset(newLevel.getLvlOffset());
        game.getPlaying().getObjectManager().loadObjects(newLevel);
    }

    /**
     * Import outside sprites as Sub Images
     */
    private void importOutsideSprites() {
        BufferedImage img = LoadSave.GetSpriteAtlas(LoadSave.LEVEL_SPRITES);
        levelSprite = new BufferedImage[SPRITE_AMOUNT];
        for (int row = 0; row < SPRITE_ROWS; row++)
            for (int col = 0; col < SPRITE_COLS; col++) {
                int index = row * SPRITE_COLS + col;
                levelSprite[index] = img.getSubimage(col * SPRITE_SIZE, row * SPRITE_SIZE, SPRITE_SIZE, SPRITE_SIZE);
            }
    }

    public Level getCurrentLevel() {
        return levels.get(lvlIndex);
    }

    public int getAmountOfLevels() {
        return levels.size();
    }

    /**
     * Increase log counter right in Info Class
     *
     * @param logType Type of action
     * @param value Value to set
     */
    public void setLogValue(int logType, int value) {
        game.getGameLogs().setLog(logType, value);
    }
}

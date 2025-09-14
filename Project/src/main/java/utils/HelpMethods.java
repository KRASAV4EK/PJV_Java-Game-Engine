package utils;

import java.awt.geom.Rectangle2D;

import static utils.Constants.Tiles.GAME_HEIGHT;
import static utils.Constants.Tiles.GAME_TILES_SIZE;

public class HelpMethods {
    /**
     * Check if entity can move through some sprite according to IsSolid value
     *
     * @param x       horizontal entity position
     * @param y       vertical entity position
     * @param width   entity width
     * @param height  entity height
     * @param lvlData 2D array representing level
     * @return boolean value according to entity position and 2D array lvlData
     */
    public static boolean CanMoveHere(float x, float y, float width, float height, int[][] lvlData) {
        if (!IsSolid(x, y, lvlData)) // top left corner
            if (!IsSolid(x + width, y + height, lvlData)) // down right corner
                if (!IsSolid(x + width, y, lvlData)) // down left corner
                    if (!IsSolid(x, y + height, lvlData)) // top right corner
                        return true;
        return false;
    }

    /**
     * Check if sprite is solid
     *
     * @param x       horizontal entity position
     * @param y       vertical entity position
     * @param lvlData 2D array representing level
     * @return boolean value according to entity position and 2D array lvlData
     */
    public static boolean IsSolid(float x, float y, int[][] lvlData) {
        int levelMaxWidth = lvlData[0].length * GAME_TILES_SIZE;
        // Check if entity is close to window edges
        if (x < 0 || x >= levelMaxWidth)
            return true;
        if (y < 0 || y >= GAME_HEIGHT)
            return true;

        // Create indexes of outside sprites on pixel map
        float xIndex = x / GAME_TILES_SIZE;
        float yIndex = y / GAME_TILES_SIZE;

        return IsTileSolid((int) xIndex, (int) yIndex, lvlData);
    }

    /**
     * Get value of current outside sprite, range check and check if sprite is solid
     *
     * @param xTile   x position
     * @param yTile   y position
     * @param lvlData pixel map
     * @return true if solid else false
     */
    public static boolean IsTileSolid(int xTile, int yTile, int[][] lvlData) {
        int value = lvlData[(int) yTile][(int) xTile];
        if (value >= 20 || value < 0 || value != 14)
            return true;
        return false;
    }

    /**
     * Calculate x coordinate when entity stay next to wall
     *
     * @param hitbox coordinates of entity hitbox
     * @param xSpeed horizontal moving speed
     * @return horizontal coordinates next to wall
     */
    public static float GetEntityXPosNextToWall(Rectangle2D.Float hitbox, float xSpeed) {
        int currentTile = (int) (hitbox.x / GAME_TILES_SIZE);
        if (xSpeed > 0) { // Right
            int tileXPos = currentTile * GAME_TILES_SIZE;
            int xOffset = (int) (GAME_TILES_SIZE - hitbox.width);
            return tileXPos + xOffset - 1;
        } else { // Left
            return currentTile * GAME_TILES_SIZE;
        }
    }

    /**
     * Calculate y coordinate when entity is next to roof or floor
     *
     * @param hitbox   coordinates of entity hitbox
     * @param airSpeed vertical moving speed
     * @return vertical coordinates next to floor or roof
     */
    public static float GetEntityYPosUnderRoofOrAboveFloor(Rectangle2D.Float hitbox, float airSpeed) {
        int currentTile = (int) (hitbox.y / GAME_TILES_SIZE);

        if (airSpeed > 0) { // Down
            int tileYPos = currentTile * GAME_TILES_SIZE;
            int yOffset = (int) (GAME_TILES_SIZE - hitbox.height);
            return tileYPos + yOffset - 1;
        } else { // Up
            return currentTile * GAME_TILES_SIZE;
        }
    }

    /**
     * Check pixels below bottom left and right
     * If under any bottom corner is floor then return true
     *
     * @param hitbox  coordinates of entity hitbox
     * @param lvlData 2D array representing level
     * @return boolean value according to entity position and 2D array lvlData
     */
    public static boolean IsEntityOnFloor(Rectangle2D.Float hitbox, int[][] lvlData) {
        if (!IsSolid(hitbox.x, hitbox.y + hitbox.height + 1, lvlData)) // down left
            if (!IsSolid(hitbox.x + hitbox.width, hitbox.y + hitbox.height + 1, lvlData)) // down right
                return false;

        return true;
    }

    /**
     * Check pixels below bottom left and right
     * If under any bottom corner is not floor then return false
     *
     * @param hitbox  coordinates of entity hitbox
     * @param lvlData 2D array representing level
     * @return boolean value according to entity position and 2D array lvlData
     */
    public static boolean IsFloor(Rectangle2D.Float hitbox, float xSpeed, int[][] lvlData) {
        return IsSolid(hitbox.x + xSpeed, hitbox.y + hitbox.height + 1, lvlData) && // left bottom
                IsSolid(hitbox.x + hitbox.width + xSpeed, hitbox.y + hitbox.height + 1, lvlData); // right bottom
    }

    /**
     * Check if are only non-solid tiles between two positions
     *
     * @param xStart x coordinate begin
     * @param xEnd x coordinate end
     * @param y y coordinate
     * @param lvlData level represented as 2D array
     */
    public static boolean IsAllTilesClear(int xStart, int xEnd, int y, int[][] lvlData) {
        for (int i = 0; i < xEnd - xStart; i++)
            if (IsTileSolid(xStart + i, y, lvlData))
                return false;
        return true;
    }

    /**
     * Check if are only solid tiles between two positions
     *
     * @param xStart x coordinate begin
     * @param xEnd x coordinate end
     * @param y y coordinate
     * @param lvlData level represented as 2D array
     */
    public static boolean IsAllTilesWalkable(int xStart, int xEnd, int y, int[][] lvlData) {
        if (IsAllTilesClear(xStart, xEnd, y, lvlData))
            for (int i = 0; i < xEnd - xStart; i++) {
                if (!IsTileSolid(xStart + i, y + 1, lvlData))
                    return false;
            }
        return true;
    }

    /**
     * Check if between two objects are not any walls and pits
     *
     * @param lvlData      pixel map
     * @param enemyBox  Hitbox of first object
     * @param playerBox Hitbox of second object
     * @param yTile        Y position on pixel map
     */
    public static boolean IsSightClear(int[][] lvlData, Rectangle2D.Float enemyBox, Rectangle2D.Float playerBox, int yTile) {
        int firstXTile = (int) (enemyBox.x / GAME_TILES_SIZE);

        int secondXTile;
        if (IsSolid(playerBox.x, playerBox.y + playerBox.height + 1, lvlData))
            secondXTile = (int) (playerBox.x / GAME_TILES_SIZE);
        else
            secondXTile = (int) ((playerBox.x + playerBox.width) / GAME_TILES_SIZE);

        if (firstXTile > secondXTile)
            return IsAllTilesWalkable(secondXTile, firstXTile, yTile, lvlData);
        else
            return IsAllTilesWalkable(firstXTile, secondXTile, yTile, lvlData);
    }
}
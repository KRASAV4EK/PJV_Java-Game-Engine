package objects;

import static utils.Constants.Tiles.GAME_SCALE;
public class Trap extends GameObject{
    /**
     * Class for traps like spike
     *
     * @param x x position
     * @param y y position
     * @param objType Type of created object
     */
    public Trap(int x, int y, int objType) {
        super(x, y, objType);

        initHitbox(32, 16);
        xDrawOffset = 0;
        yDrawOffset = (int)(GAME_SCALE * 16);
        hitbox.y += yDrawOffset;
    }
}
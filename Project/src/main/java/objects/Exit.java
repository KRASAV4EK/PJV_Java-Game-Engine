package objects;

import static utils.Constants.Tiles.GAME_SCALE;

public class Exit extends GameObject {
    /**
     * Class for traps like spike
     *
     * @param x       x position
     * @param y       y position
     * @param objType Type of created object
     */
    public Exit(int x, int y, int objType) {
        super(x, y, objType);
        initHitbox(32, 32);
        xDrawOffset = 0;
        yDrawOffset = 0;
        hitbox.y += yDrawOffset;
    }
}

package objects;

import java.awt.*;
import java.awt.geom.Rectangle2D;

import static utils.Constants.ANIM_SPEED;
import static utils.Constants.ObjectConstants.*;
import static utils.Constants.Tiles.GAME_SCALE;

public abstract class GameObject {
    protected int x, y, objType;
    protected Rectangle2D.Float hitbox;
    protected boolean doAnimation, active = true;
    protected int animTick, animIndex;
    protected int xDrawOffset, yDrawOffset;

    /**
     * Class for creating immovable objects
     *
     * @param x       x position
     * @param y       y position
     * @param objType Type of created object
     */
    public GameObject(int x, int y, int objType) {
        this.x = x;
        this.y = y;
        this.objType = objType;
    }

    /**
     * Update index of animation according to needed animation
     */
    protected void updateAnimationTick() {
        animTick++;
        if (animTick >= ANIM_SPEED) {
            animTick = 0;
            animIndex++;
            if (animIndex >= GetSpriteAmount(objType)) {
                animIndex = 0;
                if (objType == BARREL || objType == BOX) {
                    doAnimation = false;
                    active = false;
                }
            }
        }
    }

    /**
     * Reset object animation
     */
    public void reset() {
        animIndex = 0;
        animTick = 0;
        active = true;
        doAnimation = true;

        if (objType == BARREL || objType == BOX){
            doAnimation = false;
        }
    }

    protected void initHitbox(int width, int height) {
        hitbox = new Rectangle2D.Float(x, y, (int) (width * GAME_SCALE), (int) (height * GAME_SCALE));
    }

    public void drawHitbox(Graphics g, int xLvlOffset) {
        g.setColor(Color.RED);
        g.drawRect((int) hitbox.x - xLvlOffset, (int) hitbox.y, (int) hitbox.width, (int) hitbox.height);
    }

    public int getObjType() {
        return objType;
    }

    public Rectangle2D.Float getHitbox() {
        return hitbox;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setAnimation(boolean doAnimation) {
        this.doAnimation = doAnimation;
    }

    public int getxDrawOffset() {
        return xDrawOffset;
    }

    public int getyDrawOffset() {
        return yDrawOffset;
    }

    public int getAnimIndex() {
        return animIndex;
    }
}

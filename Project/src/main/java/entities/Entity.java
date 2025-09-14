package entities;

import java.awt.*;
import java.awt.geom.Rectangle2D;

import static utils.Constants.Directions.*;
import static utils.Constants.Tiles.GAME_SCALE;
import static utils.HelpMethods.CanMoveHere;

public abstract class Entity {

    protected float x, y;
    protected int width, height;

    // Animation
    protected int animTick, animIndex;
    protected boolean inAir;
    protected int state;

    // Hitboxes
    protected Rectangle2D.Float hitbox;
    protected Rectangle2D.Float attackBox;

    // Health
    protected int healthMaxValue = 100;
    protected int healthValue = healthMaxValue;

    // Speed
    protected float airSpeed;
    protected float walkSpeed;

    // Push Back
    protected int pushBackDir;
    protected float pushDrawOffset;
    protected int pushBackOffsetDir = UP;


    /**
     * Abstract class for all entities
     *
     * @param x      coordinate
     * @param y      coordinate
     * @param width  of entity sprite
     * @param height of entity sprite
     */
    public Entity(float x, float y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    /**
     * Draw entity hibox for better debugging
     */
    protected void drawHitbox(Graphics graphics, int xLvlOffset) {
        graphics.setColor(Color.RED);
        graphics.drawRect((int) hitbox.x - xLvlOffset, (int) hitbox.y, (int) hitbox.width, (int) hitbox.height);
    }

    /**
     * Draw entity attack hibox for better debugging
     */
    protected void drawAttackHitbox(Graphics graphics, int lvlOffset) {
        graphics.setColor(Color.RED);
        graphics.drawRect((int) attackBox.x - lvlOffset, (int) attackBox.y, (int) attackBox.width, (int) attackBox.height);
    }

    /**
     * Initialize hitbox as rectangle with width and height of sprite
     */
    protected void initHitbox(int width, int height) {
        hitbox = new Rectangle2D.Float(x, y, (int) (width * GAME_SCALE), (int) (height * GAME_SCALE));
    }

    public Rectangle2D.Float getHitbox() {
        return hitbox;
    }

    protected int getState() {
        return state;
    }

    protected int getAnimIndex() {
        return animIndex;
    }

    protected void pushBack(int pushBackDir, int[][] lvlData, float speedMulti) {
        float xSpeed = 0;
        if (pushBackDir == LEFT)
            xSpeed = -walkSpeed;
        else
            xSpeed = walkSpeed;

        if (CanMoveHere(hitbox.x + xSpeed * speedMulti, hitbox.y, hitbox.width, hitbox.height, lvlData))
            hitbox.x += xSpeed * speedMulti;
    }

    protected void updatePushBackDrawOffset() {
        float speed = 0.95f;
        float limit = -30f;

        if (pushBackOffsetDir == UP) {
            pushDrawOffset -= speed;
            if (pushDrawOffset <= limit)
                pushBackOffsetDir = DOWN;
        } else {
            pushDrawOffset += speed;
            if (pushDrawOffset >= 0)
                pushDrawOffset = 0;
        }
    }

    /**
     * Change Entity State to needed and get animTick and animIndex to zero
     */
    protected void newState(int state) {
        this.state = state;
        animIndex = 0;
        animTick = 0;
    }

    public int getHealthValue() {
        return healthValue;
    }

    public int getHealthMaxValue() {
        return healthMaxValue;
    }
}

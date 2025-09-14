package entities;

import gamestates.Playing;
import utils.LoadSave;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

import static utils.Constants.ANIM_SPEED;
import static utils.Constants.Directions.*;
import static utils.Constants.GRAVITY;
import static utils.Constants.PlayerConstants.*;
import static utils.Constants.Tiles.GAME_SCALE;
import static utils.HelpMethods.*;
import static utils.Constants.Logs.*;

public class Player extends Entity {
    // Animations
    private BufferedImage[][] animations;
    private int flipX = 0;
    private int flipW = 1;

    // Moving
    private boolean moving = false, attacking = false;
    private boolean left, right, jump;

    // Level data and sprite coordinates
    private Playing playing;
    private int[][] lvlData;

    // Gravity
    private float jumpSpeed = -2.25f * GAME_SCALE; // jump force
    private float fallSpeedAfterCollision = 0.5f * GAME_SCALE;

    // UI
    private BufferedImage statusBarImg;
    private int healthWidth = HEALTH_BAR_WIDTH;

    // Attack
    private boolean attackChecked;


    /**
     * @param x      coordinate
     * @param y      coordinate
     * @param width  of player sprite
     * @param height of player sprite
     */
    public Player(float x, float y, int width, int height, Playing playing) {
        super(x, y, width, height);
        this.playing = playing;
        this.state = IDLE;
        this.healthMaxValue = 100;
        this.healthValue = healthMaxValue / 2;
        this.walkSpeed = 1.0f * GAME_SCALE;
        loadAnimations();
        initHitbox(HITBOX_WIDTH, HITBOX_HEIGHT);
        initAttackBox();
    }

    /**
     * Initialize Player hitbox according to position
     */
    private void initAttackBox() {
        attackBox = new Rectangle2D.Float(hitbox.x, hitbox.y, (int) (35 * GAME_SCALE), (int) (20 * GAME_SCALE));
        resetAttackBox();
    }

    /**
     * Set Player Start position
     *
     * @param spawn Coordinates of Player spawn from pixel map
     */
    public void setSpawn(Point spawn) {
        this.x = spawn.x;
        this.y = spawn.y;
        hitbox.x = x;
        hitbox.y = y;
    }

    /**
     * Update player position and animation, and UI
     */
    public void update() {
        updateHealthBar();

        if (healthValue <= 0) { // Check if Player is dead
            if (state != DEAD) {
                increaseLogValue(PLAYER_DEATHS);
                state = DEAD;
                animTick = 0;
                animIndex = 0;
                playing.setPlayerDying(true);
            } else if (animIndex == GetSpriteAmount(DEAD) - 1 && animTick >= ANIM_SPEED - 1) {
                playing.setGameOver(true);
            } else
                updateAnimationTick();
            return;
        }

        updateAttackBox();

        if (state == HIT) {
            if (animIndex <= GetSpriteAmount(state) - 3)
                pushBack(pushBackDir, lvlData, 1.25f);
            updatePushBackDrawOffset();
        } else
            updatePos();

        if (moving) {
            checkPotionTouched();
            checkTrapTouched();
        }
        if (attacking)
            checkAttack();
        updateAnimationTick();
        setAnimation();
    }

    /**
     * Check if Player has attacked Enemy
     */
    private void checkAttack() {
        if (attackChecked || animIndex != 2)
            return;
        attackChecked = true;
        playing.checkEnemyHit(attackBox);
        playing.checkObjectHit(attackBox);
    }

    /**
     * Update position of Player attack hitbox according to player direction
     */
    private void updateAttackBox() {
        if (right && left) {
            if (flipW == 1) {
                setAttackBoxOnRightSide();
            } else {
                setAttackBoxOnLeftSide();
            }
        } else if (right) {
            setAttackBoxOnRightSide();
        } else if (left) {
            setAttackBoxOnLeftSide();
        }

        attackBox.y = hitbox.y + (GAME_SCALE * 8);
    }

    private void setAttackBoxOnRightSide() {
        attackBox.x = hitbox.x + hitbox.width - (int) (GAME_SCALE * 2);
    }

    private void setAttackBoxOnLeftSide() {
        attackBox.x = hitbox.x - hitbox.width - (int) (GAME_SCALE * 5);
    }

    /**
     * Update health value
     */
    public void updateHealthBar() {
        healthWidth = (int) ((healthValue / (float) healthMaxValue) * HEALTH_BAR_WIDTH);
    }

    /**
     * Redraw player and hitbox with given animation and coordinates
     * Here you can change player sprite size
     * Also you can turn on/off hitbox drawing
     */
    public void render(Graphics graphics, int lvlOffset) {
        graphics.drawImage(animations[state][animIndex], (int) (hitbox.x - X_DRAW_OFFSET) - lvlOffset + flipX, (int) (hitbox.y - Y_DRAW_OFFSET + (int) (pushDrawOffset)), width * flipW, height, null);

//        drawHitbox(graphics, lvlOffset);
//        drawAttackHitbox(graphics, lvlOffset);

        drawUI(graphics);
    }

    /**
     * Draw Health and Power Bars
     */
    private void drawUI(Graphics graphics) {
        graphics.drawImage(statusBarImg, STATUS_BAR_X, STATUS_BAR_Y, STATUS_BAR_WIDTH, STATUS_BAR_HEIGHT, null);
        graphics.setColor(Color.RED);
        graphics.fillRect(HEALTH_BAR_X_START + STATUS_BAR_X, HEALTH_BAR_Y_START + STATUS_BAR_Y, healthWidth, HEALTH_BAR_HEIGHT);
    }

    /**
     * Set player animation according to keyboard and mouse inputs
     */
    public void setAnimation() {
        int startAnim = state;

        if (state == HIT)
            return;

        if (moving)
            state = RUNNING;
        else
            state = IDLE;

        if (inAir) {
            if (airSpeed < 0)
                state = JUMP;
            else
                state = FALLING;
        }

        if (attacking) {
            state = ATTACK;
            if (startAnim != ATTACK) {
                animIndex = 1;
                animTick = 0;
                return;
            }
        }

        if (startAnim != state) {
            animIndex = 0;
            animTick = 0;
        }
    }

    /**
     * Update index of animation according to needed animation
     */
    private void updateAnimationTick() {
        animTick++;
        if (animTick >= ANIM_SPEED) {
            animTick = 0;
            animIndex++;
            if (animIndex >= GetSpriteAmount(state)) {
                animIndex = 0;
                attacking = false;
                attackChecked = false;
                if (state == HIT) {
                    newState(IDLE);
                    airSpeed = 0;
                    if (!IsFloor(hitbox, 0, lvlData))
                        inAir = true;
                }
            }
        }
    }

    /**
     * Update player position according to keyboard inputs
     * Check if movement can be done according to hitbox position
     */
    public void updatePos() {
        moving = false;
        if (jump)
            jump();
        if ((!left && !right && !inAir) || (left && right && !inAir))
            return;

        float xSpeed = 0;

        if (left) {
            xSpeed -= walkSpeed;
            flipX = width;
            flipW = -1;
        }
        if (right) {
            xSpeed += walkSpeed;
            flipX = 0;
            flipW = 1;
        }

        // Update inAir variable based on floor boolean
        if (!inAir)
            if (!IsEntityOnFloor(hitbox, lvlData))
                inAir = true;

        // Update player position according to hitbox collisions while player is soaring
        if (inAir) {
            if (CanMoveHere(hitbox.x, hitbox.y + airSpeed, hitbox.width, hitbox.height, lvlData)) {
                hitbox.y += airSpeed;
                airSpeed += GRAVITY;
                updateXPos(xSpeed);
            } else {
                hitbox.y = GetEntityYPosUnderRoofOrAboveFloor(hitbox, airSpeed);
                if (airSpeed > 0) { // reset variables after falling
                    airSpeed = 0;
                    inAir = false;
                } else { // reset variables after touching roof
                    airSpeed = fallSpeedAfterCollision;
                    updateXPos(xSpeed);
                }
            }
        } else {
            updateXPos(xSpeed);
        }
        moving = true;
    }

    private void jump() {
        if (inAir) // player can't jump in the air!!!
            return;
        inAir = true;
        airSpeed = jumpSpeed;
    }

    /**
     * Check if Player can move further
     *
     * @param xSpeed Player speed
     */
    private void updateXPos(float xSpeed) {
        if (CanMoveHere(hitbox.x + xSpeed, hitbox.y, hitbox.width, hitbox.height, lvlData)) {
            hitbox.x += xSpeed;
        }
    }

    /**
     * Change Player health according to damage value
     *
     * @param value damage
     */
    public void changeHealth(int value) {
        if (value < 0) {
            if (state == HIT)
                return;
            else
                newState(HIT);
        }
        healthValue += value;
        healthValue = Math.max(Math.min(healthValue, healthMaxValue), 0);
    }

    public void changeHealth(int value, Enemy e) {
        if (state == HIT)
            return;
        changeHealth(value);
        pushBackOffsetDir = UP;
        pushDrawOffset = 0;

        if (e.getHitbox().x < hitbox.x)
            pushBackDir = RIGHT;
        else
            pushBackDir = LEFT;
    }

    /**
     * Load player animation sprites as Sub Images
     */
    private void loadAnimations() {
        BufferedImage img = LoadSave.GetSpriteAtlas(LoadSave.PLAYER_SPRITES);

        animations = new BufferedImage[AMOUNT_OF_SPRITE_ROWS][MAX_AMOUNT_OF_SPRITES_IN_ROWS];

        for (int y = 0; y < animations.length; y++)
            for (int x = 0; x < animations[y].length; x++)
                animations[y][x] = img.getSubimage(x * SPRITE_WIDTH, y * SPRITE_HEIGHT, SPRITE_WIDTH, SPRITE_HEIGHT);

        statusBarImg = LoadSave.GetSpriteAtlas(LoadSave.STATUS_BAR);
    }

    /**
     * Load current level data as 2D array
     *
     * @param lvlData Level represented as 2D array
     */
    public void loadLvlData(int[][] lvlData) {
        this.lvlData = lvlData;
        if (!IsEntityOnFloor(hitbox, lvlData)) // check if player spawned in the air
            inAir = true;
    }

    /**
     * Reset all boolean directions to false
     */
    public void resetDirBooleans() {
        left = false;
        right = false;
    }

    public void setLeft(boolean left) {
        this.left = left;
    }

    public void setRight(boolean right) {
        this.right = right;
    }

    public void setAttacking(boolean attacking) {
        this.attacking = attacking;
    }

    public void setJump(boolean jump) {
        this.jump = jump;
    }

    /**
     * Reset Player position and booleans
     */
    public void resetAll() {
        resetDirBooleans();
        airSpeed = 0;
        attacking = false;
        inAir = false;
        moving = false;
        jump = false;
        state = IDLE;
        healthValue = healthMaxValue / 2;

        hitbox.x = x;
        hitbox.y = y;
        resetAttackBox();

        if (!IsEntityOnFloor(hitbox, lvlData))
            inAir = true;
    }

    /**
     * Reset AttackBox position according to Player position
     */
    private void resetAttackBox() {
        if (flipW == 1)
            setAttackBoxOnRightSide();
        else
            setAttackBoxOnLeftSide();
    }

    /**
     * Set game over if player was killed
     */
    public void setDead() {
        healthValue = 0;
    }

    private void checkTrapTouched() {
        playing.checkTrapTouched();
    }

    private void checkPotionTouched() {
        playing.checkPotionTouched(hitbox);
    }

    public boolean isLeft() {
        return left;
    }

    public boolean isRight() {
        return right;
    }

    /**
     * Increase log counter right in Info Class
     *
     * @param logType Type of action
     */
    public void increaseLogValue(int logType) {
        playing.getGameInfo().increaseLog(logType);
    }
}

package entities;

import gamestates.Playing;

import java.awt.geom.Rectangle2D;

import static utils.Constants.ANIM_SPEED;
import static utils.Constants.Directions.*;
import static utils.Constants.EnemyConstants.*;
import static utils.Constants.GRAVITY;
import static utils.Constants.Tiles.GAME_SCALE;
import static utils.Constants.Tiles.GAME_TILES_SIZE;
import static utils.HelpMethods.*;

public abstract class Enemy extends Entity {
    // Display
    protected int enemyType;
    protected int attackBoxOffsetX;

    // Movement
    protected boolean firstUpdate = true;
    protected int walkDir = LEFT;
    protected int tileY; // Y coordinate of the Enemy

    // Health
    protected boolean active = true;
    protected boolean dying;

    // Attack
    protected boolean attackChecked;

    /**
     * Abstract class for all enemies
     *
     * @param x      coordinate
     * @param y      coordinate
     * @param width  of enemy sprite
     * @param height of enemy sprite
     */
    public Enemy(float x, float y, int width, int height, int enemyType) {
        super(x, y, width, height);
        this.enemyType = enemyType;
        this.walkSpeed = 0.4f * GAME_SCALE;

        healthMaxValue = GetMaxHealth(enemyType);
        healthValue = healthMaxValue;
    }

    /**
     * Check if Enemy has spawned in the air
     *
     * @param lvlData Level represented as 2D array
     */
    protected void firstUpdateCheck(int[][] lvlData) {
        if (!IsEntityOnFloor(hitbox, lvlData))
            inAir = true;
        firstUpdate = false;
    }

    /**
     * Get Enemy to the floor
     *
     * @param lvlData Level represented as 2D array
     * @param playing Playing scene
     */
    protected void inAirChecks(int[][] lvlData, Playing playing) {
        if (state != HIT && state != DEAD) {
            updateInAir(lvlData);
            playing.getObjectManager().checkTrapTouched(this);
        }
    }

    /**
     * Get Enemy to the floor and get his position
     *
     * @param lvlData Level represented as 2D array
     */
    protected void updateInAir(int[][] lvlData) {
        if (CanMoveHere(hitbox.x, hitbox.y + airSpeed, hitbox.width, hitbox.height, lvlData)) {
            hitbox.y += airSpeed;
            airSpeed += GRAVITY;
        } else {
            inAir = false;
            hitbox.y = GetEntityYPosUnderRoofOrAboveFloor(hitbox, airSpeed);
            tileY = (int) (hitbox.y / GAME_TILES_SIZE);
        }
    }

    /**
     * Start patrolling territory
     *
     * @param lvlData Level represented as 2D array
     */
    protected void move(int[][] lvlData) {
        float xSpeed = 0;

        if (walkDir == LEFT)
            xSpeed = -walkSpeed;
        else
            xSpeed = walkSpeed;

        // Check if enemy can walk further
        if (CanMoveHere(hitbox.x + xSpeed, hitbox.y, hitbox.width, hitbox.height, lvlData))
            if (IsFloor(hitbox, xSpeed, lvlData)) {
                hitbox.x += xSpeed;
                return;
            }
        changeWalkDir(); // Change direction only if Enemy can't move further
    }

    /**
     * Change Enemy walking direction according to Player position
     *
     * @param player Player class
     */
    protected void turnTowardsPlayer(Player player) {
        if (player.hitbox.x > hitbox.x)
            walkDir = RIGHT;
        else
            walkDir = LEFT;
    }

    /**
     * Check if Enemy can see the Player
     *
     * @param lvlData Level represented as 2D array
     * @param player  Player class
     */
    protected boolean canSeePlayer(int[][] lvlData, Player player) {
        int playerTileY = (int) (player.getHitbox().y / GAME_TILES_SIZE);
        if (playerTileY == tileY)
            if (isPlayerInRange(player))
                if (IsSightClear(lvlData, hitbox, player.hitbox, tileY))
                    return true;
        return false;
    }

    /**
     * Get Enemy hurt or dead after Player attack
     *
     * @param amount Damage
     */
    public void hurt(int amount) {
        healthValue -= amount;
        if (healthValue <= 0) {
            dying = true;
            newState(DEAD);
        } else {
            newState(HIT);
            if (walkDir == LEFT)
                pushBackDir = RIGHT;
            else
                pushBackDir = LEFT;
            pushBackOffsetDir = UP;
            pushDrawOffset = 0;
        }
    }

    /**
     * Check if distance between Player and Enemy is low that Enemy can see Player
     *
     * @param player Player class
     * @return true if see else false
     */
    protected boolean isPlayerInRange(Player player) {
        int absValue = (int) Math.abs(player.hitbox.x - hitbox.x); // Get distance between Player and Enemy
        return absValue <= SEE_DISTANCE;
    }

    /**
     * Check if distance between Player and Enemy is low that Enemy can attack Player
     *
     * @param player Player class
     * @return true if Enemy can attack else false
     */
    protected boolean isPlayerCloseForAttack(Player player) {
        int absValue = (int) Math.abs(player.hitbox.x - hitbox.x); // Get distance between Player and Enemy
        return absValue <= ATTACK_DISTANCE;
    }

    /**
     * Update index of animation according to needed animation
     */
    protected void updateAnimTick() {
        animTick++;
        if (animTick >= ANIM_SPEED) {
            animTick = 0;
            animIndex++;
            if (animIndex >= GetSpriteAmount(enemyType, state)) {
                animIndex = 0;
                switch (state) {
                    case ATTACK, HIT -> state = IDLE;
                    case DEAD -> active = false;
                }
            }
        }
    }

    /**
     * Check if Enemy has attacked Player
     *
     * @param attackBox Enemy attcak hitbox
     * @param player    Player class
     */
    protected void checkPlayerHit(Rectangle2D.Float attackBox, Player player) {
        if (attackBox.intersects(player.getHitbox())) {
            player.changeHealth(-GetEnemyDmg(enemyType), this);
        }
        attackChecked = true;
    }

    /**
     * Turn around Enemy
     */
    protected void changeWalkDir() {
        if (walkDir == LEFT)
            walkDir = RIGHT;
        else
            walkDir = LEFT;
    }

    public boolean isActive() {
        return active;
    }

    /**
     * Reset Enemy position and booleans
     */
    public void resetEnemy() {
        dying = false;
        hitbox.x = x;
        hitbox.y = y;
        firstUpdate = true;
        healthValue = healthMaxValue;
        newState(IDLE);
        active = true;
        airSpeed = 0;

        pushDrawOffset = 0;
    }

    protected void setDying(boolean dying) {
        this.dying = dying;
    }

    /**
     *
     * @param w attackBox width
     * @param h attackBox height
     * @param attackBoxOffsetX Level offset
     */
    protected void initAttackBox(int w, int h, int attackBoxOffsetX) {
        attackBox = new Rectangle2D.Float(x, y, (int) (w * GAME_SCALE), (int) (h * GAME_SCALE));
        this.attackBoxOffsetX = (int) (GAME_SCALE * attackBoxOffsetX);
    }

    /**
     * Change flag according to walking direction
     */
    protected int flipX() {
        if (walkDir == RIGHT)
            return width;
        else
            return 0;
    }

    /**
     * Change flag according to walking direction
     */
    protected int flipW() {
        if (walkDir == RIGHT)
            return -1;
        else
            return 1;
    }
}

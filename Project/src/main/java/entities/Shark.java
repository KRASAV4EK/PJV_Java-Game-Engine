package entities;

import gamestates.Playing;
import utils.HelpMethods;

import java.awt.*;
import java.awt.geom.Rectangle2D;

import static utils.Constants.Directions.RIGHT;
import static utils.Constants.EnemyConstants.*;
import static utils.Constants.Tiles.GAME_SCALE;

public class Shark extends Enemy {
    /**
     * Enemy class for crab
     *
     * @param x coordinate
     * @param y coordinate
     */
    public Shark(float x, float y) {
        super(x, y, SHARK_WIDTH, SHARK_HEIGHT, SHARK);
        initHitbox(18, 22);
        initAttackBox(20, 20, 20);
    }

    /**
     * Update enemy position and animation
     */
    public void update(int[][] lvlData, Playing playing) {
        updateBehavior(lvlData, playing);
        updateAnimTick();
        updateAttackBox();
    }

    /**
     * Update AttackBox according to position
     */
    private void updateAttackBox() {
        if (walkDir == RIGHT)
            attackBox.x = hitbox.x + hitbox.width;
        else
            attackBox.x = hitbox.x - hitbox.width;

        attackBox.y = hitbox.y;
    }

    /**
     * Check if enemy spawned in Air, get it to the floor and start patrolling
     *
     * @param lvlData pixel map
     */
    private void updateBehavior(int[][] lvlData, Playing playing) {
        if (firstUpdate)
            firstUpdateCheck(lvlData);

        if (!HelpMethods.IsEntityOnFloor(hitbox, lvlData))
            inAir = true;

        if (inAir) // Get enemy closer to the floor
            inAirChecks(lvlData, playing);
        else { // Patrol territory
            switch (state) {
                case IDLE:
                    newState(RUNNING);
                    break;
                case RUNNING:
                    if (canSeePlayer(lvlData, playing.getPlayer())) { // Turn towards Player if sees
                        turnTowardsPlayer(playing.getPlayer());
                        if (isPlayerCloseForAttack(playing.getPlayer())) // Attack Player if is near him
                            newState(ATTACK);
                    }
                    move(lvlData);
                    break;
                case ATTACK:
                    if (animIndex == 0)
                        attackChecked = false;

                    if (animIndex == 3 && !attackChecked)
                        checkPlayerHit(attackBox, playing.getPlayer());
                    break;
                case HIT:
                    if (animIndex <= GetSpriteAmount(enemyType, state) - 2)
                        pushBack(pushBackDir, lvlData, 2f);
                    updatePushBackDrawOffset();
                    break;
            }
        }
    }

    public void drawAttackBox(Graphics graphics, int lvlOffset) {
        graphics.setColor(Color.RED);
        graphics.drawRect((int) (attackBox.x - lvlOffset), (int) attackBox.y, (int) attackBox.width, (int) attackBox.height);

    }
}

package entities;

import gamestates.Playing;
import game.Game;
import utils.HelpMethods;

import java.awt.*;
import java.awt.geom.Rectangle2D;

import static utils.Constants.EnemyConstants.*;

public class Crab extends Enemy {
    /**
     * Enemy class for crab
     *
     * @param x coordinate
     * @param y coordinate
     */
    public Crab(float x, float y) {
        super(x, y, CRAB_WIDTH, CRAB_HEIGHT, CRAB);
        initHitbox(22 ,19);
        initAttackBox(82, 19, 30);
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
        attackBox.x = hitbox.x - attackBoxOffsetX;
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

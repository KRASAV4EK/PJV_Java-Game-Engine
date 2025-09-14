package objects;

import entities.Enemy;
import entities.Player;
import gamestates.Playing;
import levels.Level;
import utils.LoadSave;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import static utils.Constants.ObjectConstants.*;
import static utils.Constants.Logs.*;

public class ObjectManager {
    private Playing playing;
    private BufferedImage trapImage, exitImage;
    private BufferedImage[][] potionImages, containerImages; // Object sprites
    private ArrayList<Potion> potions;
    private ArrayList<GameContainer> containers;
    private ArrayList<Trap> traps;
    private Exit exit;

    /**
     * Manage object settings
     */
    public ObjectManager(Playing playing) {
        this.playing = playing;
        loadImages();
    }

    /**
     * Check if Player has touched trap
     *
     * @param player Player class
     */
    public void checkTrapTouched(Player player) {
        for (Trap trap : traps)
            if (trap.getHitbox().intersects(player.getHitbox()))
                player.setDead();
    }

    /**
     * Check if Enemy has touched trap
     *
     * @param e Enemy class
     */
    public void checkTrapTouched(Enemy e) {
        for (Trap trap : traps)
            if (trap.getHitbox().intersects(e.getHitbox()))
                e.hurt(200);
    }

    /**
     * Check if Player can complete level
     *
     * @param player Player class
     */
    public boolean checkExitTouched(Player player) {
        return exit.getHitbox().intersects(player.getHitbox());
    }

    /**
     * Check if Player has touched usable object
     *
     * @param hitbox Player hitbox
     */
    public void checkObjectTouched(Rectangle2D.Float hitbox) {
        for (Potion potion : potions)
            if (potion.isActive()) { // Check if Object is collectable
                if (hitbox.intersects(potion.getHitbox())) { // Check if Player is near Object
                    potion.setActive(false);
                    playing.increasePotionValue(potion.getObjType());

                    // Logs
                    if (potion.getObjType() == RED_POTION)
                        increaseLogValue(COLLECTED_RED_POTIONS);
                    else
                        increaseLogValue(COLLECTED_BLUE_POTIONS);
                }
            }
    }

    /**
     * Apply potion effect to Player according to Potion type
     *
     * @param potionType Potion type
     */
    public void applyEffectToPlayer(int potionType) {
        if (potionType == RED_POTION) {
            playing.getPlayer().changeHealth(RED_POTION_VALUE);
            playing.getPlayer().updateHealthBar();
            increaseLogValue(USED_RED_POTIONS);
        }
    }

    /**
     * Check if Player has hit Container
     *
     * @param attackHitbox Player attackHitbox
     */
    public void checkObjectHit(Rectangle2D.Float attackHitbox) {
        for (GameContainer container : containers)
            if (container.isActive() && !container.doAnimation) { // Check if object is active and wasn't broken
                if (container.getHitbox().intersects(attackHitbox)) { // Check if Player Attack hitbox have Object
                    container.setAnimation(true);
                    int type = BLUE_POTION;
                    if (container.getObjType() == BARREL)
                        type = RED_POTION;
                    potions.add(new Potion((int) (container.getHitbox().x + container.getHitbox().width / 2), (int) (container.getHitbox().y - container.getHitbox().height / 2), type));
                    return;
                }
            }
    }

    /**
     * Load immovable objects
     *
     * @param newLevel Next Level Class
     */
    public void loadObjects(Level newLevel) {
        potions = new ArrayList<>(newLevel.getPotions());
        containers = new ArrayList<>(newLevel.getContainers());
        traps = newLevel.getTraps();
        exit = newLevel.getExit();
    }

    /**
     * Load Object sprites as 2D arrays
     */
    private void loadImages() {
        // Get potion sprites as 2D array
        BufferedImage potionSprite = LoadSave.GetSpriteAtlas(LoadSave.POTIONS_SPRITES);
        potionImages = new BufferedImage[2][7];

        for (int row = 0; row < potionImages.length; row++)
            for (int col = 0; col < potionImages[row].length; col++)
                potionImages[row][col] = potionSprite.getSubimage(12 * col, 16 * row, 12, 16);

        // Get containers sprites as 2D array
        BufferedImage containerSprite = LoadSave.GetSpriteAtlas(LoadSave.CONTAINERS_SPRITES);
        containerImages = new BufferedImage[2][8];

        for (int row = 0; row < containerImages.length; row++)
            for (int col = 0; col < containerImages[row].length; col++)
                containerImages[row][col] = containerSprite.getSubimage(40 * col, 30 * row, 40, 30);

        // Get trap and exit sprite
        trapImage = LoadSave.GetSpriteAtlas(LoadSave.TRAP_SPRITE);
        exitImage = LoadSave.GetSpriteAtlas(LoadSave.EXIT_SPRITE);
    }

    /**
     * Update Object only if it is active
     */
    public void update() {
        for (Potion potion : potions)
            if (potion.isActive())
                potion.update();

        for (GameContainer container : containers)
            if (container.isActive())
                container.update();
    }

    /**
     * Redraw Objects sprites
     *
     * @param xLvlOffset Level offset for correct drawing
     */
    public void draw(Graphics graphics, int xLvlOffset) {
        drawPotions(graphics, xLvlOffset);
        drawContainers(graphics, xLvlOffset);
        drawTraps(graphics, xLvlOffset);
        drawExit(graphics, xLvlOffset);
    }

    /**
     * @param xLvlOffset Level offset for correct drawing
     */
    private void drawExit(Graphics graphics, int xLvlOffset) {
        graphics.drawImage(exitImage, (int) (exit.getHitbox().x - xLvlOffset), (int) (exit.getHitbox().y - exit.getyDrawOffset()), TRAP_WIDTH, TRAP_HEIGHT, null);
    }

    /**
     * @param xLvlOffset Level offset for correct drawing
     */
    private void drawTraps(Graphics graphics, int xLvlOffset) {
        for (Trap trap : traps)
            graphics.drawImage(trapImage, (int) (trap.getHitbox().x - xLvlOffset), (int) (trap.getHitbox().y - trap.getyDrawOffset()), TRAP_WIDTH, TRAP_HEIGHT, null);
    }

    /**
     * Redraw container animation
     *
     * @param xLvlOffset Level offset for correct drawing
     */
    private void drawContainers(Graphics graphics, int xLvlOffset) {
        for (GameContainer container : containers)
            if (container.isActive()) {
                int type = 0; // Specify object sprite line
                if (container.getObjType() == BARREL)
                    type = 1;
                graphics.drawImage(containerImages[type][container.getAnimIndex()], (int) (container.getHitbox().x - container.getxDrawOffset() - xLvlOffset), (int) (container.getHitbox().y - container.getyDrawOffset()), CONTAINER_WIDTH,
                        CONTAINER_HEIGHT, null);
            }
    }

    /**
     * Redraw potion animation
     *
     * @param xLvlOffset Level offset for correct drawing
     */
    private void drawPotions(Graphics graphics, int xLvlOffset) {
        for (Potion potion : potions)
            if (potion.isActive()) {
                int type = 0; // Specify object sprite line
                if (potion.getObjType() == RED_POTION)
                    type = 1;
                graphics.drawImage(potionImages[type][potion.getAnimIndex()], (int) (potion.getHitbox().x - potion.getxDrawOffset() - xLvlOffset), (int) (potion.getHitbox().y - potion.getyDrawOffset()), POTION_WIDTH, POTION_HEIGHT,
                        null);
            }
    }

    public void resetAllObjects() {
        loadObjects(playing.getLevelManager().getCurrentLevel());

        for (Potion potion : potions)
            potion.reset();

        for (GameContainer container : containers)
            container.reset();
    }

    public ArrayList<Potion> getPotions() {
        return potions;
    }

    public ArrayList<GameContainer> getContainers() {
        return containers;
    }

    public Exit getExit() {
        return exit;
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

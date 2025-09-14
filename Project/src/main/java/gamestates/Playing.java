package gamestates;

import entities.EnemyManager;
import entities.Player;
import levels.LevelManager;
import game.Game;
import objects.ObjectManager;
import ui.*;
import utils.LoadSave;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

import static utils.Constants.PlayerConstants.SPRITE_HEIGHT;
import static utils.Constants.PlayerConstants.SPRITE_WIDTH;
import static utils.Constants.Tiles.*;
import static utils.Constants.ObjectConstants.RED_POTION;

public class Playing extends State implements Statemethods {
    BufferedImage text; // Instructions
    private Player player;
    private boolean playerDying; // Flag for Player dying detection
    private LevelManager levelManager;
    private EnemyManager enemyManager;
    private ObjectManager objectManager;
    private Info gameInfo;

    // Camera
    private int xLvlOffset; // Amount of tiles to draw bigger level
    private int leftBorder = (int) (0.2 * GAME_WIDTH); // If player position will be lower than camera goes left
    private int rightBorder = (int) (0.8 * GAME_WIDTH); // If player position will be higher than camera goes right
    private int maxLvlOffset; // Maximum amount of pixels to work with for only level displayed

    // Pause
    private boolean paused = false; // Pause flag
    private PauseOverlay pauseOverlay;

    // Options
    private boolean options = false; // Options flag
    private OptionsOverlay optionsOverlay;

    // Level Completed
    private LevelCompletedOverlay levelCompletedOverlay;
    private boolean levelCompleted = false;

    // game.Game Over
    private GameOverOverlay gameOverOverlay;
    private boolean gameOver;

    // Inventory
    private InventoryOverlay inventoryOverlay;
    private boolean inInventory;
    private int redPotionValue = 0, bluePotionValue = 0;

    /**
     * Window with playing scene
     */
    public Playing(Game game) {
        super(game);
        initClasses();
        calcLvlOffset();
        loadStartLevel();
    }

    public void loadNextLevel() {
        levelManager.loadNextLevel();
        player.setSpawn(levelManager.getCurrentLevel().getPlayerSpawn()); // Spawn position
        resetAll();
    }

    /**
     * Load First Level
     */
    private void loadStartLevel() {
        enemyManager.loadEnemies(levelManager.getCurrentLevel());
        objectManager.loadObjects(levelManager.getCurrentLevel());
    }

    private void calcLvlOffset() {
        maxLvlOffset = levelManager.getCurrentLevel().getLvlOffset();
    }

    /**
     * Initialize levelManager, overlays and player classes
     */
    public void initClasses() {
        text = LoadSave.GetSpriteAtlas(LoadSave.INSTRUCTION_TEXT);
        // Logs
        gameInfo = game.getGameLogs();

        // Managers
        levelManager = new LevelManager(game);
        enemyManager = new EnemyManager(this);
        objectManager = new ObjectManager(this);

        // Player
        player = new Player(250 * GAME_SCALE, 100 * GAME_SCALE, (int) (SPRITE_WIDTH * GAME_SCALE), (int) (SPRITE_HEIGHT * GAME_SCALE), this);
        player.loadLvlData(levelManager.getCurrentLevel().getLevelData());
        player.setSpawn(levelManager.getCurrentLevel().getPlayerSpawn());

        // Overlays
        optionsOverlay = game.getMenu().getOptionsOverlay();
        pauseOverlay = new PauseOverlay(this);
        gameOverOverlay = new GameOverOverlay(this);
        levelCompletedOverlay = new LevelCompletedOverlay(this);
        inventoryOverlay = new InventoryOverlay(this);
    }

    /**
     * Update player position and background
     */
    @Override
    public void update() {
        if (!gameOver) {
            if (paused) {
                if (options) {
                    optionsOverlay.update();
                } else {
                    pauseOverlay.update();
                    player.resetDirBooleans();
                }
            } else if (inInventory) {
                inventoryOverlay.update();
            } else if (levelCompleted) {
                levelCompletedOverlay.update();
            } else if (playerDying) {
                player.update();
            } else {
                objectManager.update();
                player.update();
                enemyManager.update(levelManager.getCurrentLevel().getLevelData());
                checkCloseToBorder();
            }
        } else {
            gameOverOverlay.update();
        }
    }

    /**
     * Redraw playing scene
     */
    @Override
    public void draw(Graphics graphics) {
        graphics.setColor(new Color(168, 196, 255));
        graphics.fillRect(0, 0, GAME_WIDTH, GAME_HEIGHT);
        levelManager.draw(graphics, xLvlOffset);
        objectManager.draw(graphics, xLvlOffset);
        player.render(graphics, xLvlOffset);
        enemyManager.draw(graphics, xLvlOffset);
        drawInstructions(graphics);

        if (options)
            optionsOverlay.draw(graphics);
        else if (paused)
            pauseOverlay.draw(graphics);
        else if (inInventory)
            inventoryOverlay.draw(graphics);
        else if (gameOver)
            gameOverOverlay.draw(graphics);
        else if (levelCompleted)
            levelCompletedOverlay.draw(graphics);
        else
            drawInstructions(graphics);
    }

    /**
     * Print KeyBoard instructions for user
     */
    private void drawInstructions(Graphics graphics) {
        graphics.drawImage(text, (int) (30 * GAME_SCALE), (int) (350 * GAME_SCALE), (int) (text.getWidth() * GAME_SCALE), (int) (text.getHeight() * GAME_SCALE), null);
    }

    /**
     * Check if Player is close to Playing window border, if that then change lvlOffset according to Player position and side
     */
    private void checkCloseToBorder() {
        int playerX = (int) player.getHitbox().x; // Get Player position coordinates
        int diff = playerX - xLvlOffset; // Difference between Player position and borders

        // If Difference is bigger than right border then increase lvlOffset, if it's smaller then lower lvlOffset
        if (diff > rightBorder)
            xLvlOffset += diff - rightBorder;
        else if (diff < leftBorder)
            xLvlOffset += diff - leftBorder;

        if (xLvlOffset > maxLvlOffset)
            xLvlOffset = maxLvlOffset;
        else if (xLvlOffset < 0)
            xLvlOffset = 0;
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        if (!gameOver) {
            if (options)
                optionsOverlay.mouseMoved(e);
            else if (paused)
                pauseOverlay.mouseMoved(e);
            else if (inInventory)
                inventoryOverlay.mouseMoved(e);
            else if (levelCompleted)
                levelCompletedOverlay.mouseMoved(e);
        } else
            gameOverOverlay.mouseMoved(e);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (!gameOver) {
            if (options)
                optionsOverlay.mousePressed(e);
            else if (paused)
                pauseOverlay.mousePressed(e);
            else if (inInventory)
                inventoryOverlay.mousePressed(e);
            else if (levelCompleted)
                levelCompletedOverlay.mousePressed(e);
            else if (e.getButton() == MouseEvent.BUTTON1)
                player.setAttacking(true);
        } else
            gameOverOverlay.mousePressed(e);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (!gameOver) {
            if (options)
                optionsOverlay.mouseReleased(e);
            else if (paused)
                pauseOverlay.mouseReleased(e);
            else if (inInventory)
                inventoryOverlay.mouseReleased(e);
            else if (levelCompleted)
                levelCompletedOverlay.mouseReleased(e);
        } else
            gameOverOverlay.mouseReleased(e);
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (options && !gameOver)
            optionsOverlay.mouseDragged(e);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (gameOver) {
            gameOverOverlay.keyPressed(e);
            return;
        }

        if (!paused) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_A -> player.setLeft(true);
                case KeyEvent.VK_D -> player.setRight(true);
                case KeyEvent.VK_SPACE -> player.setJump(true);
                case KeyEvent.VK_R -> resetAll();

                case KeyEvent.VK_ESCAPE -> {
                    if (inInventory) {
                        inInventory = false;
                        return;
                    }
                    paused = true;
                }
                case KeyEvent.VK_BACK_SPACE -> System.exit(1);
                case KeyEvent.VK_E -> inInventory = !inInventory;
            }

        } else {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_O -> options = !options;
                case KeyEvent.VK_ESCAPE -> {
                    inInventory = false;
                    options = false;
                    paused = false;
                }
                case KeyEvent.VK_BACK_SPACE -> System.exit(1);
                case KeyEvent.VK_E -> inInventory = !inInventory;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (!paused && !gameOver)
            switch (e.getKeyCode()) {
                case KeyEvent.VK_A -> player.setLeft(false);
                case KeyEvent.VK_D -> player.setRight(false);
                case KeyEvent.VK_SPACE -> player.setJump(false);
            }
    }

    public void windowFocusLost() {
        player.resetDirBooleans();
    }

    public Player getPlayer() {
        return player;
    }

    public PauseOverlay getPauseOverlay() {
        return pauseOverlay;
    }

    public void setPauseOverlay(PauseOverlay pauseOverlay) {
        this.pauseOverlay = pauseOverlay;
    }

    public OptionsOverlay getOptionsOverlay() {
        return optionsOverlay;
    }

    public void setOptionsOverlay(OptionsOverlay optionsOverlay) {
        this.optionsOverlay = optionsOverlay;
    }

    public boolean isPaused() {
        return paused;
    }

    public void setPaused(boolean paused) {
        this.paused = paused;
    }

    public boolean isOptions() {
        return options;
    }

    public void setOptions(boolean options) {
        this.options = options;
    }

    /**
     * Reload playing scene
     */
    public void resetAll() {
        gameOver = false;
        paused = false;
        options = false;
        inInventory = false;
        levelCompleted = false;
        playerDying = false;

        redPotionValue = 0;
        bluePotionValue = 0;

        player.resetAll();
        enemyManager.resetAllEnemies();
        objectManager.resetAllObjects();
    }

    public void checkEnemyHit(Rectangle2D.Float attackBox) {
        enemyManager.checkEnemyHit(attackBox);
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public boolean isLevelCompleted() {
        return levelCompleted;
    }

    public void setLevelCompleted(boolean levelCompleted) {
        this.levelCompleted = levelCompleted;
    }

    public EnemyManager getEnemyManager() {
        return enemyManager;
    }

    public void setMaxLvlOffset(int lvlOffset) {
        this.maxLvlOffset = lvlOffset;
    }

    public ObjectManager getObjectManager() {
        return objectManager;
    }

    public void checkPotionTouched(Rectangle2D.Float hitbox) {
        objectManager.checkObjectTouched(hitbox);
    }

    public void checkObjectHit(Rectangle2D.Float attackBox) {
        objectManager.checkObjectHit(attackBox);
    }

    public LevelManager getLevelManager() {
        return levelManager;
    }

    public void checkTrapTouched() {
        objectManager.checkTrapTouched(player);
    }

    public void setPlayerDying(boolean playerDying) {
        this.playerDying = playerDying;
    }

    public GameOverOverlay getGameOverOverlay() {
        return gameOverOverlay;
    }

    public void setInInventory(boolean inInventory) {
        this.inInventory = inInventory;
    }

    /**
     * Increase amount of usable objects in inventory
     *
     * @param potionType potionType collected item
     */
    public void increasePotionValue(int potionType) {
        if (potionType == RED_POTION) {
            if (redPotionValue < 9)
                redPotionValue++;
        } else
            bluePotionValue = 1;
    }

    /**
     * Decrease amount of usable objects in inventory
     *
     * @param potionType Type of used item
     */
    public void decreasePotionValue(int potionType) {
        if (potionType == RED_POTION) {
            if (redPotionValue > 0) {
                redPotionValue--;
                objectManager.applyEffectToPlayer(potionType);
            }
        } else {
            if (bluePotionValue == 1) {
                bluePotionValue--;
            }
        }
    }

    public int getRedPotionValue() {
        return redPotionValue;
    }

    public void setRedPotionValue(int redPotionValue) {
        this.redPotionValue = redPotionValue;
    }

    public int getBluePotionValue() {
        return bluePotionValue;
    }

    public void setBluePotionValue(int bluePotionValue) {
        this.bluePotionValue = bluePotionValue;
    }

    public LevelCompletedOverlay getLevelCompletedOverlay() {
        return levelCompletedOverlay;
    }

    public InventoryOverlay getInventoryOverlay() {
        return inventoryOverlay;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isInInventory() {
        return inInventory;
    }

    public boolean isPlayerDying() {
        return playerDying;
    }

    public Info getGameInfo() {
        return gameInfo;
    }

    public void updateLogs() {
    }
}

package levels;

import entities.Crab;
import entities.Shark;
import objects.Exit;
import objects.GameContainer;
import objects.Potion;
import objects.Trap;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import static utils.Constants.EnemyConstants.CRAB;
import static utils.Constants.EnemyConstants.SHARK;
import static utils.Constants.ObjectConstants.*;
import static utils.Constants.PlayerConstants.PLAYER;
import static utils.Constants.Tiles.GAME_TILES_IN_WIDTH;
import static utils.Constants.Tiles.GAME_TILES_SIZE;

public class Level {
    private BufferedImage img; // pixel map
    private int[][] lvlData; // Level as 2D array

    // Objects
    private ArrayList<Trap> traps = new ArrayList<>();
    private ArrayList<Crab> crabs = new ArrayList<>();
    private ArrayList<Shark> sharks = new ArrayList<>();
    private ArrayList<Potion> potions = new ArrayList<>();
    private ArrayList<GameContainer> containers = new ArrayList<>();
    private Exit exit;

    // Tiles
    private int lvlTilesWide;
    private int maxTilesOffset;
    private int maxLvlOffsetX;
    private Point playerSpawn;

    /**
     * @param img pixel map
     */
    public Level(BufferedImage img) {
        this.img = img;
        lvlData = new int[img.getHeight()][img.getWidth()];
        loadLevel();
        calcLvlOffset();
    }

    /**
     * Load level only with one loop through the pixel map
     */
    private void loadLevel() {
        for (int y = 0; y < img.getHeight(); y++)
            for (int x = 0; x < img.getWidth(); x++) {
                Color c = new Color(img.getRGB(x, y));
                int red = c.getRed();
                int green = c.getGreen();
                int blue = c.getBlue();

                loadLevelData(red, x, y);
                loadEntities(green, x, y);
                loadObjects(blue, x, y);
            }
    }

    /**
     * Create 2D array which represents level
     *
     * @param redValue Red color strength
     * @param x        number of pixel in row
     * @param y        number of row
     */
    private void loadLevelData(int redValue, int x, int y) {
        if (redValue >= 20)
            lvlData[y][x] = 14;
        else
            lvlData[y][x] = redValue;
    }

    /**
     * Create Entities classes from the pixel map
     *
     * @param greenValue Green color strength
     * @param x          number of pixel in row
     * @param y          number of row
     */
    private void loadEntities(int greenValue, int x, int y) {
        switch (greenValue) {
            case CRAB -> crabs.add(new Crab(x * GAME_TILES_SIZE, y * GAME_TILES_SIZE));
            case SHARK -> sharks.add(new Shark(x * GAME_TILES_SIZE, y * GAME_TILES_SIZE));
            case PLAYER -> playerSpawn = new Point(x * GAME_TILES_SIZE, y * GAME_TILES_SIZE);
        }
    }

    /**
     * Create Object classes from the pixel map
     *
     * @param blueValue Blue color strength
     * @param x         number of pixel in row
     * @param y         number of row
     */
    private void loadObjects(int blueValue, int x, int y) {
        switch (blueValue) {
            case RED_POTION, BLUE_POTION ->
                    potions.add(new Potion(x * GAME_TILES_SIZE, y * GAME_TILES_SIZE, blueValue));
            case BOX, BARREL -> containers.add(new GameContainer(x * GAME_TILES_SIZE, y * GAME_TILES_SIZE, blueValue));
            case TRAP -> traps.add(new Trap(x * GAME_TILES_SIZE, y * GAME_TILES_SIZE, TRAP));
            case EXIT -> exit = new Exit(x * GAME_TILES_SIZE, y * GAME_TILES_SIZE, EXIT);
        }
    }

    /**
     * Calculate Level Offset for camera work
     */
    private void calcLvlOffset() {
        lvlTilesWide = img.getWidth();
        maxTilesOffset = lvlTilesWide - GAME_TILES_IN_WIDTH;
        maxLvlOffsetX = GAME_TILES_SIZE * maxTilesOffset;
    }

    /**
     * @param x - x address of pixel on pixel map
     * @param y - y address of pixel on pixel map
     * @return Index of sprite to use according to weight of red color on pixel map
     */
    public int getSpriteIndex(int x, int y) {
        return lvlData[y][x];
    }

    public int[][] getLevelData() {
        return lvlData;
    }

    public int getLvlOffset() {
        return maxLvlOffsetX;
    }

    public ArrayList<Crab> getCrabs() {
        return crabs;
    }

    public Point getPlayerSpawn() {
        return playerSpawn;
    }

    public ArrayList<Potion> getPotions() {
        return potions;
    }

    public ArrayList<GameContainer> getContainers() {
        return containers;
    }

    public ArrayList<Trap> getTraps() {
        return traps;
    }

    public Exit getExit() {
        return exit;
    }

    public ArrayList<Shark> getSharks() {
        return sharks;
    }
}
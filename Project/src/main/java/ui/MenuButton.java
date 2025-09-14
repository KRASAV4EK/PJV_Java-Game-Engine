package ui;

import gamestates.Gamestate;
import utils.LoadSave;

import java.awt.*;
import java.awt.image.BufferedImage;

import static utils.Constants.UI.Buttons.*;

public class MenuButton {
    private int xPos, yPos, rowIndex, index;
    private int xOffsetCenter = B_WIDTH / 2;
    private Gamestate state;
    private BufferedImage[] images;
    private boolean mouseOver, mousePressed;
    private Rectangle bounds; // Button bounds

    /**
     * Class for setting buttons in the menu
     *
     * @param xPos     x position
     * @param yPos     y position
     * @param rowIndex current row
     * @param state    current state
     */
    public MenuButton(int xPos, int yPos, int rowIndex, Gamestate state, String fileName) {
        this.xPos = xPos;
        this.yPos = yPos;
        this.rowIndex = rowIndex;
        this.state = state;
        loadImages(fileName);
        initBounds();
    }

    /**
     * Load Buttons sprites as Buffered Images
     */
    private void loadImages(String fileName) {
        images = new BufferedImage[3];
        BufferedImage temp = LoadSave.GetSpriteAtlas(fileName);
        for (int colIndex = 0; colIndex < images.length; colIndex++)
            images[colIndex] = temp.getSubimage(colIndex * B_WIDTH_DEFAULT, rowIndex * B_HEIGHT_DEFAULT, B_WIDTH_DEFAULT, B_HEIGHT_DEFAULT);
    }

    /**
     * Initialize button hitbox
     */
    private void initBounds() {
        bounds = new Rectangle(xPos - xOffsetCenter, yPos, B_WIDTH, B_HEIGHT);
    }

    /**
     * Redraw button sprite according to mouse parameters
     */
    public void draw(Graphics graphics) {
        graphics.drawImage(images[index], xPos - xOffsetCenter, yPos, B_WIDTH, B_HEIGHT, null);
    }

    /**
     * Update button sprite according to mouse parameters
     */
    public void update() {
        index = 0;
        if (mouseOver)
            index = 1;
        if (mousePressed)
            index = 2;
    }

    public boolean isMouseOver() {
        return mouseOver;
    }

    public void setMouseOver(boolean mouseOver) {
        this.mouseOver = mouseOver;
    }

    public boolean isMousePressed() {
        return mousePressed;
    }

    public void setMousePressed(boolean mousePressed) {
        this.mousePressed = mousePressed;
    }
    public void applyGamestate() {
        Gamestate.state = state;
    }

    public void resetBools() {
        mousePressed = false;
        mouseOver = false;
    }

    public Rectangle getBounds() {
        return bounds;
    }
}

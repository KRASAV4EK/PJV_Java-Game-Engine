package ui;

import utils.LoadSave;

import java.awt.*;
import java.awt.image.BufferedImage;

import static utils.Constants.UI.VolumeButtons.*;

public class VolumeButton extends OptionsButton {
    private BufferedImage[] button; // Current drag button
    private BufferedImage slider; // Slider where drag button can be moved
    private int index = 0; // Sprite index of drag button
    private boolean mouseOver, mousePressed;
    private int buttonX; // Current drag button position
    private int minX, maxX; // Minimum and maximum drag button position

    /**
     * // Change sound and sfx volume
     *
     * @param x      position of slider
     * @param y      position of slider
     * @param width  slider width in pixels
     * @param height slider height in pixels
     */
    public VolumeButton(int x, int y, int width, int height) {
        super(x + width / 2, y, BUTTON_WIDTH, height);
        bounds.x -= BUTTON_WIDTH / 2;

        buttonX = x + width / 2;

        this.x = x;
        this.width = width;

        minX = x + BUTTON_WIDTH / 2;
        maxX = x + width - BUTTON_WIDTH / 2;
        loadVolumeImages();
    }

    private void loadVolumeImages() {
        BufferedImage temp = LoadSave.GetSpriteAtlas(LoadSave.VOLUME_BUTTONS);
        button = new BufferedImage[3];
        for (int col = 0; col < button.length; col++)
            button[col] = temp.getSubimage(col * BUTTON_WIDTH_DEFAULT, 0, BUTTON_WIDTH_DEFAULT, BUTTON_HEIGHT_DEFAULT);

        slider = temp.getSubimage(3 * BUTTON_WIDTH_DEFAULT, 0, SLIDER_WIDTH_DEFAULT, BUTTON_HEIGHT_DEFAULT);
    }

    public void update() {
        index = 0;
        if (mouseOver)
            index = 1;
        if (mousePressed)
            index = 2;
    }

    public void draw(Graphics graphics) {
        graphics.drawImage(slider, x, y, SLIDER_WIDTH, BUTTON_HEIGHT, null);
        graphics.drawImage(button[index], buttonX - BUTTON_WIDTH / 2, y, BUTTON_WIDTH, height, null);
    }

    public void changeX(int x) {
        if (x < minX)
            buttonX = minX;
        else if (x > maxX)
            buttonX = maxX;
        else
            buttonX = x;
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

    public void resetBools() {
        mouseOver = false;
        mousePressed = false;

    }
}

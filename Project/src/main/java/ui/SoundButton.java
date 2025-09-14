package ui;

import utils.LoadSave;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Objects;

import static utils.Constants.UI.SoundButtons.SOUND_HEIGHT_DEFAULT;
import static utils.Constants.UI.SoundButtons.SOUND_WIDTH_DEFAULT;
import static utils.LoadSave.INVENTORY_BUTTONS;
import static utils.LoadSave.OPTIONS_BUTTONS;

public class SoundButton extends OptionsButton {
    private BufferedImage[][] optionsImages;
    private boolean mouseOver, mousePressed;
    private boolean muted; // Detect if music or sfx is muted
    private int rowIndex, colIndex;
    private String buttonsType;

    /**
     * Manage game music and sfx
     *
     * @param x      position
     * @param y      position
     * @param width  button width in pixels
     * @param height button height in pixels
     */
    public SoundButton(int x, int y, int width, int height, String buttonsType) {
        super(x, y, width, height);
        this.buttonsType = buttonsType;

        loadSoundImages();
    }

    /**
     * Load Buttons sprites as Buffered Images
     */
    private void loadSoundImages() {
        if (Objects.equals(buttonsType, OPTIONS_BUTTONS)) {
            BufferedImage temp = LoadSave.GetSpriteAtlas(OPTIONS_BUTTONS);

            optionsImages = new BufferedImage[2][3];
            for (int row = 0; row < optionsImages.length; row++)
                for (int col = 0; col < optionsImages[row].length; col++)
                    optionsImages[row][col] = temp.getSubimage(col * SOUND_WIDTH_DEFAULT, row * SOUND_HEIGHT_DEFAULT, SOUND_WIDTH_DEFAULT, SOUND_HEIGHT_DEFAULT);
        } else {
            BufferedImage temp = LoadSave.GetSpriteAtlas(INVENTORY_BUTTONS);

            optionsImages = new BufferedImage[1][3];
            for (int row = 0; row < optionsImages.length; row++)
                for (int col = 0; col < optionsImages[row].length; col++)
                    optionsImages[row][col] = temp.getSubimage(col * SOUND_WIDTH_DEFAULT, row * SOUND_HEIGHT_DEFAULT, SOUND_WIDTH_DEFAULT, SOUND_HEIGHT_DEFAULT);
        }
    }

    /**
     * Update buttons according to mouse position and button pressing
     */
    public void update() {
        if (muted)
            rowIndex = 1;
        else
            rowIndex = 0;

        colIndex = 0;
        if (mouseOver)
            colIndex = 1;
        if (mousePressed)
            colIndex = 2;
    }

    /**
     * Draw current button with current sprite
     */
    public void draw(Graphics graphics) {
        graphics.drawImage(optionsImages[rowIndex][colIndex], x, y, width, height, null);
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

    public boolean isMuted() {
        return muted;
    }

    public void setMuted(boolean muted) {
        this.muted = muted;
    }

    public void resetBools() {
        mouseOver = false;
        mousePressed = false;
    }
}

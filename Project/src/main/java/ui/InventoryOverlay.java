package ui;

import gamestates.Gamestate;
import gamestates.Playing;
import utils.LoadSave;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

import static utils.Constants.Tiles.*;
import static utils.Constants.UI.SoundButtons.SOUND_HEIGHT;
import static utils.Constants.UI.SoundButtons.SOUND_WIDTH;
import static utils.Constants.ObjectConstants.*;

public class InventoryOverlay {
    // Background
    private BufferedImage backgroundImg;
    private int bgX, bgY, bgW, bgH;

    // Buttons
    private SoundButton redPotionB, bluePotionB;
    private MenuButton backB;
    private Playing playing;

    // Images
    BufferedImage[] numbers = new BufferedImage[10];
    BufferedImage potionsImg;
    BufferedImage redPotionImg, bluePotionImg;
    private int potionX, redPotionY, bluePotionY, potionW, potionH;

    // Counters
    private int redPotionN, bluePotionN;

    /**
     * Pause overlay for playing scene
     */
    public InventoryOverlay(Playing playing) {
        loadImages();
        createButtons();
        this.playing = playing;
    }

    public void createButtons() {
        int x = (int) (200 * GAME_SCALE);

        redPotionB = new SoundButton(x, redPotionY, SOUND_WIDTH, SOUND_HEIGHT, LoadSave.INVENTORY_BUTTONS);
        bluePotionB = new SoundButton(x, bluePotionY, SOUND_WIDTH, SOUND_HEIGHT, LoadSave.INVENTORY_BUTTONS);
        backB = new MenuButton((int) (145 * GAME_SCALE), (int) (350 * GAME_SCALE), 0, Gamestate.state, LoadSave.BACK_BUTTON);
    }

    /**
     * Load Pause Background image
     */
    public void loadImages() {
        // Background
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.PAUSE_BACKGROUND);
        bgW = (int) (backgroundImg.getWidth() * GAME_SCALE);
        bgH = (int) (backgroundImg.getHeight() * GAME_SCALE);
        bgX = (int) (GAME_SCALE * 5);
        bgY = (int) (GAME_SCALE * 105);

        // Potions
        potionsImg = LoadSave.GetSpriteAtlas(LoadSave.POTIONS_SPRITES);
        redPotionImg = potionsImg.getSubimage(2, POTION_HEIGHT_DEFAULT + 2, POTION_SPRITE_WIDTH + 2, POTION_SPRITE_HEIGHT);
        bluePotionImg = potionsImg.getSubimage(3, 2, POTION_SPRITE_WIDTH + 2, POTION_SPRITE_HEIGHT);
        potionW = POTION_WIDTH * 3;
        potionH = POTION_HEIGHT * 3;
        potionX = (int) (GAME_SCALE * 40);
        redPotionY = (int) (GAME_SCALE * 240);
        bluePotionY = (int) (GAME_SCALE * 300);

        // Counters
        BufferedImage numbersImg = LoadSave.GetSpriteAtlas(LoadSave.NUMBERS_SPRITE);
        for (int i = 0; i < 10; i++)
            numbers[i] = numbersImg.getSubimage(i * 8, 0, 8, 8);
    }

    /**
     * Update buttons according to Mouse and KeyBoard inputs
     */
    public void update() {
        redPotionB.update();
        bluePotionB.update();
        backB.update();
    }

    /**
     * Draw pause background and buttons
     */
    public void draw(Graphics graphics) {
        // Font and background
        graphics.setColor(new Color(50, 50, 60, 100));
        graphics.fillRect(0, 0, GAME_WIDTH, GAME_HEIGHT);
        graphics.drawImage(backgroundImg, bgX, bgY, bgW, bgH, null);

        // Potions images
        graphics.drawImage(redPotionImg, potionX, redPotionY, potionW, potionH, null);
        graphics.drawImage(bluePotionImg, potionX, bluePotionY, potionW, potionH, null);

        // Pause buttons
        redPotionB.draw(graphics);
        bluePotionB.draw(graphics);
        backB.draw(graphics);

        // Counters
        redPotionN = playing.getRedPotionValue();
        graphics.drawImage(numbers[redPotionN], (int) (125 * GAME_SCALE), redPotionY, (int) (GAME_SCALE * 40), (int) (GAME_SCALE * 40), null);
        bluePotionN = playing.getBluePotionValue();
        graphics.drawImage(numbers[bluePotionN], (int) (125 * GAME_SCALE), bluePotionY, (int) (GAME_SCALE * 40), (int) (GAME_SCALE * 40), null);
    }

    public void mouseMoved(MouseEvent e) {
        redPotionB.setMouseOver(false);
        bluePotionB.setMouseOver(false);
        backB.setMouseOver(false);

        if (isIn(e, redPotionB))
            redPotionB.setMouseOver(true);
        else if (isIn(e, bluePotionB))
            bluePotionB.setMouseOver(true);
        else if (isIn(e, backB))
            backB.setMouseOver(true);
    }

    public void mousePressed(MouseEvent e) {
        if (isIn(e, redPotionB))
            redPotionB.setMousePressed(true);
        else if (isIn(e, bluePotionB))
            bluePotionB.setMousePressed(true);
        else if (isIn(e, backB))
            backB.setMousePressed(true);
    }

    public void mouseReleased(MouseEvent e) {
        if (isIn(e, redPotionB)) {
            if (redPotionB.isMousePressed())
                if (playing.getRedPotionValue() >= 1)
                    playing.decreasePotionValue(RED_POTION);

        } else if (isIn(e, bluePotionB)) {
            if (bluePotionB.isMousePressed())
                if (playing.getBluePotionValue() == 1 && playing.getObjectManager().checkExitTouched(playing.getPlayer())) {
                    playing.decreasePotionValue(BLUE_POTION);
                    playing.setInInventory(false);
                    playing.setLevelCompleted(true);
                }

        } else if (isIn(e, backB)) {
            if (backB.isMousePressed()) {
                playing.setInInventory(false);
            }
        }

        resetButtons();
    }

    private void resetButtons() {
        redPotionB.resetBools();
        bluePotionB.resetBools();
        backB.resetBools();
    }

    private boolean isIn(MouseEvent e, MenuButton b) {
        return b.getBounds().contains(e.getX(), e.getY());
    }

    private boolean isIn(MouseEvent e, OptionsButton b) {
        return b.getBounds().contains(e.getX(), e.getY());
    }
}


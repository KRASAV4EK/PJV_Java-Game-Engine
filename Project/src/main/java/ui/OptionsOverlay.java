package ui;

import gamestates.Gamestate;
import game.Game;
import utils.LoadSave;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

import static utils.Constants.Tiles.*;
import static utils.Constants.UI.SoundButtons.SOUND_HEIGHT;
import static utils.Constants.UI.SoundButtons.SOUND_WIDTH;
import static utils.Constants.UI.VolumeButtons.BUTTON_HEIGHT;
import static utils.Constants.UI.VolumeButtons.SLIDER_WIDTH;

public class OptionsOverlay {
    private Game game;
    private BufferedImage backgroundImg;
    private int x, y, width, height;

    // Buttons
    private SoundButton musicButton, sfxButton;
    private MenuButton backButton;
    private VolumeButton volumeButton;

    /**
     * Options overlay for game
     */
    public OptionsOverlay(Game game) {
        loadBackground();
        createButtons();
        this.game = game;
    }

    public void createButtons() {
        volumeButton = new VolumeButton((int) (40 * GAME_SCALE), (int) (192 * GAME_SCALE), SLIDER_WIDTH, BUTTON_HEIGHT);

        int soundX = (int) (215 * GAME_SCALE);
        int musicY = (int) (245 * GAME_SCALE);
        int sfxY = (int) (305 * GAME_SCALE);

        musicButton = new SoundButton(soundX, musicY, SOUND_WIDTH, SOUND_HEIGHT, LoadSave.OPTIONS_BUTTONS);
        sfxButton = new SoundButton(soundX, sfxY, SOUND_WIDTH, SOUND_HEIGHT, LoadSave.OPTIONS_BUTTONS);
        backButton = new MenuButton((int) (145 * GAME_SCALE), (int) (350 * GAME_SCALE), 0, Gamestate.state, LoadSave.BACK_BUTTON);
    }

    /**
     * Load Options Background image
     */
    public void loadBackground() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.OPTIONS_BACKGROUND);
        width = (int) (backgroundImg.getWidth() * GAME_SCALE);
        height = (int) (backgroundImg.getHeight() * GAME_SCALE);
        x = (int) (GAME_SCALE * 5);
        y = (int) (GAME_SCALE * 105);
    }

    /**
     * Update buttons according to Mouse and KeyBoard inputs
     */
    public void update() {
        volumeButton.update();

        musicButton.update();
        sfxButton.update();

        backButton.update();
    }

    /**
     * Draw options background and buttons
     */
    public void draw(Graphics graphics) {
        if (Gamestate.state == Gamestate.PLAYING) {
            graphics.setColor(new Color(50, 50, 60, 100));
            graphics.fillRect(0, 0, GAME_WIDTH, GAME_HEIGHT);
        }
        graphics.drawImage(backgroundImg, x, y, width, height, null); // Background

        volumeButton.draw(graphics);

        musicButton.draw(graphics);
        sfxButton.draw(graphics);

        backButton.draw(graphics);
    }

    public void mouseMoved(MouseEvent e) {
        volumeButton.setMouseOver(false);
        musicButton.setMouseOver(false);
        sfxButton.setMouseOver(false);
        backButton.setMouseOver(false);

        if (isIn(e, volumeButton))
            volumeButton.setMouseOver(true);
        else if (isIn(e, musicButton))
            musicButton.setMouseOver(true);
        else if (isIn(e, sfxButton))
            sfxButton.setMouseOver(true);
        else if (isIn(e, backButton))
            backButton.setMouseOver(true);
    }

    public void mousePressed(MouseEvent e) {
        if (isIn(e, volumeButton))
            volumeButton.setMousePressed(true);
        else if (isIn(e, musicButton))
            musicButton.setMousePressed(true);
        else if (isIn(e, sfxButton))
            sfxButton.setMousePressed(true);
        else if (isIn(e, backButton))
            backButton.setMousePressed(true);
    }

    public void mouseReleased(MouseEvent e) {
        if (isIn(e, musicButton)) { // musicButton pressed
            if (musicButton.isMousePressed())
                musicButton.setMuted(!musicButton.isMuted());

        } else if (isIn(e, sfxButton)) { // sfxButton pressed
            if (sfxButton.isMousePressed())
                sfxButton.setMuted(!sfxButton.isMuted());

        } else if (isIn(e, backButton)) { // backButton pressed
            if (backButton.isMousePressed()) {
                game.getMenu().setOptions(false);
                game.getPlaying().setOptions(false);
            }
        }

        volumeButton.resetBools();
        musicButton.resetBools();
        sfxButton.resetBools();
        backButton.resetBools();
    }

    public void mouseDragged(MouseEvent e) {
        if (volumeButton.isMousePressed()) {
            volumeButton.changeX(e.getX());
        }
    }

    private boolean isIn(MouseEvent e, OptionsButton b) {
        return b.getBounds().contains(e.getX(), e.getY());
    }

    public boolean isIn(MouseEvent e, MenuButton mb) {
        return mb.getBounds().contains(e.getX(), e.getY());
    }
}

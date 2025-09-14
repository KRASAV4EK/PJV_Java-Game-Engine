package ui;

import gamestates.Gamestate;
import gamestates.Playing;
import utils.LoadSave;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

import static utils.Constants.Tiles.*;
import static utils.LoadSave.PAUSE_BUTTONS;

public class PauseOverlay {
    private BufferedImage backgroundImg;
    private int x, y, width, height;
    private MenuButton resumeB, optionsB, menuB;
    private Playing playing;

    /**
     * Pause overlay for playing scene
     */
    public PauseOverlay(Playing playing) {
        loadBackground();
        createButtons();
        this.playing = playing;
    }

    public void createButtons() {
        resumeB = new MenuButton((int) (GAME_SCALE * 145), (int) (210 * GAME_SCALE), 0, Gamestate.PLAYING, PAUSE_BUTTONS);
        optionsB = new MenuButton((int) (GAME_SCALE * 145), (int) (280 * GAME_SCALE), 1, Gamestate.PLAYING, PAUSE_BUTTONS);
        menuB = new MenuButton((int) (GAME_SCALE * 145), (int) (350 * GAME_SCALE), 2, Gamestate.MENU, PAUSE_BUTTONS);
    }

    /**
     * Load Pause Background image
     */
    public void loadBackground() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.PAUSE_BACKGROUND);
        width = (int) (backgroundImg.getWidth() * GAME_SCALE);
        height = (int) (backgroundImg.getHeight() * GAME_SCALE);
        x = (int) (GAME_SCALE * 5);
        y = (int) (GAME_SCALE * 105);
    }

    /**
     * Update buttons according to Mouse and KeyBoard inputs
     */
    public void update() {
        resumeB.update();
        optionsB.update();
        menuB.update();
    }

    /**
     * Draw pause background and buttons
     */
    public void draw(Graphics graphics) {
        // Font and background
        graphics.setColor(new Color(50, 50, 60, 100));
        graphics.fillRect(0, 0, GAME_WIDTH, GAME_HEIGHT);
        graphics.drawImage(backgroundImg, x, y, width, height, null);

        // Pause buttons
        resumeB.draw(graphics);
        optionsB.draw(graphics);
        menuB.draw(graphics);
    }

    public void mouseMoved(MouseEvent e) {
        resumeB.setMouseOver(false);
        optionsB.setMouseOver(false);
        menuB.setMouseOver(false);

        if (isIn(e, resumeB))
            resumeB.setMouseOver(true);
        else if (isIn(e, optionsB))
            optionsB.setMouseOver(true);
        else if (isIn(e, menuB))
            menuB.setMouseOver(true);
    }

    public void mousePressed(MouseEvent e) {
        if (isIn(e, resumeB))
            resumeB.setMousePressed(true);
        else if (isIn(e, optionsB))
            optionsB.setMousePressed(true);
        else if (isIn(e, menuB))
            menuB.setMousePressed(true);
    }

    public void mouseReleased(MouseEvent e) {
        if (isIn(e, resumeB)) {
            if (resumeB.isMousePressed())
                playing.setPaused(false);

        } else if (isIn(e, optionsB)) {
            if (optionsB.isMousePressed())
                playing.setOptions(true);

        } else if (isIn(e, menuB)) {
            if (menuB.isMousePressed()) {
                playing.setPaused(false);
                playing.resetAll();

                Gamestate.state = Gamestate.MENU;
            }
        }

        resetButtons();
    }

    private void resetButtons() {
        resumeB.resetBools();
        optionsB.resetBools();
        menuB.resetBools();
    }

    private boolean isIn(MouseEvent e, MenuButton b) {
        return b.getBounds().contains(e.getX(), e.getY());
    }
}

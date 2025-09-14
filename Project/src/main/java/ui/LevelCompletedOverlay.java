package ui;

import gamestates.Gamestate;
import gamestates.Playing;
import utils.LoadSave;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

import static utils.Constants.Tiles.*;

public class LevelCompletedOverlay {
    private Playing playing;
    private MenuButton nextB, replayB, menuB;
    private BufferedImage title, background;
    private int bgX, bgY, bgW, bgH;
    private int titleX, titleY, titleW, titleH;

    /**
     * Completed level overlay for playing scene
     */
    public LevelCompletedOverlay(Playing playing) {
        this.playing = playing;
        initBackground();
        createButtons();
    }

    private void createButtons() {
        nextB = new MenuButton((int) (GAME_SCALE * 145), (int) (210 * GAME_SCALE), 0, Gamestate.PLAYING, LoadSave.LEVEL_COMPLETED_BUTTONS);
        replayB = new MenuButton((int) (GAME_SCALE * 145), (int) (280 * GAME_SCALE), 1, Gamestate.PLAYING, LoadSave.LEVEL_COMPLETED_BUTTONS);
        menuB = new MenuButton((int) (GAME_SCALE * 145), (int) (350 * GAME_SCALE), 2, Gamestate.MENU, LoadSave.LEVEL_COMPLETED_BUTTONS);
    }

    /**
     * Load Level Completed Background image
     */
    private void initBackground() {
        background = LoadSave.GetSpriteAtlas(LoadSave.MENU_BACKGROUND);
        bgW = (int) (background.getWidth() * GAME_SCALE);
        bgH = (int) (background.getHeight() * GAME_SCALE);
        bgX = (int) (GAME_SCALE * 5);
        bgY = (int) (GAME_SCALE * 105);

        title = LoadSave.GetSpriteAtlas(LoadSave.LEVEL_COMPLETED);
        titleW = (int) (title.getWidth() * GAME_SCALE);
        titleH = (int) (title.getHeight() * GAME_SCALE);
        titleX = bgX + (int) (28 * GAME_SCALE);
        titleY = bgY + (int) (28 * GAME_SCALE);
    }

    /**
     * Draw Level Completed background and buttons
     */
    public void draw(Graphics graphics) {
        // Font
        graphics.setColor(new Color(50, 50, 60, 100));
        graphics.fillRect(0, 0, GAME_WIDTH, GAME_HEIGHT);

        // Background
        graphics.drawImage(background, bgX, bgY, bgW, bgH, null);
        graphics.drawImage(title, titleX,titleY,titleW,titleH,null);

        // Buttons
        nextB.draw(graphics);
        replayB.draw(graphics);
        menuB.draw(graphics);
    }

    /**
     * Update buttons according to Mouse and KeyBoard inputs
     */
    public void update() {
        nextB.update();
        replayB.update();
        menuB.update();
    }

    private boolean isIn(MenuButton b, MouseEvent e) {
        return b.getBounds().contains(e.getX(), e.getY());
    }

    public void mouseMoved(MouseEvent e) {
        nextB.setMouseOver(false);
        replayB.setMouseOver(false);
        menuB.setMouseOver(false);

        if (isIn(nextB, e))
            nextB.setMouseOver(true);
        else if (isIn(replayB, e))
            replayB.setMouseOver(true);
        else if (isIn(menuB, e))
            menuB.setMouseOver(true);
    }

    public void mouseReleased(MouseEvent e) {
        if (isIn(nextB, e)) {
            if (nextB.isMousePressed())
                playing.loadNextLevel();

        } else if (isIn(replayB, e)) {
            if (replayB.isMousePressed()) {
                playing.resetAll();
                playing.setLevelCompleted(false);
            }

        } else if (isIn(menuB, e)) {
            if (menuB.isMousePressed()) {
                playing.loadNextLevel();
                Gamestate.state = Gamestate.MENU;
            }
        }

        nextB.resetBools();
        replayB.resetBools();
        menuB.resetBools();
    }

    public void mousePressed(MouseEvent e) {
        if (isIn(nextB, e))
            nextB.setMousePressed(true);
        else if (isIn(replayB, e))
            replayB.setMousePressed(true);
        else if (isIn(menuB, e))
            menuB.setMousePressed(true);
    }
}

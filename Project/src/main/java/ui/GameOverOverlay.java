package ui;

import gamestates.Gamestate;
import gamestates.Playing;
import utils.LoadSave;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

import static utils.Constants.Tiles.*;

public class GameOverOverlay {
    private Playing playing;
    private BufferedImage background;
    private MenuButton replayB, menuB;
    private int bgX, bgY, bgW, bgH;

    /**
     * Defeated level overlay for playing scene
     */
    public GameOverOverlay(Playing playing) {
        this.playing = playing;
        initBackground();
        createButtons();
    }

    private void createButtons() {
        replayB = new MenuButton((int) (GAME_SCALE * 145), (int) (280 * GAME_SCALE), 1, Gamestate.PLAYING, LoadSave.LEVEL_COMPLETED_BUTTONS);
        menuB = new MenuButton((int) (GAME_SCALE * 145), (int) (350 * GAME_SCALE), 2, Gamestate.MENU, LoadSave.LEVEL_COMPLETED_BUTTONS);
    }

    /**
     * Load Level Completed Background image
     */
    private void initBackground() {
        background = LoadSave.GetSpriteAtlas(LoadSave.LEVEL_FAILED);
        bgW = (int) (background.getWidth() * GAME_SCALE);
        bgH = (int) (background.getHeight() * GAME_SCALE);
        bgX = (int) (GAME_SCALE * 5);
        bgY = (int) (GAME_SCALE * 105);
    }

    /**
     * Update buttons according to Mouse and KeyBoard inputs
     */
    public void update() {
        replayB.update();
        menuB.update();
    }

    /**
     * Draw Level Defeated background and buttons
     */
    public void draw(Graphics graphics) {
        // Font
        graphics.setColor(new Color(50, 50, 60, 100));
        graphics.fillRect(0, 0, GAME_WIDTH, GAME_HEIGHT);

        // Background
        graphics.drawImage(background, bgX, bgY, bgW, bgH, null);

        // Buttons
        replayB.draw(graphics);
        menuB.draw(graphics);
    }

    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_ESCAPE: {
                playing.resetAll();
                Gamestate.state = Gamestate.MENU;
                break;
            }
            case KeyEvent.VK_R: {
                playing.resetAll();
                Gamestate.state = Gamestate.PLAYING;
            }
        }
    }


    private boolean isIn(MenuButton b, MouseEvent e) {
        return b.getBounds().contains(e.getX(), e.getY());
    }

    public void mouseMoved(MouseEvent e) {
        replayB.setMouseOver(false);
        menuB.setMouseOver(false);

        if (isIn(replayB, e))
            replayB.setMouseOver(true);
        else if (isIn(menuB, e))
            menuB.setMouseOver(true);
    }

    public void mouseReleased(MouseEvent e) {
        if (isIn(replayB, e)) {
            if (replayB.isMousePressed()) {
                playing.resetAll();
                playing.setLevelCompleted(false);
            }

        } else if (isIn(menuB, e)) {
            if (menuB.isMousePressed()) {
                playing.resetAll();
                Gamestate.state = Gamestate.MENU;
            }
        }

        replayB.resetBools();
        menuB.resetBools();
    }

    public void mousePressed(MouseEvent e) {
        if (isIn(replayB, e))
            replayB.setMousePressed(true);
        else if (isIn(menuB, e))
            menuB.setMousePressed(true);
    }
}

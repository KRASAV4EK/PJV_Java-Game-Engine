package gamestates;

import game.Game;
import ui.MenuButton;
import ui.OptionsOverlay;
import ui.SoundButton;
import utils.LoadSave;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

import static utils.Constants.Tiles.*;
import static utils.Constants.UI.SoundButtons.SOUND_HEIGHT;
import static utils.Constants.UI.SoundButtons.SOUND_WIDTH;

public class Menu extends State implements Statemethods {
    // Background
    private int menuX, menuY, menuWidth, menuHeight;
    private BufferedImage backgroundImage, text;

    // Buttons
    private MenuButton playB, optionsB, quitB;
    private SoundButton infoB;

    // Options
    private boolean options = false;
    private OptionsOverlay optionsOverlay;

    /**
     * Game main menu
     */
    public Menu(Game game) {
        super(game);
        loadButtons();
        loadBackground();

        optionsOverlay = new OptionsOverlay(game);
    }

    /**
     * Load Menu background with current size and position
     */
    private void loadBackground() {
        text = LoadSave.GetSpriteAtlas(LoadSave.INTRODUCTION_TEXT);

        backgroundImage = LoadSave.GetSpriteAtlas(LoadSave.MENU_BACKGROUND);
        menuWidth = (int) (backgroundImage.getWidth() * GAME_SCALE);
        menuHeight = (int) (backgroundImage.getHeight() * GAME_SCALE);
        menuX = (int) (GAME_SCALE * 5);
        menuY = (int) (GAME_SCALE * 105);
    }

    /**
     * Load buttons with current position and purpose
     */
    private void loadButtons() {
        playB = new MenuButton((int) (GAME_SCALE * 145), (int) (210 * GAME_SCALE), 0, Gamestate.PLAYING, LoadSave.MENU_BUTTONS);
        optionsB = new MenuButton((int) (GAME_SCALE * 145), (int) (280 * GAME_SCALE), 1, Gamestate.MENU, LoadSave.MENU_BUTTONS);
        quitB = new MenuButton((int) (GAME_SCALE * 145), (int) (350 * GAME_SCALE), 2, Gamestate.QUIT, LoadSave.MENU_BUTTONS);
        infoB = new SoundButton((int) (GAME_SCALE * 300), (int) (357 * GAME_SCALE), SOUND_WIDTH, SOUND_HEIGHT, LoadSave.INVENTORY_BUTTONS);
    }

    /**
     * Update menu buttons
     */
    @Override
    public void update() {
        playB.update();
        optionsB.update();
        quitB.update();
        infoB.update();

        if (options)
            optionsOverlay.update();
    }

    /**
     * Draw menu with buttons
     */
    @Override
    public void draw(Graphics graphics) {
        // Background
        graphics.setColor(new Color(135, 238, 185));
        graphics.fillRect(0, 0, GAME_WIDTH, GAME_HEIGHT);

        // Menu
        graphics.drawImage(backgroundImage, menuX, menuY, menuWidth, menuHeight, null);
        playB.draw(graphics);
        optionsB.draw(graphics);
        quitB.draw(graphics);
        if (!options) {
            infoB.draw(graphics);
            drawIntroduction(graphics);
        }

        // Options
        if (options)
            optionsOverlay.draw(graphics);
    }

    private void drawIntroduction(Graphics graphics) {
        graphics.drawImage(text, (int) (10 * GAME_SCALE), (int) (10 * GAME_SCALE), (int) (text.getWidth() * GAME_SCALE), (int) (text.getHeight() * GAME_SCALE), null);
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        // Options
        if (options) {
            optionsOverlay.mouseMoved(e);
        } else {
            // Reset menu buttons sprites
            playB.setMouseOver(false);
            optionsB.setMouseOver(false);
            quitB.setMouseOver(false);
            infoB.setMouseOver(false);

            // Check menu buttons on hover
            if (isIn(e, playB))
                playB.setMouseOver(true);
            else if (isIn(e, optionsB))
                optionsB.setMouseOver(true);
            else if (isIn(e, quitB))
                quitB.setMouseOver(true);
            else if (isIn(e, infoB))
                infoB.setMouseOver(true);
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (options) {
            optionsOverlay.mousePressed(e);
        } else {
            if (isIn(e, playB))
                playB.setMousePressed(true);
            else if (isIn(e, optionsB))
                optionsB.setMousePressed(true);
            else if (isIn(e, quitB))
                quitB.setMousePressed(true);
            else if (isIn(e, infoB))
                infoB.setMousePressed(true);
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (options) {
            optionsOverlay.mouseReleased(e);
        } else {
            if (playB.isMousePressed() && isIn(e, playB)) {
                options = false;
                Gamestate.state = Gamestate.PLAYING;

            } else if (optionsB.isMousePressed() && isIn(e, optionsB)) {
                options = true;

            } else if (quitB.isMousePressed() && isIn(e, quitB)) {
                Gamestate.state = Gamestate.QUIT;

            } else if (infoB.isMousePressed() && isIn(e, infoB)) {
                Gamestate.state = Gamestate.INFO;
            }

            resetButtons();
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (options)
            optionsOverlay.mouseDragged(e);
    }

    /**
     * Reset all buttons sprites
     */
    private void resetButtons() {
        playB.resetBools();
        optionsB.resetBools();
        quitB.resetBools();
        infoB.resetBools();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (!options) {
            // Enter play mode
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                Gamestate.state = Gamestate.PLAYING;
            }

            // Exit from game
            if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                System.exit(0);
            }
        }

        // Enter options
        if (e.getKeyCode() == KeyEvent.VK_O) {
            options = !options;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    public OptionsOverlay getOptionsOverlay() {
        return optionsOverlay;
    }

    public void setOptions(boolean options) {
        this.options = options;
    }
}

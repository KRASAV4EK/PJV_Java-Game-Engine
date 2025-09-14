package game;

import gamestates.Gamestate;
import gamestates.Info;
import gamestates.Menu;
import gamestates.Playing;

import java.awt.*;

public class Game implements Runnable {
    // States
    private Playing playing;
    private Menu menu;
    private Info gameLogs;

    // game.Game Engine
    private GameWindow gameWindow;
    private GamePanel gamePanel;
    private Thread gameThread;

    // FPS UPS
    private final int FPS_SET = 120;
    private final int UPS_SET = 200;

    public Game() {
        initClasses();

        gamePanel = new GamePanel(this);
        gameWindow = new GameWindow(gamePanel);
        gamePanel.setFocusable(true);
        gamePanel.requestFocus();

        startGameLoop();
    }

    /**
     * Initialize menu and playing classes
     */
    public void initClasses() {
        gameLogs = new Info(this);
        menu = new Menu(this);
        playing = new Playing(this);
    }

    /**
     * Start game loop
     */
    private void startGameLoop() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    /**
     * Update player position and background
     */
    public void update() {
        switch (Gamestate.state) {
            case MENU -> menu.update();
            case INFO -> gameLogs.update();
            case PLAYING -> playing.update();
            case QUIT -> {
                playing.updateLogs();
                gameLogs.saveLogs();
//                gameLogs.printLogs();
                System.exit(0);
            }
            default -> {}
        }
    }

    /**
     * Redraw player position and background
     */
    public void render(Graphics graphics) {
        switch (Gamestate.state) {
            case MENU -> menu.draw(graphics);
            case INFO -> gameLogs.draw(graphics);
            case PLAYING -> playing.draw(graphics);
            default -> {}
        }
    }

    /**
     * game.Game Loop with showing FPS and UPS
     */
    @Override
    public void run() {
        double timePerFrame = 1000000000.0 / FPS_SET;
        double timePerUpdate = 1000000000.0 / UPS_SET; // time between frames

        long previousTime = System.nanoTime();

        int frames = 0;
        int updates = 0;
        long lastCheck = System.currentTimeMillis();

        double deltaU = 0;
        double deltaF = 0;

        while (true) {
            long currentTime = System.nanoTime();

            // deltaU will be 1 or more WHEN the duration since last update is equal OR more than timePerUpdate
            deltaU += (currentTime - previousTime) / timePerUpdate;
            deltaF += (currentTime - previousTime) / timePerFrame;
            previousTime = currentTime;

            if (deltaU >= 1) {
                update();
                updates++;
                deltaU--;
            }

            if (deltaF >= 1) {
                gamePanel.repaint();
                frames++;
                deltaF--;
            }

            if (System.currentTimeMillis() - lastCheck >= 1000) {
                lastCheck = System.currentTimeMillis();
                System.out.println("FPS: " + frames + " | UPS: " + updates);
                frames = 0;
                updates = 0;
            }
        }
    }

    /**
     * Reset all direction booleans to FALSE if game.Game Window isn't active
     */
    public void windowFocusLost() {
        if (Gamestate.state == Gamestate.PLAYING)
            playing.getPlayer().resetDirBooleans();
    }
    public Menu getMenu() {
        return menu;
    }

    public Playing getPlaying() {
        return playing;
    }

    public Info getGameLogs() {
        return gameLogs;
    }
}

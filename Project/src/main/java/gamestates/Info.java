package gamestates;

import game.Game;
import ui.MenuButton;
import utils.Constants;
import utils.LoadSave;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

import static utils.Constants.Tiles.*;
import static utils.Constants.Logs.*;

public class Info extends State implements Statemethods {
    // Background
    private BufferedImage backgroundImage;
    private int bgX, bgY, bgWidth, bgHeight;

    // Text
    private BufferedImage textImage;
    private int textX, textY, textWidth, textHeight;

    // Button
    private MenuButton backB;

    // Counters
    private final int logsN = 8;
    private final int[] gameLogs = new int[logsN]; // Array which contains info about user experience
    BufferedImage[] numbers = new BufferedImage[10];
    private int numbersX, numbersY, numbersWidth, numbersHeight;

    // File
    private final String wayToLogs = System.getProperty("user.dir") + "/info.txt";


    /**
     * Information about game experience
     */
    public Info(Game game) {
        super(game);
        loadButton();
        loadImages();
        getLogs();
    }

    /**
     * Load new counters or get from created file
     */
    private void getLogs() {
        resetCounters();
        System.out.println("Game logs default location: " + wayToLogs);

        File infoFile = null;
        try { // File was found successfully
            infoFile = new File(wayToLogs);
            Scanner myReader = new Scanner(infoFile);
            for (int row = 0; row < gameLogs.length; row++) {
                if (!myReader.hasNext()) {
                    System.out.println("Logs are not full. Creating new...");
                    resetCounters();
                    createNewLogsFile(infoFile);
                    return;
                }

                boolean digitFound = false;
                String data = myReader.nextLine();
                char[] chars = data.toCharArray();
                StringBuilder temp = new StringBuilder();
                for (Character c : chars)
                    if (Character.isDigit(c)) {
                        temp.append(c);
                        digitFound = true;
                    }
                if (!digitFound) {
                    System.out.println("Logs are not full. Creating new...");
                    resetCounters();
                    createNewLogsFile(infoFile);
                    return;
                }
                gameLogs[row] = Integer.parseInt(String.valueOf(temp)); // Get info from file
            }
            System.out.println("Logs file was found successfully. Logs were read.");
            myReader.close();
        } catch (FileNotFoundException e) { // File was not found
            System.out.println("Logs file was not found. Creating new...");
            createNewLogsFile(infoFile);
        }
    }

    private void createNewLogsFile(File infoFile) {
        try {
            infoFile = new File(wayToLogs);
            if (infoFile.createNewFile()) {
                System.out.println("File created: " + infoFile.getName());
            } else {
                System.out.println("File was rewritten.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    /**
     * Load Info background with current size and position
     */
    private void loadImages() {
        backgroundImage = LoadSave.GetSpriteAtlas(LoadSave.MENU_BACKGROUND);
        bgWidth = (int) (backgroundImage.getWidth() * GAME_SCALE);
        bgHeight = (int) (backgroundImage.getHeight() * GAME_SCALE);
        bgX = (int) (GAME_SCALE * 5);
        bgY = (int) (GAME_SCALE * 105);

        textImage = LoadSave.GetSpriteAtlas(LoadSave.LOGS_TEXT);
        textX = (int) (GAME_SCALE * 30);
        textY = (int) (GAME_SCALE * 210);
        textWidth = (int) (textImage.getWidth() * GAME_SCALE);
        textHeight = (int) (textImage.getHeight() * GAME_SCALE);

        // Counters
        BufferedImage numbersImg = LoadSave.GetSpriteAtlas(LoadSave.NUMBERS_SPRITE);
        for (int i = 0; i < 10; i++)
            numbers[i] = numbersImg.getSubimage(i * 8, 0, 8, 8);

        numbersX = (int) (GAME_SCALE * 230);
        numbersY = (int) (GAME_SCALE * 210);
        numbersWidth = (int) (GAME_SCALE * 15);
        numbersHeight = (int) (GAME_SCALE * 15);
    }

    /**
     * Load buttons with current position and purpose
     */
    private void loadButton() {
        backB = new MenuButton((int) (GAME_SCALE * 145), (int) (350 * GAME_SCALE), 0, Gamestate.QUIT, LoadSave.BACK_BUTTON);
    }

    /**
     * Update Info button
     */
    @Override
    public void update() {
        backB.update();
    }

    /**
     * Draw Info with button
     */
    @Override
    public void draw(Graphics graphics) {
        // Background
        graphics.setColor(new Color(135, 238, 185));
        graphics.fillRect(0, 0, GAME_WIDTH, GAME_HEIGHT);

        // Menu
        graphics.drawImage(backgroundImage, bgX, bgY, bgWidth, bgHeight, null);
        backB.draw(graphics);

        // Text
        graphics.drawImage(textImage, textX, textY, textWidth, textHeight, null);

        // Counters
        drawCounters(graphics);
    }

    /**
     * Draw logs counters
     */
    private void drawCounters(Graphics graphics) {
        for (int row = 0; row < LOGS_ROWS; row++) {
            int value = gameLogs[row];
            if (value > 9)
                value = 9;
            graphics.drawImage(numbers[value], numbersX, numbersY + row * (numbersHeight + 2), numbersWidth, numbersHeight, null);
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        // Reset Info button sprites
        backB.setMouseOver(false);

        if (isIn(e, backB))
            backB.setMouseOver(true);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (isIn(e, backB))
            backB.setMousePressed(true);
    }


    @Override
    public void mouseReleased(MouseEvent e) {
        if (backB.isMousePressed() && isIn(e, backB)) {
            Gamestate.state = Gamestate.MENU;
        }
        resetButtons();
    }


    @Override
    public void mouseDragged(MouseEvent e) {
    }

    /**
     * Reset all buttons sprites
     */
    private void resetButtons() {
        backB.resetBools();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        // Exit from info
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE)
            Gamestate.state = Gamestate.MENU;
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    /**
     * Save all user information
     */
    public void saveLogs() {
        Constants.Logs.fillArrayWithLogNames();

        try {
            FileWriter myWriter = new FileWriter(wayToLogs);
            writeLogs(myWriter);
            myWriter.close();
            System.out.println("Game Logs were written successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    /**
     * Write log information to the log file
     *
     * @throws IOException Error while writing info to the file
     */
    private void writeLogs(FileWriter myWriter) throws IOException {
        for (int row = 0; row < LOGS_ROWS; row++)
            myWriter.write(ARRAY_WITH_LOG_NAMES[row] + gameLogs[row] + "\n");
    }

    /**
     * Fill Logs array with 0
     */
    private void resetCounters() {
        Arrays.fill(gameLogs, 0);
    }

    public void increaseLog(int logType) {
        gameLogs[logType]++;
    }

    public int getLog(int logType) {
        return gameLogs[logType];
    }

    public void setLog(int logType, int value) {
        gameLogs[logType] = value;
    }

    public void printLogs() {
        for (int i = 0; i < LOGS_ROWS; i++) {
            System.out.println(Integer.toString(i) + " " + Integer.toString(gameLogs[i]));
        }
    }
}

package utils;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class LoadSave {
    // Objects
    public static String PLAYER_SPRITES = "player_sprites.png";
    public static String CRAB_SPRITES = "crab_sprites.png";
    public static String SHARK_SPRITES = "shark_sprites.png";
    public static String CONTAINERS_SPRITES = "containers_sprites.png";
    public static String POTIONS_SPRITES = "potions_sprites.png";
    public static String TRAP_SPRITE = "trap_sprite.png";
    public static String EXIT_SPRITE = "exit_sprite.png";

    // Level
    public static String LEVEL_SPRITES = "outside_sprites.png";
    public static String LEVEL_COMPLETED_BUTTONS = "level_completed_buttons.png";
    public static String LEVEL_COMPLETED = "level_completed.png";
    public static String LEVEL_FAILED = "level_failed.png";

    // Menu
    public static String MENU_BACKGROUND = "menu_background.png";
    public static String MENU_BUTTONS = "menu_buttons.png";

    // Inventory
    public static String INVENTORY_BUTTONS = "inventory_buttons.png";

    // Options
    public static String OPTIONS_BACKGROUND = "options_background.png";
    public static String OPTIONS_BUTTONS = "options_buttons.png";
    public static String BACK_BUTTON = "back_button.png";
    public static String VOLUME_BUTTONS = "volume_buttons.png";

    // Pause
    public static String PAUSE_BACKGROUND = "pause_background.png";
    public static String PAUSE_BUTTONS = "pause_buttons.png";

    // UI
    public static String STATUS_BAR = "health_power_bar.png";
    public static String NUMBERS_SPRITE = "numbers.png";

    // Logs
    public static String LOGS_TEXT = "logs_text.png";
    public static String INSTRUCTION_TEXT = "instruction_text.png";
    public static String INTRODUCTION_TEXT = "introduction_text.png";

    /**
     * Get image from input and load as buffered image with sprites
     *
     * @param fileName Name of image to use
     * @return Buffered image with sprites
     */
    public static BufferedImage GetSpriteAtlas(String fileName) {
        BufferedImage img = null;
        InputStream is = LoadSave.class.getResourceAsStream("/" + fileName);

        try { // read image from input stream and save it as BufferedImage
            img = ImageIO.read(is);

        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try { // check if input is closed
                is.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return img;
    }

    /**
     * Get all levels pixel maps
     *
     * @return BufferedImage array with level pixel maps
     */
    public static BufferedImage[] GetAllLevels() {
        String wayToLogs = System.getProperty("user.dir") + "/lvls";
        File file = new File(wayToLogs);

        File[] files = file.listFiles(); // Array with unsorted files
        File[] filesSorted = new File[files.length]; // Array with sorted files by the name

        // Sort array with files by the name
        for (int i = 0; i < filesSorted.length; i++)
            for (int j = 0; j < files.length; j++)
                if (files[j].getName().equals((i + 1) + ".png"))
                    filesSorted[i] = files[j];

        BufferedImage[] imgs = new BufferedImage[filesSorted.length]; // Array with pixel maps

        // Read info from files and save as Buffered Images
        for (int i = 0; i < imgs.length; i++)
            try {
                imgs[i] = ImageIO.read(filesSorted[i]);
            } catch (IOException e) {
                e.printStackTrace();
            }

        return imgs;
    }
}

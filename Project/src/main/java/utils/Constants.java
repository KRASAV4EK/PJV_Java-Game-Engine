package utils;

import static utils.Constants.Tiles.GAME_SCALE;

public class Constants {
    public static final float GRAVITY = 0.04f * Tiles.GAME_SCALE;
    public static final int ANIM_SPEED = 15;

    /**
     * Tiles scale, game.Game scale, game.Game window size
     */
    public static class Tiles {
        public final static float GAME_SCALE = 1.7f;
        public final static int GAME_TILES_DEFAULT_SIZE = 32;
        public final static int GAME_TILES_IN_WIDTH = 26;
        public final static int GAME_TILES_IN_HEIGHT = 14;
        public final static int GAME_TILES_SIZE = (int) (GAME_TILES_DEFAULT_SIZE * GAME_SCALE);
        public final static int GAME_WIDTH = GAME_TILES_SIZE * GAME_TILES_IN_WIDTH;
        public final static int GAME_HEIGHT = GAME_TILES_SIZE * GAME_TILES_IN_HEIGHT;
    }

    public static class Logs {
        // Game Info
        public static final int LOGS_ROWS = 8;
        public static String[] ARRAY_WITH_LOG_NAMES = new String[LOGS_ROWS];

        // Names are numbered for easier filling array
        public static final int COLLECTED_RED_POTIONS = 0;
        public static final int COLLECTED_BLUE_POTIONS = 1;
        public static final int USED_RED_POTIONS = 2;
        public static final int AMOUNT_OF_KILLED_ENEMIES = 3;
        public static final int KILLED_CRABS = 4;
        public static final int KILLED_SHARKS = 5;
        public static final int PLAYER_DEATHS = 6;
        public static final int CURRENT_LEVEL = 7;

        // Fill up array
        public static void fillArrayWithLogNames() {
            ARRAY_WITH_LOG_NAMES[0] = "collectedRedPotions = ";
            ARRAY_WITH_LOG_NAMES[1] = "collectedBluePotions = ";
            ARRAY_WITH_LOG_NAMES[2] = "usedRedPotions = ";
            ARRAY_WITH_LOG_NAMES[3] = "amountOfKilledEnemies = ";
            ARRAY_WITH_LOG_NAMES[4] = "killedCrabs = ";
            ARRAY_WITH_LOG_NAMES[5] = "killedSharks = ";
            ARRAY_WITH_LOG_NAMES[6] = "playerDeaths = ";
            ARRAY_WITH_LOG_NAMES[7] = "currentLevel = ";
        }
    }

    /**
     * Outside sprite constants
     */
    public static class Level {
        public static final int SPRITE_AMOUNT = 20;
        public static final int SPRITE_ROWS = 4;
        public static final int SPRITE_COLS = 5;
        public static final int SPRITE_SIZE = 32;
    }

    /**
     * User Interface constants
     */
    public static class UI {
        public static class Buttons {
            public static final int B_WIDTH_DEFAULT = 140;
            public static final int B_HEIGHT_DEFAULT = 56;
            public static final int B_WIDTH = (int) (B_WIDTH_DEFAULT * Tiles.GAME_SCALE);
            public static final int B_HEIGHT = (int) (B_HEIGHT_DEFAULT * Tiles.GAME_SCALE);
        }

        public static class SoundButtons {
            public static final int SOUND_WIDTH_DEFAULT = 41;
            public static final int SOUND_HEIGHT_DEFAULT = 43;
            public static final int SOUND_WIDTH = (int) (SOUND_WIDTH_DEFAULT * Tiles.GAME_SCALE);
            public static final int SOUND_HEIGHT = (int) (SOUND_HEIGHT_DEFAULT * Tiles.GAME_SCALE);
        }

        public static class VolumeButtons {
            public static final int BUTTON_WIDTH_DEFAULT = 28;
            public static final int BUTTON_HEIGHT_DEFAULT = 44;
            public static final int SLIDER_WIDTH_DEFAULT = 215;
            public static final int BUTTON_WIDTH = (int) (BUTTON_WIDTH_DEFAULT * Tiles.GAME_SCALE);
            public static final int BUTTON_HEIGHT = (int) (BUTTON_HEIGHT_DEFAULT * Tiles.GAME_SCALE);
            public static final int SLIDER_WIDTH = (int) (SLIDER_WIDTH_DEFAULT * Tiles.GAME_SCALE);
        }
    }

    /**
     * Directions written as numbers
     */
    public static class Directions {
        public static final int LEFT = 0;
        public static final int UP = 1;
        public static final int RIGHT = 2;
        public static final int DOWN = 3;
    }

    public static class PlayerConstants {
        public static final int PLAYER = 100;

        // Numbered rows of player animation sprites
        public static final int IDLE = 0;
        public static final int RUNNING = 1;
        public static final int JUMP = 2;
        public static final int FALLING = 3;
        public static final int ATTACK = 4;
        public static final int HIT = 5;
        public static final int DEAD = 6;

        // Sprite info
        public static final int SPRITE_WIDTH = 64;
        public static final int SPRITE_HEIGHT = 40;
        public static final int AMOUNT_OF_SPRITE_ROWS = 7;
        public static final int MAX_AMOUNT_OF_SPRITES_IN_ROWS = 11;

        // Hitbox info
        public static final int HITBOX_WIDTH = 31;
        public static final int HITBOX_HEIGHT = 24;
        public static final int HITBOX_SPRITE_BEGIN_X = 16;
        public static final int HITBOX_SPRITE_BEGIN_Y = 10;
        public static final float X_DRAW_OFFSET = HITBOX_SPRITE_BEGIN_X * GAME_SCALE;
        public static final float Y_DRAW_OFFSET = HITBOX_SPRITE_BEGIN_Y * GAME_SCALE;

        // Player UI
        public static final int STATUS_BAR_WIDTH = (int) (192 * GAME_SCALE);
        public static final int STATUS_BAR_HEIGHT = (int) (58 * GAME_SCALE);
        public static final int STATUS_BAR_X = (int) (10 * GAME_SCALE);
        public static final int STATUS_BAR_Y = (int) (10 * GAME_SCALE);

        public static final int HEALTH_BAR_WIDTH = (int) (150 * GAME_SCALE);
        public static final int HEALTH_BAR_HEIGHT = (int) (4 * GAME_SCALE);
        public static final int HEALTH_BAR_X_START = (int) (34 * GAME_SCALE);
        public static final int HEALTH_BAR_Y_START = (int) (14 * GAME_SCALE);


        /**
         * @return Amount of sprites of needed player animation
         */
        public static int GetSpriteAmount(int playerAction) {
            return switch (playerAction) {
                case IDLE -> 5;
                case RUNNING -> 6;
                case JUMP -> 3;
                case FALLING -> 1;
                case ATTACK -> 4;
                case HIT -> 4;
                case DEAD -> 11;
                default -> 1;
            };
        }
    }

    public static class EnemyConstants {
        public static final int CRAB = 71;
        public static final int SHARK = 72;

        // Numbered rows of player animation sprites
        public static final int IDLE = 0;
        public static final int RUNNING = 1;
        public static final int ATTACK = 2;
        public static final int HIT = 3;
        public static final int DEAD = 4;

        // Crab
        public static final int CRAB_WIDTH_DEFAULT = 72;
        public static final int CRAB_HEIGHT_DEFAULT = 32;
        public static final int CRAB_WIDTH = (int) (CRAB_WIDTH_DEFAULT * GAME_SCALE);
        public static final int CRAB_HEIGHT = (int) (CRAB_HEIGHT_DEFAULT * GAME_SCALE);
        public static final int CRAB_DRAWOFFSET_X = (int) (26 * GAME_SCALE);
        public static final int CRAB_DRAWOFFSET_Y = (int) (9 * GAME_SCALE);

        // Shark
        public static final int SHARK_WIDTH_DEFAULT = 34;
        public static final int SHARK_HEIGHT_DEFAULT = 30;
        public static final int SHARK_WIDTH = (int) (SHARK_WIDTH_DEFAULT * GAME_SCALE);
        public static final int SHARK_HEIGHT = (int) (SHARK_HEIGHT_DEFAULT * GAME_SCALE);
        public static final int SHARK_DRAWOFFSET_X = (int) (8 * GAME_SCALE);
        public static final int SHARK_DRAWOFFSET_Y = (int) (6 * GAME_SCALE);

        // Attack info
        public static final int ATTACK_DISTANCE = Tiles.GAME_TILES_SIZE;
        public static final int SEE_DISTANCE = ATTACK_DISTANCE * 5;

        // Health info
        public static int GetMaxHealth(int enemyType) {
            switch (enemyType) {
                case CRAB -> {
                    return 30;
                }
                case SHARK -> {
                    return 50;
                }
                default -> {
                    return 1;
                }
            }
        }

        // Damage info
        public static int GetEnemyDmg(int enemyType) {
            switch (enemyType) {
                case CRAB -> {
                    return 15;
                }
                case SHARK -> {
                    return 30;
                }
                default -> {
                    return 0;
                }
            }
        }

        /**
         * @return Amount of sprites of needed player animation
         */
        public static int GetSpriteAmount(int enemyType, int enemyState) {
            switch (enemyType) {
                case CRAB: {
                    switch (enemyState) {
                        case IDLE:
                            return 9;
                        case RUNNING:
                            return 6;
                        case ATTACK:
                            return 7;
                        case HIT:
                            return 4;
                        case DEAD:
                            return 5;
                    }
                }
                case SHARK: {
                    switch (enemyState) {
                        case IDLE:
                            return 8;
                        case RUNNING:
                            return 6;
                        case ATTACK:
                            return 8;
                        case HIT:
                            return 4;
                        case DEAD:
                            return 5;
                    }
                }
            }
            return 0;
        }
    }

    public static class ObjectConstants {

        public static final int RED_POTION = 100;
        public static final int BLUE_POTION = 101;
        public static final int BARREL = 102;
        public static final int BOX = 103;
        public static final int TRAP = 105;
        public static final int EXIT = 106;

        public static final int RED_POTION_VALUE = 25;
        public static final int BLUE_POTION_VALUE = 10;
        public static final int POTION_SPRITE_WIDTH = 7;
        public static final int POTION_SPRITE_HEIGHT = 14;

        public static final int HITBOX_SPRITE_BEGIN_X = 3;
        public static final int HITBOX_SPRITE_BEGIN_Y = 2;
        public static final int DRAW_OFFSET_X = (int) (HITBOX_SPRITE_BEGIN_X * Tiles.GAME_SCALE);
        public static final int DRAW_OFFSET_Y = (int) (HITBOX_SPRITE_BEGIN_Y * Tiles.GAME_SCALE);

        public static final int CONTAINER_WIDTH_DEFAULT = 40;
        public static final int CONTAINER_HEIGHT_DEFAULT = 30;
        public static final int CONTAINER_WIDTH = (int) (Tiles.GAME_SCALE * CONTAINER_WIDTH_DEFAULT);
        public static final int CONTAINER_HEIGHT = (int) (Tiles.GAME_SCALE * CONTAINER_HEIGHT_DEFAULT);

        public static final int POTION_WIDTH_DEFAULT = 12;
        public static final int POTION_HEIGHT_DEFAULT = 16;
        public static final int POTION_WIDTH = (int) (Tiles.GAME_SCALE * POTION_WIDTH_DEFAULT);
        public static final int POTION_HEIGHT = (int) (Tiles.GAME_SCALE * POTION_HEIGHT_DEFAULT);

        public static final int TRAP_WIDTH_DEFAULT = 32;
        public static final int TRAP_HEIGHT_DEFAULT = 32;
        public static final int TRAP_WIDTH = (int) (Tiles.GAME_SCALE * TRAP_WIDTH_DEFAULT);
        public static final int TRAP_HEIGHT = (int) (Tiles.GAME_SCALE * TRAP_HEIGHT_DEFAULT);

        public static int GetSpriteAmount(int object_type) {
            switch (object_type) {
                case RED_POTION, BLUE_POTION:
                    return 7;
                case BARREL, BOX:
                    return 8;
            }
            return 1;
        }
    }
}

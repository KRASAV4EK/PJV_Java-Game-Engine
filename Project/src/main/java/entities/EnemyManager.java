package entities;

import gamestates.Playing;
import levels.Level;
import utils.LoadSave;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

import static utils.Constants.EnemyConstants.*;
import static utils.Constants.Logs.*;

public class EnemyManager {
    private Playing playing;
    private BufferedImage[][] crabArr, sharkArr; // Enemy sprites
    private Level curLevel;

    public EnemyManager(Playing playing) {
        this.playing = playing;
        loadEnemyImgs();
    }

    public void loadEnemies(Level level) {
        this.curLevel = level;
    }

    /**
     * Update enemy position and animation
     */
    public void update(int[][] lvlData) {
        for (Crab crab : curLevel.getCrabs())
            if (crab.isActive())
                crab.update(lvlData, playing);

        for (Shark shark: curLevel.getSharks())
            if (shark.isActive())
                shark.update(lvlData, playing);
    }

    /**
     * Redraw enemy position and hitbox with given animation and coordinates
     */
    public void draw(Graphics graphics, int xLvlOffset) {
        drawEnemies(graphics, xLvlOffset);
    }

    private void drawEnemies(Graphics graphics, int xLvlOffset) {
        drawCrabs(graphics, xLvlOffset);
        drawSharks(graphics, xLvlOffset);
    }

    private void drawCrabs(Graphics graphics, int xLvlOffset) {
        for (Crab crab : curLevel.getCrabs())
            if (crab.isActive()) {

                graphics.drawImage(crabArr[crab.getState()][crab.getAnimIndex()], (int) crab.getHitbox().x - xLvlOffset - CRAB_DRAWOFFSET_X + crab.flipX(),
                        (int) crab.getHitbox().y - CRAB_DRAWOFFSET_Y, CRAB_WIDTH * crab.flipW(), CRAB_HEIGHT, null);

//				crab.drawHitbox(graphics, xLvlOffset);
//				crab.drawAttackBox(graphics, xLvlOffset);
            }
    }

    private void drawSharks(Graphics graphics, int xLvlOffset) {
        for (Shark shark : curLevel.getSharks())
            if (shark.isActive()) {

                graphics.drawImage(sharkArr[shark.getState()][shark.getAnimIndex()], (int) shark.getHitbox().x - xLvlOffset - SHARK_DRAWOFFSET_X + shark.flipX(),
                        (int) shark.getHitbox().y - SHARK_DRAWOFFSET_Y, SHARK_WIDTH * shark.flipW(), SHARK_HEIGHT, null);

//				shark.drawHitbox(graphics, xLvlOffset);
//				shark.drawAttackBox(graphics, xLvlOffset);
            }
    }

    /**
     * Check if Player has attacked Enemy
     *
     * @param attackBox Player Attack hitbox
     */
    public void checkEnemyHit(Rectangle2D.Float attackBox) {
        for (Crab crab : curLevel.getCrabs())
            if (crab.isActive() && !crab.dying)
                if (attackBox.intersects(crab.getHitbox())) {
                    crab.hurt(10);
                    if (crab.dying) {
                        increaseLogValue(KILLED_CRABS);
                        increaseLogValue(AMOUNT_OF_KILLED_ENEMIES);
                    }
                    return;
                }

        for (Shark shark : curLevel.getSharks())
            if (shark.isActive() && !shark.dying)
                if (attackBox.intersects(shark.getHitbox())) {
                    shark.hurt(10);
                    if (shark.dying) {
                        increaseLogValue(KILLED_SHARKS);
                        increaseLogValue(AMOUNT_OF_KILLED_ENEMIES);
                    }
                    return;
                }
    }

    /**
     * Load enemy animation sprites as Sub Images
     */
    private void loadEnemyImgs() {
        crabArr = getImgArr(LoadSave.GetSpriteAtlas(LoadSave.CRAB_SPRITES), 9, 5, CRAB_WIDTH_DEFAULT, CRAB_HEIGHT_DEFAULT);
        sharkArr = getImgArr(LoadSave.GetSpriteAtlas(LoadSave.SHARK_SPRITES), 8, 5, SHARK_WIDTH_DEFAULT, SHARK_HEIGHT_DEFAULT);
    }

    private BufferedImage[][] getImgArr(BufferedImage atlas, int xSize, int ySize, int spriteW, int spriteH) {
        BufferedImage[][] tempArr = new BufferedImage[ySize][xSize];
        for (int j = 0; j < tempArr.length; j++)
            for (int i = 0; i < tempArr[j].length; i++)
                tempArr[j][i] = atlas.getSubimage(i * spriteW, j * spriteH, spriteW, spriteH);
        return tempArr;
    }

    public void resetAllEnemies() {
        for (Crab crab : curLevel.getCrabs())
            crab.resetEnemy();
        for (Shark shark : curLevel.getSharks())
            shark.resetEnemy();
    }

    public Level getCurLevel() {
        return curLevel;
    }

    /**
     * Increase log counter right in Info Class
     *
     * @param logType Type of action
     */
    public void increaseLogValue(int logType) {
        playing.getGameInfo().increaseLog(logType);
    }
}

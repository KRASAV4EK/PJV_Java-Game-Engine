package objects;

import static utils.Constants.ObjectConstants.BOX;
import static utils.Constants.Tiles.GAME_SCALE;

public class GameContainer extends GameObject {
	/**
	 * Class for usable immovable boxes and barrels
	 */
	public GameContainer(int x, int y, int objType) {
		super(x, y, objType);
		createHitbox();
	}

	private void createHitbox() {
		if (objType == BOX) {
			initHitbox(25, 18);

			xDrawOffset = (int) (7 * GAME_SCALE);
			yDrawOffset = (int) (12 * GAME_SCALE);

		} else { // Barrel
			initHitbox(23, 25);
			xDrawOffset = (int) (8 * GAME_SCALE);
			yDrawOffset = (int) (5 * GAME_SCALE);
		}

		// Correct of position for better showing on the floor
		hitbox.y += yDrawOffset + (int) (GAME_SCALE * 2);
		hitbox.x += xDrawOffset / 2;
	}

	/**
	 * Update box or barrel animation according to Player attack
	 */
	public void update() {
		if (doAnimation)
			updateAnimationTick();
	}
}

package objects;

import static utils.Constants.ObjectConstants.*;
import static utils.Constants.Tiles.GAME_SCALE;

public class Potion extends GameObject {
	private float hoverOffset; // Offset for hover effect
	private int maxHoverOffset, hoverDir = 1;

	/**
	 * Class for usable immovable potions
	 */
	public Potion(int x, int y, int objType) {
		super(x, y, objType);

		initHitbox(POTION_SPRITE_WIDTH, POTION_SPRITE_HEIGHT);

		xDrawOffset = DRAW_OFFSET_X;
		yDrawOffset = DRAW_OFFSET_Y;

		maxHoverOffset = (int) (10 * GAME_SCALE);
	}

	/**
	 * Update animation
	 **/
	public void update() {
		updateAnimationTick();
		updateHover();
	}

	/**
	 * Update hover position
	 */
	private void updateHover() {
		hoverOffset += (0.075f * GAME_SCALE * hoverDir);

		if (hoverOffset >= maxHoverOffset) // If get maximum height then go Down
			hoverDir = -1;
		else if (hoverOffset < 0) // Else go Up
			hoverDir = 1;

		hitbox.y = y + hoverOffset; // Update hitbox
	}
}

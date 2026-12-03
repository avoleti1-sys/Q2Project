import java.awt.Color;
import java.awt.Graphics;

// Draws an apple at the given position.
public class Apple {
	// Store the locations of five regular apples and five rotten apples.
	private int[] redAppleX = new int[5];
	private int[] redAppleY = new int[5];
	private int[] greenAppleX = new int[5];
	private int[] greenAppleY = new int[5];
	private int[] badAppleX = new int[5];
	private int[] badAppleY = new int[5];

	// Pick random positions for all the apples when the game is created.
	public Apple() {
		for (int i = 0; i < redAppleX.length; i++) {
			redAppleX[i] = (int) (Math.random() * 749);
			redAppleY[i] = 19 + (int) (Math.random() * 532);
			badAppleX[i] = (int) (Math.random() * 749);
			badAppleY[i] = 19 + (int) (Math.random() * 532);
			greenAppleX[i] = (int) (Math.random() * 749);
			greenAppleY[i] = 19 + (int) (Math.random() * 532);
		}
	}

	// Draw every regular apples and rotten apple.
	public void drawApples(Graphics g) {
		for (int i = 0; i < redAppleX.length; i++) {
			drawRedApple(g, redAppleX[i], redAppleY[i]);
			drawBadApple(g, badAppleX[i], badAppleY[i]);
			drawGreenApple(g, greenAppleX[i], greenAppleY[i]);
		}
	}

	// Draw a red apple with its stem, leaf, and highlight.
	public void drawRedApple(Graphics g, int x, int y) {
		//draw the body
		g.setColor(new Color(235, 74, 56));
		g.fillOval(x, y, 20, 30);
		g.fillOval(x + 14, y, 20, 30);

		//draw the stem
		g.setColor(new Color(150, 75, 0));
		g.fillRect(x + 15, y - 8, 4, 12);
	}

	// Draw a red apple with its stem, leaf, and highlight.
	public void drawGreenApple(Graphics g, int x, int y) {
		//draw the body
		g.setColor(new Color(120,219,77));
		g.fillOval(x, y, 20, 30);
		g.fillOval(x + 14, y, 20, 30);

		//draw the stem
		g.setColor(new Color(150, 75, 0));
		g.fillRect(x + 15, y - 8, 4, 12);
	}


	// Draw a rotten apple with brown coloring and spots.
	public void drawBadApple(Graphics g, int x, int y){
		//draw the body
		g.setColor(new Color(101, 67, 33));
		g.fillOval(x, y, 20, 30);
		g.fillOval(x + 14, y, 20, 30);

		//draw the stem
		g.setColor(new Color(150, 75, 0));
		g.fillRect(x + 15, y - 8, 4, 12);
    }

	// Return one coordinate for a regular or rotten apple.
	public int getAppleX(int index, boolean rotten) {
		if (rotten) {
			return badAppleX[index];
		}
		return redAppleX[index];
	}

	public int getAppleY(int index, boolean rotten) {
		if (rotten) {
			return badAppleY[index];
		}
		return redAppleY[index];
	}

	// Give the eaten apple a new random position.
	public void moveApple(int index, boolean rotten) {
		int x = (int) (Math.random() * 749);
		int y = 19 + (int) (Math.random() * 532);
		if (rotten) {
			if (x == badAppleX[index] && y == badAppleY[index]) {
				x = (x + 1) % 749;
			}
			badAppleX[index] = x;
			badAppleY[index] = y;
		} else {
			if (x == redAppleX[index] && y == redAppleY[index]) {
				x = (x + 1) % 749;
			}
			redAppleX[index] = x;
			redAppleY[index] = y;
		}
	}

}

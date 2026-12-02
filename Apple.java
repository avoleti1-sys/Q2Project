import java.awt.Color;
import java.awt.Graphics;

// Draws an apple at the given position.
public class Apple {
	// Store the locations of five regular apples and five rotten apples.
	private int[] appleX = new int[5];
	private int[] appleY = new int[5];
	private int[] badAppleX = new int[5];
	private int[] badAppleY = new int[5];

	// Pick random positions for all the apples when the game is created.
	public Apple() {
		for (int i = 0; i < appleX.length; i++) {
			appleX[i] = (int) (Math.random() * 749);
			appleY[i] = 19 + (int) (Math.random() * 532);
			badAppleX[i] = (int) (Math.random() * 749);
			badAppleY[i] = 19 + (int) (Math.random() * 532);
		}
	}

	// Draw every regular apple and rotten apple.
	public void drawApples(Graphics g) {
		for (int i = 0; i < appleX.length; i++) {
			drawApple(g, appleX[i], appleY[i]);
			drawBadApple(g, badAppleX[i], badAppleY[i]);
		}
	}

	// Draw a red apple with its stem, leaf, and highlight.
	public void drawApple(Graphics g, int x, int y) {
		// Stem and leaf 
		g.setColor(new Color(105, 65, 35));
		g.fillRect(x + 12, y - 9, 4, 14);

		g.setColor(new Color(55, 145, 55));
		int[] leafX = {x + 15, x + 27, x + 25, x + 16};
		int[] leafY = {y - 6, y - 12, y - 5, y - 2};
		g.fillPolygon(leafX, leafY, 4);
		g.setColor(new Color(35, 105, 40));
		g.drawLine(x + 16, y - 3, x + 25, y - 9);

		// apple body
		g.setColor(new Color(205, 25, 35));
		g.fillOval(x, y, 20, 25);
		g.fillOval(x + 14, y, 20, 25);
		int[] bodyX = {x + 3, x + 30, x + 26, x + 17, x + 7};
		int[] bodyY = {y + 14, y + 14, y + 27, y + 32, y + 27};
		g.fillPolygon(bodyX, bodyY, 5);

		// red highlight
		g.setColor(new Color(255, 115, 115));
		g.fillOval(x + 6, y + 6, 4, 10);
	}


	// Draw a rotten apple with brown coloring and spots.
	public void drawBadApple(Graphics g, int x, int y){
        // stem and leaves
		g.setColor(new Color(75, 48, 30));
		g.fillRect(x + 12, y - 8, 4, 12);
		g.setColor(new Color(105, 105, 45));
		int[] leafX = {x + 15, x + 25, x + 28, x + 19};
		int[] leafY = {y - 5, y - 10, y - 3, y - 1};
		g.fillPolygon(leafX, leafY, 4);
		g.setColor(new Color(72, 76, 35));
		g.drawLine(x + 16, y - 3, x + 26, y - 8);

		// The apple body 
		g.setColor(new Color(112, 91, 43));
		g.fillOval(x, y, 20, 25);
		g.fillOval(x + 14, y, 20, 25);
		int[] bodyX = {x + 3, x + 30, x + 26, x + 17, x + 7};
		int[] bodyY = {y + 14, y + 14, y + 27, y + 32, y + 27};
		g.fillPolygon(bodyX, bodyY, 5);

		// rotten spots
		g.setColor(new Color(73, 67, 35));
		g.fillOval(x + 5, y + 7, 7, 5);
		g.fillOval(x + 19, y + 5, 8, 7);
		g.fillOval(x + 14, y + 19, 11, 7);
		g.setColor(new Color(145, 119, 57));
		g.fillOval(x + 6, y + 18, 5, 4);
		g.setColor(new Color(54, 63, 34));
		g.fillOval(x + 23, y + 14, 3, 3);
    }

	// Return one coordinate for a regular or rotten apple.
	public int getAppleX(int index, boolean rotten) {
		if (rotten) {
			return badAppleX[index];
		}
		return appleX[index];
	}

	public int getAppleY(int index, boolean rotten) {
		if (rotten) {
			return badAppleY[index];
		}
		return appleY[index];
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
			if (x == appleX[index] && y == appleY[index]) {
				x = (x + 1) % 749;
			}
			appleX[index] = x;
			appleY[index] = y;
		}
	}

}

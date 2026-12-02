import java.awt.Color;
import java.awt.Graphics;

public class Player1 {
	// Segment 0 is the head; each index stores one segment's position.
	private int[] segmentX;
	private int[] segmentY;
	private int directionX;
	private int directionY = 0;
	private int segmentSize = 30;
	private Color snakeColor;

	// Set up a snake with a starting position, direction, and color.
	public Player1(int startX, int startY, int directionX, Color snakeColor) {
		this.directionX = directionX;
		this.snakeColor = snakeColor;
		segmentX = new int[4];
		segmentY = new int[4];
		for (int i = 0; i < segmentX.length; i++) {
			segmentX[i] = startX - i * directionX * segmentSize;
			segmentY[i] = startY;
		}
	}

	// Set the direction, ignoring a turn directly back into the snake's body.
	public void setDirection(int x, int y) {
		if (x == -directionX && y == -directionY) {
            return;
        }
		directionX = x;
		directionY = y;
	}

	// Move the head and make each body segment follow the one ahead of it.
	public void move() {
		int nextX = segmentX[0] + directionX * segmentSize;
		int nextY = segmentY[0] + directionY * segmentSize;

		// Keep the snake inside the 800-by-600 game area.
		if (nextX < 0 || nextX + segmentSize > 800 || nextY < 0 || nextY + segmentSize > 600) {
			return;
		}

		for (int i = segmentX.length - 1; i > 0; i--) {
			segmentX[i] = segmentX[i - 1];
			segmentY[i] = segmentY[i - 1];
		}
		segmentX[0] = nextX;
		segmentY[0] = nextY;
	}

	// Check whether the head touches an apple, move it, and return its point value.
	public int checkAppleEat(Apple apples) {
		for (int i = 0; i < 5; i++) {
			int appleX = apples.getAppleX(i, false);
			int appleY = apples.getAppleY(i, false);
			if (segmentX[0] < appleX + 34 && segmentX[0] + segmentSize > appleX
					&& segmentY[0] < appleY + 32 && segmentY[0] + segmentSize > appleY) {
				apples.moveApple(i, false);
				return 1;
			}
		}

		for (int i = 0; i < 5; i++) {
			int appleX = apples.getAppleX(i, true);
			int appleY = apples.getAppleY(i, true);
			if (segmentX[0] < appleX + 34 && segmentX[0] + segmentSize > appleX
					&& segmentY[0] < appleY + 32 && segmentY[0] + segmentSize > appleY) {
				apples.moveApple(i, true);
				return -1;
			}
		}
		return 0;
	}

	// Draw this snake's body segments and eyes on the head.
	public void draw(Graphics g) {
		g.setColor(snakeColor);
		for (int i = 0; i < segmentX.length; i++)
			g.fillRect(segmentX[i], segmentY[i], segmentSize, segmentSize);

		int eyeX = 6;
		if (directionX == 1) {
			eyeX = 17;
		}
		g.setColor(new Color(255, 255, 255));
		g.fillOval(segmentX[0] + eyeX, segmentY[0] + 6, 7, 7);
		g.fillOval(segmentX[0] + eyeX, segmentY[0] + 17, 7, 7);
		g.setColor(new Color(0, 0, 0));
		g.fillOval(segmentX[0] + eyeX + 2, segmentY[0] + 8, 3, 3);
		g.fillOval(segmentX[0] + eyeX + 2, segmentY[0] + 19, 3, 3);
	}


	// Increase the snake's length by copying its positions into larger arrays.
	public void grow() {
		int[] newX = new int[segmentX.length + 1];
		int[] newY = new int[segmentY.length + 1];

		// Copy the current segment positions.
		for (int i =0; i < segmentX.length; i++ ){
			newX[i] = segmentX[i];
			newY[i] = segmentY[i];
		}

		// Place the added segment behind the current tail.
		int tail = segmentX.length - 1;
		newX[newX.length - 1] = 2 * segmentX[tail] - segmentX[tail - 1];
		newY[newY.length - 1] = 2 * segmentY[tail] - segmentY[tail - 1];

		// Use the larger arrays for the snake's body.
		segmentX = newX;
		segmentY = newY;

	}

	//checks the location of the head
	public int getHeadX() {
		return segmentX[0];
	}

	public int getHeadY() {
		return segmentY[0];
	}


    
}

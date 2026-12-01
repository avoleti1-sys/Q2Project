import java.awt.Color;
import java.awt.Graphics;

public class Player2 {
	// Segment 0 is the head; the snake starts on the right side moving right.
	private int[] segmentX = {670, 640, 610, 580};
	private int[] segmentY = {450, 450, 450, 450};
	private int directionX = 1;
	private int directionY = 0;
	private int segmentSize = 30;

	// Change direction unless the new direction points directly backward.
	public void setDirection(int x, int y) {
		if (x == -directionX && y == -directionY) {
			return;
		}
		directionX = x;
		directionY = y;
	}

	// Move the head and shift the other segments to follow it.
	public void move() {
		int nextX = segmentX[0] + directionX * segmentSize;
		int nextY = segmentY[0] + directionY * segmentSize;

		// Keep the snake inside the game area.
		if (nextX < 0 || nextX + segmentSize > 800
				|| nextY < 0 || nextY + segmentSize > 600) {
			return;
		}

		for (int i = segmentX.length - 1; i > 0; i--) {
			segmentX[i] = segmentX[i - 1];
			segmentY[i] = segmentY[i - 1];
		}
		segmentX[0] = nextX;
		segmentY[0] = nextY;
	}

	// Draw the red body segments and eyes on the head.
	public void draw(Graphics g) {
		g.setColor(new Color(190, 35, 35));
		for (int i = 0; i < segmentX.length; i++) {
			g.fillRect(segmentX[i], segmentY[i], segmentSize, segmentSize);
		}

		g.setColor(new Color(255, 255, 255));
		g.fillOval(segmentX[0] + 17, segmentY[0] + 6, 7, 7);
		g.fillOval(segmentX[0] + 17, segmentY[0] + 17, 7, 7);
		g.setColor(new Color(0, 0, 0));
		g.fillOval(segmentX[0] + 19, segmentY[0] + 8, 3, 3);
		g.fillOval(segmentX[0] + 19, segmentY[0] + 19, 3, 3);
	}
}

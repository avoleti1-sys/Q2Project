import java.awt.Color;
import java.awt.Graphics;

public class Player1 {
	// Segment 0 is the head; each index stores one segment's position.
	private int[] segmentX = {100, 130, 160, 190};
	private int[] segmentY = {100, 100, 100, 100};
	// The snake starts moving left, one 30-pixel segment at a time.
	private int directionX = -1;
	private int directionY = 0;
	private int segmentSize = 30;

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

	// Draw the green body segments and eyes on the head.
	public void draw(Graphics g) {
		g.setColor(new Color(20, 120, 45));
		for (int i = 0; i < segmentX.length; i++)
			g.fillRect(segmentX[i], segmentY[i], segmentSize, segmentSize);

		g.setColor(new Color(255, 255, 255));
		g.fillOval(segmentX[0] + 6, segmentY[0] + 6, 7, 7);
		g.fillOval(segmentX[0] + 6, segmentY[0] + 17, 7, 7);
		g.setColor(new Color(0, 0, 0));
		g.fillOval(segmentX[0] + 8, segmentY[0] + 8, 3, 3);
		g.fillOval(segmentX[0] + 8, segmentY[0] + 19, 3, 3);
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

		//new tail
		newX[newX.length - 1] = segmentX[segmentX.length - 1];
		newY[newY.length - 1] = segmentY[segmentY.length - 1];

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

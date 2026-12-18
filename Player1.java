import java.awt.Color;
import java.awt.Graphics;

public class Player1 {
	// Segment 0 is the head
	private int[] segmentX;
	private int[] segmentY;
	private int directionX;
	private int directionY = 0;
	private int segmentSize = 30;
	private Color snakeColor;

	// constructor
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

	// sets the direction of the snake
	public void setDirection(int x, int y) {
		//doesnt allow snake to turn into itself
		if (x == -directionX && y == -directionY) {
            return;
        }
		directionX = x;
		directionY = y;
	}

	// move head fowards and have each body part follow
	public void move() {
		int nextX = segmentX[0] + directionX * segmentSize;
		int nextY = segmentY[0] + directionY * segmentSize;

		// keeps snake in boundaries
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

	// checks whether snake is touching apple
	public int checkAppleEat(Apple apples) {
		//checks for red apple
		for (int i = 0; i < 5; i++) {
			int appleX = apples.getAppleX(i, false, false);
			int appleY = apples.getAppleY(i, false, false);
			if (segmentX[0] < appleX + 34 && segmentX[0] + segmentSize > appleX && segmentY[0] < appleY + 32 && segmentY[0] + segmentSize > appleY) {
				apples.moveApple(i, false, false);
				return 1;
			}
		}
		//checks for rotten apple
		for (int i = 0; i < 4; i++) {
			int appleX = apples.getAppleX(i, true, false);
			int appleY = apples.getAppleY(i, true, false);
			if (segmentX[0] < appleX + 34 && segmentX[0] + segmentSize > appleX && segmentY[0] < appleY + 32 && segmentY[0] + segmentSize > appleY) {
				apples.moveApple(i, true, false);
				return -1;
			}
		}
		//checks for green apple
		for (int i = 0; i < 1; i++) {
			int greenAppleX = apples.getAppleX(i, false, true);
			int greenAppleY = apples.getAppleY(i, false, true);
			if (segmentX[0] < greenAppleX + 34 && segmentX[0] + segmentSize > greenAppleX && segmentY[0] < greenAppleY + 32 && segmentY[0] + segmentSize > greenAppleY) {
				apples.moveApple(i, false, true);
				return 2;
			}
		}
		return 0;
	}

	// draws entire snake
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


	//increase snakes length
	public void grow() {
		int[] newX = new int[segmentX.length + 1];
		int[] newY = new int[segmentY.length + 1];

		// Copy the current segment positions.
		for (int i =0; i < segmentX.length; i++ ){
			newX[i] = segmentX[i];
			newY[i] = segmentY[i];
		}

		// add another segment behind the tail
		int tail = segmentX.length - 1;
		newX[newX.length - 1] = 2 * segmentX[tail] - segmentX[tail - 1];
		newY[newY.length - 1] = 2 * segmentY[tail] - segmentY[tail - 1];

		//makes a new array for the longer snake
		segmentX = newX;
		segmentY = newY;

	}

	// returns x and y position of snakes head
	public int getHeadX() {
		return segmentX[0];
	}

	public int getHeadY() {
		return segmentY[0];
	}

	public int getBodyX(int segment){
		return segmentX[segment];
	}

	public int getBodyY(int segment){
		return segmentY[segment];
	}

	//returns the segment length of the snake
	public int getSegmentLengthX(){
		return segmentX.length;
	}

	public int getSegmentLengthY(){
		return segmentY.length;
	}


    
}

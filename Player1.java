import java.awt.Color;
import java.awt.Graphics;

public class Player1 {
	private int[] segmentX = {100, 130, 160, 190};
	private int[] segmentY = {100, 100, 100, 100};
	private int directionX = -1;
	private int directionY = 0;
	private int segmentSize = 30;

	public void setDirection(int x, int y) {
		if (x == -directionX && y == -directionY) {
            return;
        }
		directionX = x;
		directionY = y;
	}

	public void move() {
		int nextX = segmentX[0] + directionX * segmentSize;
		int nextY = segmentY[0] + directionY * segmentSize;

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


    public void grow() {
		//new arrays +1
		int[] newX = new int[segmentX.length + 1];
		int[] newY = new int[segmentY.length + 1];

		//replaces the old segments
		for (int i =0; i < segmentX.length; i++ ){
			newX[i] = segmentX[i];
			newY[i] = segmentY[i];
		}

		//replaces the old array
		segmentX = newX;
		segmentY = newY;

	}



    
}

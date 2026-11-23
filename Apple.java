import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

// Draws an apple at the given position.
public class Apple {
	private int[] appleX = new int[5];
	private int[] appleY = new int[5];
	private int[] badAppleX = new int[5];
	private int[] badAppleY = new int[5];

	public Apple() {
		for (int i = 0; i < appleX.length; i++) {
			appleX[i] = (int) (Math.random() * 749);
			appleY[i] = 19 + (int) (Math.random() * 532);
			badAppleX[i] = (int) (Math.random() * 749);
			badAppleY[i] = 19 + (int) (Math.random() * 532);
		}
	}

	public void drawApples(Graphics g) {
		for (int i = 0; i < appleX.length; i++) {
			drawApple(g, appleX[i], appleY[i]);
			drawBadApple(g, badAppleX[i], badAppleY[i]);
		}
	}

	public void drawApple(Graphics g, int x, int y) {
		Graphics2D smallApple = (Graphics2D) g.create();
		smallApple.translate(x * 0.35, y * 0.35);
		smallApple.scale(0.65, 0.65);
		g = smallApple;

		// Stem and leaf 
		g.setColor(new Color(105, 65, 35));
		g.fillRect(x + 19, y - 14, 6, 21);

		g.setColor(new Color(55, 145, 55));
		int[] leafX = {x + 23, x + 42, x + 39, x + 25};
		int[] leafY = {y - 9, y - 19, y - 7, y - 3};
		g.fillPolygon(leafX, leafY, 4);
		g.setColor(new Color(35, 105, 40));
		g.drawLine(x + 25, y - 5, x + 38, y - 14);

		// apple body
		g.setColor(new Color(205, 25, 35));
		g.fillOval(x, y, 30, 39);
		g.fillOval(x + 21, y, 30, 39);
		int[] bodyX = {x + 5, x + 46, x + 40, x + 26, x + 11};
		int[] bodyY = {y + 22, y + 22, y + 42, y + 49, y + 42};
		g.fillPolygon(bodyX, bodyY, 5);

		// red highlight
		g.setColor(new Color(255, 115, 115));
		g.fillOval(x + 9, y + 10, 6, 15);
		smallApple.dispose();
	}


    public void drawBadApple(Graphics g, int x, int y){
		Graphics2D smallApple = (Graphics2D) g.create();
		smallApple.translate(x * 0.35, y * 0.35);
		smallApple.scale(0.65, 0.65);
		g = smallApple;

        // stem and leaves
		g.setColor(new Color(75, 48, 30));
		g.fillRect(x + 19, y - 12, 6, 19);
		g.setColor(new Color(105, 105, 45));
		int[] leafX = {x + 23, x + 39, x + 43, x + 29};
		int[] leafY = {y - 7, y - 16, y - 5, y - 1};
		g.fillPolygon(leafX, leafY, 4);
		g.setColor(new Color(72, 76, 35));
		g.drawLine(x + 25, y - 4, x + 40, y - 12);

		// The apple body 
		g.setColor(new Color(112, 91, 43));
		g.fillOval(x, y, 30, 39);
		g.fillOval(x + 21, y, 30, 39);
		int[] bodyX = {x + 5, x + 46, x + 40, x + 26, x + 11};
		int[] bodyY = {y + 22, y + 22, y + 42, y + 49, y + 42};
		g.fillPolygon(bodyX, bodyY, 5);

		// rotten spots
		g.setColor(new Color(73, 67, 35));
		g.fillOval(x + 7, y + 11, 11, 8);
		g.fillOval(x + 30, y + 8, 13, 10);
		g.fillOval(x + 21, y + 29, 17, 11);
		g.setColor(new Color(145, 119, 57));
		g.fillOval(x + 10, y + 27, 8, 6);
		g.setColor(new Color(54, 63, 34));
		g.fillOval(x + 35, y + 21, 4, 4);
		smallApple.dispose();
    }
}

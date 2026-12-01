import java.awt.Color;
import java.awt.Graphics;

public class Flower {
	// Position and colors used to draw this flower.
	private int x;
	private int y;
	private Color petals;
	private Color center;

	// Save the flower's position and colors.
	public Flower(int x, int y, Color petals, Color center) {
		this.x = x;
		this.y = y;
		this.petals = petals;
		this.center = center;
	}

	// Draw the stem, leaves, petals, and center.
	public void draw(Graphics g) {
		g.setColor(new Color(48, 125, 55));
		g.drawLine(x, y + 5, x, y + 35);
		g.drawLine(x, y + 22, x - 8, y + 16);
		g.drawLine(x, y + 27, x + 8, y + 21);

		g.setColor(petals);
		g.fillOval(x - 12, y - 8, 10, 10);
		g.fillOval(x + 2, y - 8, 10, 10);
		g.fillOval(x - 8, y - 15, 10, 10);
		g.fillOval(x - 2, y - 15, 10, 10);
		g.fillOval(x - 5, y - 3, 10, 10);
		g.setColor(center);
		g.fillOval(x - 4, y - 9, 8, 8);
	}
}

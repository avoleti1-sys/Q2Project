import java.awt.Color;
import java.awt.Graphics;

public class Player2 {
	public void draw(Graphics g) {
		// Draw Player 2 as a red snake, with its head at the right.
		g.setColor(new Color(190, 35, 35));
		g.fillRoundRect(580, 450, 30, 30, 8, 8);
		g.fillRoundRect(610, 450, 30, 30, 8, 8);
		g.fillRoundRect(640, 450, 30, 30, 8, 8);
		g.fillRoundRect(670, 450, 30, 30, 8, 8);

		g.setColor(Color.WHITE);
		g.fillOval(687, 456, 7, 7);
		g.fillOval(687, 467, 7, 7);
		g.setColor(Color.BLACK);
		g.fillOval(689, 458, 3, 3);
		g.fillOval(689, 469, 3, 3);
	}
}

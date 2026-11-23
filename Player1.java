import java.awt.Color;
import java.awt.Graphics;

public class Player1 {
	public void draw(Graphics g) {
		// Draw Player 1 as a green snake, with its head at the left.
		g.setColor(new Color(20, 120, 45));
		g.fillRoundRect(100, 100, 30, 30, 8, 8);
		g.fillRoundRect(130, 100, 30, 30, 8, 8);
		g.fillRoundRect(160, 100, 30, 30, 8, 8);
		g.fillRoundRect(190, 100, 30, 30, 8, 8);

		g.setColor(Color.WHITE);
		g.fillOval(106, 106, 7, 7);
		g.fillOval(106, 117, 7, 7);
		g.setColor(Color.BLACK);
		g.fillOval(108, 108, 3, 3);
		g.fillOval(108, 119, 3, 3);
	}
}

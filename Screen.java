import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

// Displays the game and forwards keyboard input to SnakeGame.
public class Screen extends JPanel implements KeyListener {
	// SnakeGame handles game state; flowers and meadow are screen decorations.
	private SnakeGame game;
	private Flower[] flowers;

	// Set up the game, decorative flowers, and keyboard listener.
	public Screen() {
		setLayout(null);
		setFocusable(true);
		game = new SnakeGame();
		flowers = new Flower[5];
		flowers[0] = new Flower(85, 125, new Color(255, 255, 255), new Color(245, 205, 70));
		flowers[1] = new Flower(205, 535, new Color(255, 220, 235), new Color(245, 190, 55));
		flowers[2] = new Flower(365, 295, new Color(255, 255, 255), new Color(245, 205, 70));
		flowers[3] = new Flower(535, 530, new Color(255, 220, 235), new Color(245, 190, 55));
		flowers[4] = new Flower(700, 165, new Color(255, 255, 255), new Color(245, 205, 70));
		addKeyListener(this);
	}

	@Override
	public Dimension getPreferredSize() {
		return new Dimension(800, 600);
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		drawMeadow(g);
		// Draw each flower, then ask SnakeGame to draw its current screen.
		for (Flower flower : flowers) {
			flower.draw(g);
		}
		game.draw(g);
	}

	// Draw the grass background.
	private void drawMeadow(Graphics g) {
		g.setColor(new Color(105, 178, 87));
		g.fillRect(0, 0, 800, 600);
		g.setColor(new Color(116, 187, 94));
		g.fillOval(-110, 90, 520, 250);
		g.fillOval(370, 265, 600, 260);
		g.setColor(new Color(95, 168, 79));
		g.fillOval(110, 370, 500, 260);
		g.fillOval(560, -120, 360, 330);
	}

	@Override
	public void keyPressed(KeyEvent e) {
		// Pass the pressed key to the game logic and redraw the screen.
		game.handleKeyPress(e.getKeyCode());
		repaint();
	}

	@Override
	public void keyReleased(KeyEvent e) {}

	@Override
	public void keyTyped(KeyEvent e) {}

	public void animate() {
		while (true) {
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				break;
			}
			// Update game state, then repaint to show the latest positions.
			game.update();
			repaint();
		}
	}
}

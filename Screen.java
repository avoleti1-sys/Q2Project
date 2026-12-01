import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Dimension;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

// Displays the game and forwards keyboard input to SnakeGame.
public class Screen extends JPanel implements KeyListener {
	// SnakeGame handles the game state and drawing.
	private SnakeGame game;

	// Create the game and register this panel to receive key presses.
	public Screen() {
		setLayout(null);
		setFocusable(true);
		game = new SnakeGame();
		addKeyListener(this);
	}

	@Override
	public Dimension getPreferredSize() {
		return new Dimension(800, 600);
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		game.draw(g);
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

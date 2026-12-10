import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Dimension;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;


public class Screen extends JPanel implements KeyListener {
	private SnakeGame game;

	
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
		//checks for keys pressed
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
			// update game to check for collisions
			game.update();
			repaint();
		}
	}
}

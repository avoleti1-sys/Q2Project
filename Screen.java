import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;


// This class creates and draws a rainy day scene on a JPanel
public class Screen extends JPanel implements KeyListener {


	private Apple apple;
	private boolean gameOn = false;
	private boolean gameOff = true;
    


	// Constructor that initializes a Screen object
	public Screen() {
        setLayout(null);
        setFocusable(true);
	    apple = new Apple();
	    addKeyListener(this);
	}
	
	// JPanel method that sets the size of the JPanel
	@Override
	public Dimension getPreferredSize() {
		//Sets the size of the panel
		return new Dimension(800,600);
	}


	// JPanel method that invokes methods that draw on the JPanel
	@Override
	public void paintComponent(Graphics g){
		super.paintComponent(g);
		drawMeadow(g);
		
		if (gameOff) {
			g.setColor(new Color(35, 85, 43));
			g.setFont(new Font("Arial", Font.BOLD, 48));
			g.drawString("Snake", 335, 220);
			g.setFont(new Font("Arial", Font.PLAIN, 20));
			g.drawString("Instructions", 285, 290);
			g.drawString("Press the space bar to start", 275, 340);
		} else if (gameOn) {
			apple.drawApples(g);
		}
		
	}

	// draws a meadow with some flowers
	private void drawMeadow(Graphics g) {
		// Keep grass under the entire play area so the snake can travel anywhere.
		g.setColor(new Color(105, 178, 87));
		g.fillRect(0, 0, 800, 600);

		// grass
		g.setColor(new Color(116, 187, 94));
		g.fillOval(-110, 90, 520, 250);
		g.fillOval(370, 265, 600, 260);
		g.setColor(new Color(95, 168, 79));
		g.fillOval(110, 370, 500, 260);
		g.fillOval(560, -120, 360, 330);

		// draws 5 flowers
		drawFlower(g, 85, 125, new Color(255, 255, 255), new Color(245, 205, 70));
		drawFlower(g, 205, 535, new Color(255, 220, 235), new Color(245, 190, 55));
		drawFlower(g, 365, 295, new Color(255, 255, 255), new Color(245, 205, 70));
		drawFlower(g, 535, 530, new Color(255, 220, 235), new Color(245, 190, 55));
		drawFlower(g, 700, 165, new Color(255, 255, 255), new Color(245, 205, 70));
	}

    //method to draw a flower
	private void drawFlower(Graphics g, int x, int y, Color petals, Color center) {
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




	public void keyPressed(KeyEvent e) {
		if (e.getKeyCode() == 32 && gameOff) {
			gameOn = true;
			gameOff = false;
			repaint();
		}
	}

	public void keyReleased(KeyEvent e) {}

	public void keyTyped(KeyEvent e) {}

	// Method runs continuously to simulate object movement
	public void animate(){
		while(true){
			//wait for .01 second
			try {
			    Thread.sleep(10);
			} catch(InterruptedException ex) {
			    Thread.currentThread().interrupt();
			}
			
			// Add move methods here


			//repaint the graphics drawn
			repaint();
		}


	}
	
	
	
}

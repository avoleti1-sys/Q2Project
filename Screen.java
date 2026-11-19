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
		
		if (gameOff) {
			g.setColor(new Color(235, 245, 220));
			g.fillRect(0, 0, 800, 600);
			g.setColor(new Color(45, 105, 50));
			g.setFont(new Font("Arial", Font.BOLD, 48));
			g.drawString("Snake", 335, 220);
			g.setFont(new Font("Arial", Font.PLAIN, 20));
			g.drawString("Instructions", 285, 290);
			g.drawString("Press the space bar to start", 275, 340);
		} else if (gameOn) {
			apple.drawApples(g);
		}
		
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

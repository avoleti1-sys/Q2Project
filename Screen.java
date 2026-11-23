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
	private Flower[] flowers;
	private Player1 player1;
	private Player2 player2;
	private boolean gameOn = false;
	private boolean gameOff = true;
    


	// Constructor that initializes a Screen object
	public Screen() {
        setLayout(null);
        setFocusable(true);
	    apple = new Apple();
	    player1 = new Player1();
	    player2 = new Player2();
	    flowers = new Flower[5];
	    flowers[0] = new Flower(85, 125, new Color(255, 255, 255), new Color(245, 205, 70));
	    flowers[1] = new Flower(205, 535, new Color(255, 220, 235), new Color(245, 190, 55));
	    flowers[2] = new Flower(365, 295, new Color(255, 255, 255), new Color(245, 205, 70));
	    flowers[3] = new Flower(535, 530, new Color(255, 220, 235), new Color(245, 190, 55));
	    flowers[4] = new Flower(700, 165, new Color(255, 255, 255), new Color(245, 205, 70));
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
			g.setFont(new Font("Arial", Font.BOLD, 64));
			g.drawString("Snake", 320, 115);
			g.setFont(new Font("Arial", Font.PLAIN, 20));
			g.drawString("Instructions", 344, 205);
			g.setFont(new Font("Arial", Font.PLAIN, 16));
			g.drawString("Player 1: move with W, A, S, D", 289, 245);
			g.drawString("Player 2: move with the arrow keys", 278, 272);
			g.drawString("Eat a regular apple to gain 1 point.", 276, 299);
			g.drawString("Eat a rotten apple to lose 1 point.", 278, 326);
			g.drawString("Play for 30 seconds, the highest score wins", 253, 353);
			g.drawString("Press the space bar to start", 293, 405);
		} else if (gameOn) {
			apple.drawApples(g);
			player1.draw(g);
			player2.draw(g);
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


		//for each loop that draws the flowers
		for (Flower flower : flowers) {
			flower.draw(g);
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

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;


import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;


// This class creates and draws a rainy day scene on a JPanel
public class Screen extends JPanel{


	// Apple stores and draws the normal and rotten apple arrays.
	private Apple apple;


	// Constructor that initializes a Screen object
	public Screen() {
        setLayout(null);
        setFocusable(true);
		


	// Create the apples once so their random positions stay fixed.
	apple = new Apple();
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
		
		// draw the rain
		apple.drawApples(g);
		
	}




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

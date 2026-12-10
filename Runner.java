import javax.swing.JFrame;


public class Runner {
	public static void main( String[] args ){
		JFrame frame = new JFrame("Snake Game");
		
		Screen panel = new Screen();
		frame.add(panel);
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.pack();
		frame.setVisible(true);


		panel.animate();
			
	}
}

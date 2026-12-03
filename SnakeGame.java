import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;

// Stores the game state and runs the game logic.
public class SnakeGame {
	// Game objects and current timer, scores, and game state.
	private Apple apples;
	private Flower[] flowers;
	private Player1 player1;
	private Player1 player2;
	private StopWatch watch;
	private int timeRemaining;
	private int player1Score;
	private int player2Score;
	private boolean gameOn;
	private boolean gameOff;
	private boolean gameEnded;
	

	// Create the game objects and set the game to its start screen.
	public SnakeGame() {
		apples = new Apple();
		flowers = new Flower[5];
		flowers[0] = new Flower(85, 125, new Color(255, 255, 255), new Color(245, 205, 70));
		flowers[1] = new Flower(205, 535, new Color(255, 220, 235), new Color(245, 190, 55));
		flowers[2] = new Flower(365, 295, new Color(255, 255, 255), new Color(245, 205, 70));
		flowers[3] = new Flower(535, 530, new Color(255, 220, 235), new Color(245, 190, 55));
		flowers[4] = new Flower(700, 165, new Color(255, 255, 255), new Color(245, 205, 70));
		player1 = new Player1(100, 100, -1, new Color(20, 120, 45));
		player2 = new Player1(670, 450, 1, new Color(190, 35, 35));
		watch = new StopWatch();
		timeRemaining = 30;
		player1Score = 0;
		player2Score = 0;
		gameOn = false;
		gameOff = true;
		gameEnded = false;
	}

	// Start the game with Space, or set a player's direction from a key code.
	public void handleKeyPress(int keyCode) {
		if (keyCode == 32 && gameOff && !gameEnded) {
			gameOn = true;
			gameOff = false;
			timeRemaining = 30;
			watch.start();
		} else if (gameOn) {
			if (keyCode == 87) {
				player1.setDirection(0, -1);
			} else if (keyCode == 65) {
				player1.setDirection(-1, 0);
			} else if (keyCode == 83) {
				player1.setDirection(0, 1);
			} else if (keyCode == 68) {
				player1.setDirection(1, 0);
			} else if (keyCode == 38) {
				player2.setDirection(0, -1);
			} else if (keyCode == 37) {
				player2.setDirection(-1, 0);
			} else if (keyCode == 40) {
				player2.setDirection(0, 1);
			} else if (keyCode == 39) {
				player2.setDirection(1, 0);
			}
		}
	}



	//check if both snakes collided
	public void checkSnakeCollision(){
	for (int i = 0; i < player1.getSegmentLengthX(); i++)
		for (int j = 0; j < player2.getSegmentLengthX(); j++){
			int x1 = player1.getBodyX(i);
			int y1 = player1.getBodyY(i);
			int x2 = player2.getBodyX(j);
			int y2 = player2.getBodyY(j);

			if (x1 < x2 + 30 && x1 + 30 > x2 && y1 < y2 + 30 && y1 + 30 > y2){
				gameOn = false;
				gameOff = true;
				gameEnded = true;
			}
		}

	}

	// Update the countdown and move both snakes while the game is running.
	public void update() {
		if (!gameOn) {
			return;
		}

		if (watch.hasTimePassed(30)) {
			timeRemaining = 0;
			gameOn = false;
			gameOff = true;
			gameEnded = true;
			
		}

		for (int second = 1; second < 30; second++) {
			if (watch.hasTimePassed(second)) {
				timeRemaining = 30 - second;
			} else {
				break;
			}
		}

		player1.move();
		player2.move();
		checkSnakeCollision();

		int points = player1.checkAppleEat(apples);
		if (points != 0) {
			player1.grow();
			player1Score += points;
		}

		points = player2.checkAppleEat(apples);
		if (points != 0) {
			player2.grow();
			player2Score += points;
		}
	}

	// Draw the start screen, game elements and timer, and end screen
	public void draw(Graphics g) {
		drawMeadow(g);
		if (gameEnded) {
			g.setColor(new Color(0, 0, 0));
			g.fillRect(0, 0, 800, 600);
			return;
		}

		for (Flower flower : flowers) {
			flower.draw(g);
		}

		if (gameOff) {
			g.setColor(new Color(35, 85, 43));
			g.setFont(new Font("Arial", Font.BOLD, 64));
			g.drawString("Snake", 320, 115);
			g.setFont(new Font("Arial", Font.PLAIN, 20));
			g.drawString("Instructions", 344, 205);
			g.setFont(new Font("Arial", Font.PLAIN, 16));
			g.drawString("Green snake: move with W, A, S, D", 280, 245);
			g.drawString("Red snake: move with the arrow keys", 280, 272);
			g.drawString("Eat a regular apple to gain 1 point.", 276, 299);
			g.drawString("Eat a rotten apple to lose 1 point.", 278, 326);
			g.drawString("Play for 30 seconds, the highest score wins", 253, 353);
			g.drawString("Press the space bar to start", 293, 405);
		} else if (gameOn) {
			apples.drawApples(g);
			player1.draw(g);
			player2.draw(g);
			g.setColor(new Color(0, 0, 0));
			g.setFont(new Font("Arial", Font.BOLD, 24));
			g.drawString("Time: " + timeRemaining, 20, 35);
			g.drawString("Green Score: " + player1Score, 20, 65);
			g.drawString("Red Score: " + player2Score, 20, 95);
		}
	}

	// Draw the grass background behind the flowers and game objects.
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
}

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;

// Stores the game state and runs the game logic.
public class SnakeGame {
	// Game objects and current timer, scores, and game state.
	private Apple apples;
	private Player1 player1;
	private Player2 player2;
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
		player1 = new Player1();
		player2 = new Player2();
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
	}

	// Draw the start screen, game elements and timer, and end screen
	public void draw(Graphics g) {
		if (gameEnded) {
			g.setColor(new Color(0, 0, 0));
			g.fillRect(0, 0, 800, 600);
		} else if (gameOff) {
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
}

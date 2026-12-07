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
	private boolean level1on;
	private boolean level2on;
	private boolean level3on;
	private boolean transition1on;
	private boolean transition2on;
	private boolean startscreenon;
	private boolean endScreenon;
	private int currentLevel;
	private int levelStartScore1;
	private int levelStartScore2;
	private int lastLevelWinner;
	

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
		level1on = false;
		level2on = false;
		level3on = false;
		transition1on = false;
		transition2on = false;
		startscreenon = true;
		endScreenon = false;
		currentLevel = 0;
		levelStartScore1 = 0;
		levelStartScore2 = 0;
		lastLevelWinner = 0;
	}

	// Start the game with Space, or set a player's direction from a key code.
	public void handleKeyPress(int keyCode) {
		if (keyCode == 32 && startscreenon) {
			startLevel(1);
		} else if (keyCode == 32 && transition1on) {
			startLevel(2);
		} else if (keyCode == 32 && transition2on) {
			startLevel(3);
		} else if (level1on || level2on || level3on) {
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
	for (int i = 0; i < player1.getSegmentLengthX(); i++) {
		for (int j = 0; j < player2.getSegmentLengthX(); j++) {
			int x1 = player1.getBodyX(i);
			int y1 = player1.getBodyY(i);
			int x2 = player2.getBodyX(j);
			int y2 = player2.getBodyY(j);

			if (x1 < x2 + 30 && x1 + 30 > x2 && y1 < y2 + 30 && y1 + 30 > y2){
				finishLevel();
				return;
			}
		}
	}

	}

	//reset everything to start the next level
	private void startLevel(int level) {
		level1on = level == 1;
		level2on = level == 2;
		level3on = level == 3;
		transition1on = false;
		transition2on = false;
		startscreenon = false;
		currentLevel = level;
		player1 = new Player1(100, 100, -1, new Color(20, 120, 45));
		player2 = new Player1(670, 450, 1, new Color(190, 35, 35));
		player1Score = 0;
		player2Score = 0;
		levelStartScore1 = 0;
		levelStartScore2 = 0;
		timeRemaining = 30;
		watch.start();
	}

	// end the current level and decide which player won
	private void finishLevel() {
		if (!(level1on || level2on || level3on)) {
			return;
		}

		int levelPoints1 = player1Score - levelStartScore1;
		int levelPoints2 = player2Score - levelStartScore2;
		if (levelPoints1 > levelPoints2) {
			lastLevelWinner = 1;
		} else if (levelPoints2 > levelPoints1) {
			lastLevelWinner = 2;
		} else {
			lastLevelWinner = 0;
		}

		level1on = false;
		level2on = false;
		level3on = false;
		if (currentLevel == 1) {
			transition1on = true;
		} else if (currentLevel == 2) {
			transition2on = true;
		} else {
			endScreenon = true;
		}
	}

	private String getLastLevelWinnerText() {
		if (lastLevelWinner == 1) {
			return "Player 1 won level " + currentLevel;
		} else if (lastLevelWinner == 2) {
			return "Player 2 won level " + currentLevel;
		}
		return "Level " + currentLevel + " was a tie";
	}

	// update timer and move players
	public void update() {
		if (!(level1on || level2on || level3on)) {
			return;
		}

		if (watch.hasTimePassed(30)) {
			timeRemaining = 0;
			finishLevel();
			return;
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
		if (!(level1on || level2on || level3on)) {
			return;
		}

		int points = player1.checkAppleEat(apples);
		if (points != 0) {
			if (points > 0) {
				player1.grow();
			}
			player1Score += points;
		}

		points = player2.checkAppleEat(apples);
		if (points != 0) {
			if (points > 0) {
				player2.grow();
			}
			player2Score += points;
		}
	}

	// Draw the start screen, game elements and timer, and end screen
	public void draw(Graphics g) {
		drawMeadow(g);
		if (endScreenon) {
			g.setColor(new Color(0, 0, 0));
			g.fillRect(0, 0, 800, 600);
			g.setColor(new Color(255, 255, 255));
			g.setFont(new Font("Arial", Font.BOLD, 36));
			g.drawString("Game Over", 315, 250);
			g.setFont(new Font("Arial", Font.PLAIN, 24));
			String winner;
			if (player1Score > player2Score){
				winner = "Player 1 wins";
			} else if (player2Score > player1Score){
				winner = "Player 2 wins";
			} else {
				winner = "Both players tied";
			}
			g.drawString(winner, 310, 300);
			return;
		}

		if (transition1on || transition2on) {
			g.setColor(new Color(0, 0, 0));
			g.fillRect(0, 0, 800, 600);
			g.setColor(new Color(255, 255, 255));
			g.setFont(new Font("Arial", Font.BOLD, 32));
			g.drawString(getLastLevelWinnerText(), 200, 250);
			g.setFont(new Font("Arial", Font.PLAIN, 22));
			g.drawString("Press Space to start level " + (currentLevel + 1), 220, 310);
			return;
		}

		for (Flower flower : flowers) {
			flower.draw(g);
		}

		if (startscreenon) {
			g.setColor(new Color(35, 85, 43));
			g.setFont(new Font("Arial", Font.BOLD, 64));
			drawCenteredText(g, "Snake", 400, 105);
			g.setFont(new Font("Arial", Font.PLAIN, 20));
			drawCenteredText(g, "Instructions", 400, 190);
			g.setFont(new Font("Arial", Font.PLAIN, 16));
			drawCenteredText(g, "Green snake: move with W, A, S, D", 400, 235);
			drawCenteredText(g, "Red snake: move with the arrow keys", 400, 265);
			drawCenteredText(g, "Eat a regular apple to gain 1 point.", 400, 310);
			drawCenteredText(g, "Eat a rotten apple to lose 1 point.", 400, 340);
			drawCenteredText(g, "Each level lasts 30 seconds or ends when the snakes collide.", 400, 385);
			g.setFont(new Font("Arial", Font.BOLD, 20));
			drawCenteredText(g, "Press Space to start", 400, 455);
		} else if (level1on || level2on || level3on) {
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

	private void drawCenteredText(Graphics g, String text, int centerX, int y) {
		int textWidth = g.getFontMetrics().stringWidth(text);
		g.drawString(text, centerX - textWidth / 2, y);
	}

	// draw the background depending on which level
	private void drawMeadow(Graphics g) {
		if (level2on) {
			//draws desert background for level 2
			g.setColor(new Color(222, 184, 112));
			g.fillRect(0, 0, 800, 600);
			g.setColor(new Color(235, 199, 130));
			g.fillOval(-110, 310, 520, 250);
			g.fillOval(370, 265, 600, 260);
			g.setColor(new Color(210, 164, 91));
			g.fillOval(110, 405, 500, 260);
			g.fillOval(560, 350, 360, 330);
			g.setColor(new Color(255, 218, 90));
			g.fillOval(665, 45, 70, 70);
			//draws cactus
			g.setColor(new Color(41, 122, 65));
			g.fillRect(127, 415, 20, 82);
			g.fillRect(109, 439, 30, 12);
			g.fillRect(135, 458, 30, 12);
			g.fillRect(397, 455, 20, 82);
			g.fillRect(379, 479, 30, 12);
			g.fillRect(405, 498, 30, 12);
			g.fillRect(662, 270, 20, 82);
			g.fillRect(644, 294, 30, 12);
			g.fillRect(670, 313, 30, 12);
			return;
		} else if (level3on){
			//draws the ice slab background for level 3
			g.setColor(new Color(167, 218, 240));
			g.fillRect(0, 0, 800, 600);
			g.setColor(new Color(220, 243, 255));
			g.fillRect(0, 0, 245, 190);
			g.fillRect(275, 0, 210, 190);
			g.fillRect(515, 0, 285, 190);
			g.fillRect(0, 220, 245, 170);
			g.fillRect(275, 220, 210, 170);
			g.fillRect(515, 220, 285, 170);
			g.fillRect(0, 420, 245, 180);
			g.fillRect(275, 420, 210, 180);
			g.fillRect(515, 420, 285, 180);
			return;
		}

		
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

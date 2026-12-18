import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;


public class SnakeGame {
	
	private Apple apples;
	private Flower[] flowers;
	private Player1 player1;
	private Player1 player2;
	private StopWatch watch;
	private StopWatch player1TurnWatch = new StopWatch();
	private StopWatch player2TurnWatch = new StopWatch();
	private int player1NextDirectionX, player1NextDirectionY;
	private int player2NextDirectionX, player2NextDirectionY;
	private boolean player1TurnPending, player2TurnPending;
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
	private int level1Winner;
	private int level2Winner;
	private int level3Winner;

	//constructor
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

	public void keyPress(int keyCode) {
		//space key starts or restarts the game
		if (keyCode == 32 && endScreenon) {
			restartGame();
		} else if (keyCode == 32 && startscreenon) {
			startLevel(1);
		} else if (keyCode == 32 && transition1on) {
			startLevel(2);
		} else if (keyCode == 32 && transition2on) {
			startLevel(3);
		} else if (level1on || level2on || level3on) {
			//wasd and arrow keys control each snake
			if (keyCode == 87) {
				setDirection(player1, 0, -1, true);
			} else if (keyCode == 65){
				setDirection(player1, -1, 0, true);
			} else if (keyCode == 83) {
				setDirection(player1, 0, 1, true);
			} else if (keyCode == 68) {
				setDirection(player1, 1, 0, true);
			} else if (keyCode == 38){
				setDirection(player2, 0, -1, false);
			} else if (keyCode == 37) {
				setDirection(player2, -1, 0, false);
			} else if (keyCode == 40){
				setDirection(player2, 0, 1, false);
			} else if (keyCode == 39) {
				setDirection(player2, 1, 0, false);
			} else if (keyCode == 57) {
				//test key for skipping levels
				testKey();
			}
		}
	}

	private void restartGame() {
		apples = new Apple();
		level1Winner = 0;
		level2Winner = 0;
		level3Winner = 0;
		lastLevelWinner = 0;
		startLevel(1);
	}

	private void setDirection(Player1 player, int x, int y, boolean greenPlayer) {
		if (currentLevel != 3) {
			player.setDirection(x, y);
			return;
		}

		if (greenPlayer) {
			if (!player1TurnPending) {
				player1NextDirectionX = x;
				player1NextDirectionY = y;
				player1TurnPending = true;
				player1TurnWatch.start();
			}
		} else {
			if (!player2TurnPending) {
				player2NextDirectionX = x;
				player2NextDirectionY = y;
				player2TurnPending = true;
				player2TurnWatch.start();
			}
		}
	}

	private void testKey(){
		if (level1on){
			finishLevel();
			startLevel(2);
		} else if (level2on){
			finishLevel();
			startLevel(3);
		} else if (level3on) {
			finishLevel();

		}
	}

	//check if both snakes collided
	public void checkCollision(){
		for (int i = 0; i < player1.getSegmentLengthX(); i++) {
			for (int j = 0; j < player2.getSegmentLengthX(); j++) {
				int x1 = player1.getBodyX(i);
				int y1 = player1.getBodyY(i);
				int x2 = player2.getBodyX(j);
				int y2 = player2.getBodyY(j);

				if (x1 < x2 + 30 && x1 + 30 > x2 && y1 < y2 + 30 && y1 + 30 > y2) {
					finishLevel();
					return;
				}
			}
		}
	}

	//reset everything to start the next level
	private void startLevel(int level) {
		level1on = false;
		level2on = false;
		level3on = false;
		if (level == 1) {
			level1on = true;
		} else if (level == 2) {
			level2on = true;
		} else if (level == 3) {
			level3on = true;
		}
		transition1on = false;
		transition2on = false;
		startscreenon = false;
		endScreenon = false;
		currentLevel = level;
		player1 = new Player1(100, 100, -1, new Color(20, 120, 45));
		player2 = new Player1(670, 450, 1, new Color(190, 35, 35));
		player1Score = 0;
		player2Score = 0;
		levelStartScore1 = 0;
		levelStartScore2 = 0;
		timeRemaining = 30;
		player1TurnPending = false;
		player2TurnPending = false;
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


		
		if (currentLevel == 1) {
			level1Winner = lastLevelWinner;
		} else if (currentLevel == 2) {
			level2Winner = lastLevelWinner;
		} else {
			level3Winner = lastLevelWinner;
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

	private String winnerText() {
		if (lastLevelWinner == 1) {
			return "Green snake won level " + currentLevel;
		} else if (lastLevelWinner == 2) {
			return "Red snake won level " + currentLevel;
		}
		return "Level " + currentLevel + " was a tie";
	}

	// update timer and move players
	public void update() {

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

		if (level3on && player1TurnPending && player1TurnWatch.hasTimePassed(0.15)) {
			player1.setDirection(player1NextDirectionX, player1NextDirectionY);
			player1TurnPending = false;
		}
		if (level3on && player2TurnPending && player2TurnWatch.hasTimePassed(0.15)) {
			player2.setDirection(player2NextDirectionX, player2NextDirectionY);
			player2TurnPending = false;
		}

		player1.move();
		player2.move();
		checkCollision();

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

	
	public void draw(Graphics g) {
		drawBackground(g);
		//draws end screen 
		if (endScreenon) {
			g.setColor(new Color(0, 0, 0));
			g.fillRect(0, 0, 800, 600);
			g.setColor(new Color(255, 255, 255));
			g.setFont(new Font("Arial", Font.BOLD, 36));
			g.drawString("Game Over", 315, 115);
			g.setFont(new Font("Arial", Font.BOLD, 24));
			g.drawString("Level Winners", 315, 180);
			g.setFont(new Font("Arial", Font.PLAIN, 20));
			String result1;
			if (level1Winner == 1) {
				result1 = "Green snake won";
			} else if (level1Winner == 2) {
				result1 = "Red snake won";
			} else {
				result1 = "Tie";
			}
			String result2;
			if (level2Winner == 1) {
				result2 = "Green snake won";
			} else if (level2Winner == 2) {
				result2 = "Red snake won";
			} else {
				result2 = "Tie";
			}
			String result3;
			if (level3Winner == 1) {
				result3 = "Green snake won";
			} else if (level3Winner == 2) {
				result3 = "Red snake won";
			} else {
				result3 = "Tie";
			}
			g.drawString("Level 1: " + result1, 300, 235);
			g.drawString("Level 2: " + result2, 300, 280);
			g.drawString("Level 3: " + result3, 300, 325);
			g.setFont(new Font("Arial", Font.PLAIN, 20));
			g.drawString("Press Space to play again", 280, 400);
			return;
		}

		//draws transition screen 
		if (transition1on || transition2on) {
			g.setColor(new Color(0, 0, 0));
			g.fillRect(0, 0, 800, 600);
			g.setColor(new Color(255, 255, 255));
			g.setFont(new Font("Arial", Font.BOLD, 32));
			g.drawString(winnerText(), 200, 250);
			g.setFont(new Font("Arial", Font.PLAIN, 22));
			g.drawString("Press Space to start level " + (currentLevel + 1), 220, 310);
			return;
		}

		//draws start screen
		if (startscreenon) {
			g.setColor(new Color(35, 85, 43));
			g.setFont(new Font("Arial", Font.BOLD, 64));
			g.drawString("Snake", 320, 105);
			g.setFont(new Font("Arial", Font.PLAIN, 20));
			g.drawString("Instructions", 344, 190);
			g.setFont(new Font("Arial", Font.PLAIN, 16));
			g.drawString("Green snake: move with W, A, S, D", 280, 235);
			g.drawString("Red snake: move with the arrow keys", 280, 265);
			g.drawString("Eat a regular apple to gain 1 point.", 276, 310);
			g.drawString("Eat a rotten apple to lose 1 point.", 278, 340);
			g.drawString("Each level lasts 30 seconds or ends when the snakes collide.", 120, 385);
			g.setFont(new Font("Arial", Font.BOLD, 20));
			g.drawString("Press Space to start", 320, 455);
		} else if (level1on || level2on || level3on) { //draws apples, players, scores, and time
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

	// draw the background depending on which level
	private void drawBackground(Graphics g) {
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
		for (Flower flower : flowers) {
			flower.draw(g);
		}
	}
}

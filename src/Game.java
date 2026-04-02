import java.awt.Color;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

import edu.princeton.cs.introcs.StdDraw;

public class Game {
	private Player player;
	private ArrayList<Balls> balls = new ArrayList<Balls>();
	private int score;
	private int highscore;

	public Game() {
		this.player = new Player(0.025, 0.01);
		balls.add(new Balls(0.025, 0.01, 0.005));
		balls.add(new Balls(0.025, 0.01, 0.005));
		balls.add(new Balls(0.025, 0.01, 0.005));
		score = 0;
		highscore = 0;
	}

	public void updateBalls() {
		for(Balls ball: balls) {
			ball.updateBallVelocity();

			for(Balls otherBall: balls) {
				if(ball != otherBall) {
					double distance = Math.sqrt(Math.pow(ball.getPositionX() - otherBall.getPositionX(), 2) + Math.pow(ball.getPositionY() - otherBall.getPositionY(), 2));
					if(distance < ball.getRadius() * 2) {
						ball.setVelocityX(-ball.getVelocityX());
						ball.setVelocityY(-ball.getVelocityY());
					}
				}
			}
		}
	}

	public int getScore() {
		return this.score;
	}
	
	public void setScore(int newScore) {
		this.score = newScore;
	}

	public int getHighscore() {
		return this.highscore;
	}

	public void setHighscore(int newHighscore) {
		this.highscore = newHighscore;
	}

	public static void main(String[] args) {
		
		StdDraw.enableDoubleBuffering();
		
		long startTime = System.currentTimeMillis();
		long deltaTime = System.currentTimeMillis();
		
		while (true) {
			
			StdDraw.clear();
			boolean lose = false;
			for(int i = 0; i < totalBalls; i++) {
				
			
				ballPositionX[i] = ballPositionX[i] + bxv[i];
				ballPositionY[i] = ballPositionY[i] + bYv[i];
				if(ballPositionX[i] + r > 1 || ballPositionX[i] - r < 0) { 
					bxv[i] = -bxv[i];
				}
				if(ballPositionY[i] + r > 1 || ballPositionY[i] - r < 0) { 
					bYv[i] = -bYv[i];
				}
				for(int j = 0; j < totalBalls; j++) {
					if(i != j) {
						double d = Math.sqrt(Math.pow(ballPositionX[i] - ballPositionX[j], 2) + Math.pow(ballPositionY[i] - ballPositionY[j], 2));
						if(d < 2 * r) {
							bxv[i] = -bxv[i];
							bYv[i] = -bYv[i];
						}
					}
				}
				
				double d = Math.sqrt(Math.pow(ballPositionX[i] - positionX, 2) + Math.pow(ballPositionY[i] - positionY, 2));
				if(d < 2 * r) {
					c = true;
				}
			}
			
			if(c) {
				totalBalls = 3;
				for(int i = 0; i < totalBalls; i++) {
					ballPositionX[i] = Math.random();
					ballPositionY[i] = Math.random();
					bxv[i] = Math.random() * (uv - lv) + lv;
					bYv[i] = Math.random() * (uv - lv) + lv;
					s = 0;
					startTime = System.currentTimeMillis();
					deltaTime = System.currentTimeMillis();
					positionX = 0.5;
					positionY = 0.5;
				}
				
				
			}
			
			if(StdDraw.isKeyPressed(KeyEvent.VK_W)) {
				positionY = positionY + positionMove;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_S)) {
				positionY = positionY - positionMove;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_A)) {
				positionX = positionX - positionMove;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_D)) {
				positionX = positionX + positionMove;
			}
			
			if(positionX > 1) {
				positionX = 1;
			}
			if(positionX < 0) {
				positionX = 0;
			}
			if(positionY > 1) {
				positionY = 1;
			}
			if(positionY < 0) {
				positionY = 0;
			}
			
			long now = System.currentTimeMillis();
			if(now > startTime + 1000) {
				s++;
				if(s > hs) {
					hs = s;
				}
				startTime = now;
			}
			
			if(now > deltaTime + 10000) {
				totalBalls++;
				double[] ballXnew = new double[totalBalls];
				double[] ballYnew = new double[totalBalls];
				double[] ballXVnew = new double[totalBalls];
				double[] ballYVnew = new double[totalBalls];
				for(int i = 0; i < totalBalls - 1; i++) {
					ballXnew[i] = ballPositionX[i];
					ballYnew[i] = ballPositionY[i];
					ballXVnew[i] = bxv[i];
					ballYVnew[i] = bYv[i];
				}
				ballXnew[totalBalls-1] = Math.random();
				ballYnew[totalBalls-1] = Math.random();
				ballXVnew[totalBalls-1] = Math.random() * (uv - lv) + lv;
				ballYVnew[totalBalls-1] = Math.random() * (uv - lv) + lv;
				ballPositionX = ballXnew;
				ballPositionY = ballYnew;
				bxv = ballXVnew;
				bYv = ballYVnew;
				deltaTime = now;
			}
			StdDraw.setPenColor(Color.red);
			for(int i = 0; i < totalBalls; i++) {
				StdDraw.filledCircle(ballPositionX[i], ballPositionY[i], r);
			}
			
			StdDraw.setPenColor(Color.black);
			StdDraw.filledCircle(positionX, positionY, r);
			StdDraw.text(0.5, 0.1, "Score: " + s + " High Score: " + hs);
			
			StdDraw.show();
			StdDraw.pause(10);
			
		}
	}
}

package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.util.Observable;

import model.GameModel;
import model.ScoreSystem;
import model.TilesC;

/**
 * Questa classe rappresenta la view del gioco.
 */
public class GameScreen implements Screen {

	private GameModel gameM;
	private LevelManager levelManager;
	private PlayerManager playerManager;
	private EnemyManager enemyManager;
	private BubbleManager bubbleManager;
	private EnemiesProjectileManager enemiesProjectileManager;
	private PowerUpManager powerUpManager;

	/**
	 * Costruttore della classe.
	 * @param gameM
	 */
	public GameScreen(GameModel gameM) {
		this.gameM = gameM;

		this.levelManager = new LevelManager();
		// later we will change the level so we will need a levelModel brugh

		this.playerManager = new PlayerManager(gameM.getPlayerModel()); // devo passargli player model

		this.enemyManager = new EnemyManager(); // posso non passare EnemiesMapping perché lo importo direttamente

		this.bubbleManager = new BubbleManager();

		this.enemiesProjectileManager = new EnemiesProjectileManager();

		this.powerUpManager = new PowerUpManager();

		try {

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	/**
	 * Preso dal Panel
	 */

	/**
	 * Metodo per aggiornare lo schermo con i dati aggiornati del model.
	 */
	@Override
	public void update(Observable o, Object arg) {}

	/**
	 * Called by the gamePanel, this method will call the draw methods inside the managers so on the app there will be the images.
	 */

	/**
	 * Metodo per disegnare lo schermo del gioco.
	 */
	@Override
	public void drawPanel(Graphics2D g2, GamePanel gamePanel) {

		levelManager.drawBlocks(g2);
		playerManager.drawPlayer(g2);
		enemyManager.drawEnemies(g2);
		bubbleManager.drawBubbles(g2);
		enemiesProjectileManager.drawEnemiesProjectile(g2);
		powerUpManager.drawPowerUps(g2);

		drawScore(g2);
		drawLevelIndex(g2);
	}

	/**
	 * Metodo per disegnare il punteggio della partita attuale.
	 * @param g2
	 */
	public void drawScore(Graphics2D g2) {
		g2.setFont(new Font("Showcard Gothic Regular", Font.PLAIN , 42));
		//g2.setFont(new Font("Fixedsys Regular", Font.BOLD , 42));
		String score = "SCORE:" + String.valueOf(ScoreSystem.getScore());
	    int x = 728; // Starting x-coordinate
	    int y = 100; // Starting y-coordinate
	    int spacing = 40; // Spacing between characters

	    for (char c : score.toCharArray()) {
	    	g2.setColor(Color.BLACK);
	        // Draw the text with offsets to create a border effect
	        g2.drawString(String.valueOf(c), x - 1, y);
	        g2.drawString(String.valueOf(c), x + 1, y);
	        g2.drawString(String.valueOf(c), x, y - 1);
	        g2.drawString(String.valueOf(c), x, y + 1);

	        // Draw the actual text in the desired color
	        g2.setColor(Color.WHITE);
	        g2.drawString(String.valueOf(c), x, y);
	        y += spacing; // Move down for the next character
	    }
	}

	/**
	 * Metodo per disegnare il livello della partita attuale.
	 * @param g2
	 */
	public void drawLevelIndex(Graphics2D g2) {
		g2.setFont(new Font("Showcard Gothic Regular", Font.PLAIN , 42));
		String level = null;
		if (TilesC.getCurrentLevelData().equals(TilesC.getLevelonedata())) {
			level = "LV:1";
		}
		else if (TilesC.getCurrentLevelData().equals(TilesC.getLeveltwodata())) {
			level = "LV:2";
		}
		else if (TilesC.getCurrentLevelData().equals(TilesC.getLevelthreedata())) {
			level = "LV:3";
		}
		else if (TilesC.getCurrentLevelData().equals(TilesC.getLevelfourdata())) {
			level = "LV:4";
		}
		else if (TilesC.getCurrentLevelData().equals(TilesC.getLevelfivedata())) {
			level = "LV:5";
		}
		else if (TilesC.getCurrentLevelData().equals(TilesC.getLevelsixdata())) {
			level = "LV:6";
		}
		else if (TilesC.getCurrentLevelData().equals(TilesC.getLevelsevendata())) {
			level = "LV:7";
		}
		else if (TilesC.getCurrentLevelData().equals(TilesC.getLeveleightdata())) {
			level = "LV:8";
		}

	    int x = 10; // Starting x-coordinate
	    int y = 100; // Starting y-coordinate
	    int spacing = 40; // Spacing between characters

	    for (char c : level.toCharArray()) {
	    	g2.setColor(Color.BLACK);
	        // Draw the text with offsets to create a border effect
	        g2.drawString(String.valueOf(c), x - 1, y);
	        g2.drawString(String.valueOf(c), x + 1, y);
	        g2.drawString(String.valueOf(c), x, y - 1);
	        g2.drawString(String.valueOf(c), x, y + 1);

	        // Draw the actual text in the desired color
	        g2.setColor(Color.WHITE);
	        g2.drawString(String.valueOf(c), x, y);
	        y += spacing; // Move down for the next character
	    }
	}

	/**
	 * Metodo che restituisce il view del Player.
	 * @return
	 */
	public PlayerManager getPlayerManager() {
		return playerManager;
	}

	/**
	 * Metodo che restituisce il view dei nemici.
	 * @return
	 */
	public EnemyManager getEnemyManager() {
		return enemyManager;
	}

	/**
	 * Metodo che restituisce il view delle bolle.
	 * @return
	 */
	public BubbleManager getBubbleManager() {
		return bubbleManager;
	}

	/**
	 * Metodo che restituisce il view dei proiettili nemici.
	 * @return
	 */
	public EnemiesProjectileManager getEnemiesProjectileManager() {
		return enemiesProjectileManager;
	}

	/**
	 * Metodo che restituisce il view dei powerUps.
	 * @return
	 */
	public PowerUpManager getPowerUpManager() {
		return powerUpManager;
	}
}

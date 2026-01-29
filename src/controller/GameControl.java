package controller;

import model.Bubble;
import model.Enemy;
import model.GameModel;
import model.GameOverModel;
import model.GameWonModel;
import model.MenuModel;
import model.PowerUp;
import model.Rum;
import model.SettingModel;
import view.GamePanel;
import view.GameWindow;

/**
 * Questa classe rappresenta il Controller.
 */
public class GameControl implements Runnable{

	Thread gameThread;

	private GameWonModel gameWonModel;
	private GameOverModel gameOverModel;
	private SettingModel settingModel;

	private MenuModel menuModel;
	private GameModel gameModel;
	private GameWindow gameWindow;
	private GamePanel gamePanel;

	private KeyManager keyManager = KeyManager.getInstance();

	/**
	 * Costruttore della classe.
	 * @param menuModel
	 * @param settingModel
	 * @param gameWonModel
	 * @param gameOverModel
	 * @param gameWindow
	 * @param gamePanel
	 */
	public GameControl(MenuModel menuModel, SettingModel settingModel, GameWonModel gameWonModel, GameOverModel gameOverModel, GameWindow gameWindow, GamePanel gamePanel) {

		this.gameWindow = gameWindow;
		this.gamePanel = gamePanel;

		this.menuModel = menuModel;
		this.gameWonModel = gameWonModel;
		this.gameOverModel = gameOverModel;
		this.settingModel = settingModel;


		// Per avere la leaderboard disegnata inizialmente nel menu appena si apre il gioco
		gamePanel.getMenuScreen().updateLeaderboard(DataManager.getDataList());

		// Per aggiungere menuScreen come osservatore di menuModel
		menuModel.addObserver(gamePanel.getMenuScreen());

		settingModel.addObserver(gamePanel.getSettingScreen());

		gameWonModel.addObserver(gamePanel.getGameWonScreen());

		gameOverModel.addObserver(gamePanel.getGameOverScreen());

		// Per aggiungere keyManager come Listener di gamePanel
		gamePanel.addKeyListener(keyManager);
		//gamePanel.getSettingScreen().addKeyManager(keyManager);

		keyManager.addMenuM(menuModel);
		keyManager.addSettingM(settingModel);
		keyManager.addGameWonM(gameWonModel);
		keyManager.addGameOverM(gameOverModel);


		keyManager.addGamePanel(gamePanel);
		keyManager.addGameControl(this);
	}

	/**
	 * Crea una nuova partita.
	 */
	public void linkNewGameModel() {

		DataManager.saveSingleDataOfPlayer(settingModel.getPlayerNickname(), "PG");
		// Creo una nuova istanza del gameModel
		gameModel = new GameModel();
		// Crea un nuovo gameScreen
		gamePanel.addNewGameScreen(gameModel);
		// Collego il nuovo Player al playerManager
		gamePanel.getGameScreen().getPlayerManager().changeToNewPlayerModel(gameModel.getPlayerModel());
		// Aggiungo il playerManager come osservatore del nuovo player(Model)
		gameModel.getPlayerModel().addObserver(gamePanel.getGameScreen().getPlayerManager());
		// Cambio il keyListener al nuovo gameModel
		keyManager.addGameM(gameModel);
	}

	/**
	 * Collega l'osservatore dei powerUp a ogni modello di PowerUp.
	 */
	private void linkPowerUpsObservers() {
		for (PowerUp powerUp : GameModel.getPowerUps()) {
			if (!(powerUp.countObservers()==1)) {
				powerUp.addObserver(gamePanel.getGameScreen().getPowerUpManager());
			}
		}
	}

	/**
	 * Collega l'osservatore dei proiettili nemici a ogni modello di proiettile nemico.
	 */
	private void linkEnemiesProjectileObservers() {
		for (Rum rum: GameModel.getRums()) {
			if (!(rum.countObservers()==1)) {
				rum.addObserver(gamePanel.getGameScreen().getEnemiesProjectileManager());
			}
		}
	}

	// Aggiungo l'unica view enemyManager a tutti i nemici presenti attualmente nella lista dei nemici
	/**
	 * Collega l'osservatore dei nemici a ogni modello di nemico.
	 */
	public void linkEnemiesObservers() {
		for (Enemy enemy : GameModel.getEnemies()) {
			if (!(enemy.countObservers()==1)) {
				enemy.addObserver(gamePanel.getGameScreen().getEnemyManager());
			}
		}
	}

	/**
	 * Collega l'osservatore delle bolle a ogni modello di bolla.
	 */
	public void linkBubblesObservers() {
		// Possibile concurrent exception quindi uso una copia
		for (Bubble bubble : GameModel.getBubbles()) {
			if (!(bubble.countObservers()==1)) {
				bubble.addObserver(gamePanel.getGameScreen().getBubbleManager());
			}
		}
	}

	/**
	 * Fa cominciare il Thread.
	 */
	public void gameThreadStart()
	{
		gameThread = new Thread(this); // PASSING GAMEPANEL CLASS TO THE THREAD CONSTRUCTOR TO INSTANTIATE A THREAD
		gameThread.start(); // .START CALLS THE RUN METHOD OF RUNNABLE
	}

	/**
	 * Fa cominciare il loop del gioco.
	 */
	@Override
	public void run() {
		double timeOfFrame = 1000000000 / gameWindow.getFPS();
		double delta = 0;
		long lastFrame = System.nanoTime();
		long currentFrame;
		long timer = 0;
		int drawCounter = 0;

		while (gameThread != null)
		{
			currentFrame = System.nanoTime();
			delta += (currentFrame - lastFrame) / timeOfFrame;
			timer += (currentFrame - lastFrame);
			lastFrame = currentFrame;
			if (delta >= 1)
			{


				// Aggiorno il gameModel -> Andrà ad aggiornare tutte le cose inerenti al gioco e ognuna notificherà i loro observer
				if (gameModel!=null) {
					gameModel.update();
					if (gamePanel.getGameScreen()!=null) {
						linkEnemiesObservers(); // Riaggiorno i listener dei enemy
						linkBubblesObservers(); // Stessa cosa con le bubble
						linkEnemiesProjectileObservers(); // Stessa cosa con i proiettili nemici
						linkPowerUpsObservers(); // Stessa cosa con i powerUps
					}
				}
				gameWindow.repaint();
				lastFrame = currentFrame;
				delta--;
				drawCounter++;
			}
			if (timer >= 1000000000)
			{
				System.out.println("fps:" + drawCounter);
				drawCounter = 0;
				timer = 0;
			}
		}

	}
}

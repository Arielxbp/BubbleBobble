package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import model.GameModel;
import model.GameOverModel;
import model.GameWonModel;
import model.MenuModel;
import model.SettingModel;

/**
 * Questa classe gestisce i vari schermi.
 */
public class GamePanel extends JPanel{

	MenuModel menuM;
	GameWindow window;

	Screen gameOverScreen;
	Screen gameWonScreen;
	Screen settingScreen;
	Screen menuScreen;
	Screen gameScreen;

	Screen currentScreen;


	/**
	 * Costruttore della classe.
	 * <p> Inizializza tutti i tipi di schermo del programma e anche il JPanel.
	 * @param menuM
	 * @param settingModel
	 * @param gameWonModel
	 * @param gameOverModel
	 * @param window
	 */
	public GamePanel(MenuModel menuM, SettingModel settingModel, GameWonModel gameWonModel, GameOverModel gameOverModel, GameWindow window) {

		this.menuM = menuM;
		this.window = window;
		//this.requestFocusInWindow();
		//requestFocus();
		setPreferredSize(new Dimension(GameWindow.SCREENWIDTH, GameWindow.SCREENHEIGHT));
		setBackground(Color.BLACK);
		setDoubleBuffered(true);
		//setFocusable(true);

		menuScreen = new MenuScreen(menuM, window);
		settingScreen = new SettingScreen(settingModel);
		gameOverScreen = new GameOverScreen(gameOverModel);
		gameWonScreen = new GameWonScreen(gameWonModel);


		currentScreen = menuScreen;
	}

	/**
	 * Metodo per creare un nuovo schermo per il gioco.
	 * @param gameModel
	 */
	public void addNewGameScreen(GameModel gameModel) {
		this.gameScreen = new GameScreen(gameModel);
	}


	/**
	 * Called by the paintComponent of the gameWindow
	 */
	// Richiamato dal paintComponent del gameWindow, richiamato a sua volta dal gameLoop del gameControl
	// GameControl loop -> gameWindow.repaint() -> gameWindow.paintComponent() -> gamePanel.paintComponent()

	/**
	 * Metodo chiamato dal paintComponent del GameWindow, chiamato a sua volta dal gameLoop del GameControl.
	 * <p> Usato per disegnare su schermo.
	 */
	@Override
	public void paintComponent(Graphics g)
	{
		// richiamo il paintComponent del JPanel (se non lo chiamo lo sfondo non è nero)
		super.paintComponent(g);

		// Better Graphics that adds more functionalities
		Graphics2D g2 = (Graphics2D) g;

		// Se il giocatore ha vinto cambio schermata e non è ancora la schermata di gameWon allora cambio
		if (GameModel.getGameWon() && !GameModel.getStopped()) {
			changeCurrentScreen("GameWonScreen");
		} else if (GameModel.getGameOver() && !GameModel.getStopped()) {
			changeCurrentScreen("GameOverScreen");
		}
		// disegna il pannello corrente
		currentScreen.drawPanel(g2, this);
	}

	/**
	 * Metodo che restituisce lo schermo attuale.
	 * @return
	 */
	public Screen getCurrentScreen() {
		return currentScreen;
	}

	/**
	 * Metodo che restituisce lo schermo del setting.
	 * @return
	 */
	public SettingScreen getSettingScreen() {
		return (SettingScreen) settingScreen;
	}

	/**
	 * Metodo che restituisce lo schermo del gameWon.
	 * @return
	 */
	public GameWonScreen getGameWonScreen() {
		return (GameWonScreen) gameWonScreen;
	}

	/**
	 * Metodo che restituisce lo schermo del gameOver.
	 * @return
	 */
	public GameOverScreen getGameOverScreen() {
		return (GameOverScreen) gameOverScreen;
	}

	/**
	 * Metodo che restituisce lo schermo del gioco.
	 * @return
	 */
	public GameScreen getGameScreen() {
		return (GameScreen) gameScreen;
	}

	/**
	 * Metodo che restituisce lo schermo del menu.
	 * @return
	 */
	public MenuScreen getMenuScreen() {
		return (MenuScreen) menuScreen;
	}

	/**
	 * Called by the keyManager when some keys get clicked when in a particular screen, for example if clicked z when in menuScreen
	 * then inside the keyManager if (Z pressed) and getCurrentScreen.equals(menu) the it will call this method to change into gameScreen.
	 */

	/**
	 * Metodo che cambia lo schermo attuale.
	 * @param screenName
	 */
	public void changeCurrentScreen(String screenName) {
		if (screenName.equals("GameScreen")) {

			currentScreen = gameScreen;
		}
		if (screenName.equals("MenuScreen")) {
			currentScreen = menuScreen;
		}
		if (screenName.equals("GameWonScreen")) {

			currentScreen = gameWonScreen;
		}
		if (screenName.equals("GameOverScreen")) {

			currentScreen = gameOverScreen;
		}
		if (screenName.equals("SettingScreen")) {

			currentScreen = settingScreen;
		}
	}
}

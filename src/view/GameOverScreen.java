package view;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.Observable;

import javax.imageio.ImageIO;

import model.GameOverModel;

/**
 * Questa classe rappresenta la view del GameOverModel.
 */
public class GameOverScreen implements Screen{

	private GameOverModel gameOverM;

	private int[] cursorPos = {300, 370, 440};
	private int cursorIndex = 0;

	private BufferedImage gameOverImage;
	private BufferedImage cursorImage;
	private BufferedImage backgroundImage;
	private BufferedImage retryImage;
	private BufferedImage menuImage;
	private BufferedImage quitImage;

	/**
	 * Costruttore della classe.
	 * @param gameOverModel
	 */
	public GameOverScreen(GameOverModel gameOverModel) {
		this.gameOverM = gameOverModel;
		try {
			backgroundImage = ImageIO.read(getClass().getResourceAsStream("/menu/background.png"));
			cursorImage = ImageIO.read(getClass().getResourceAsStream("/menu/cursor.png"));
			gameOverImage= ImageIO.read(getClass().getResourceAsStream("/gameOver/NotHappyEnd.png"));
			retryImage = ImageIO.read(getClass().getResourceAsStream("/menu/Retry.png"));
			menuImage = ImageIO.read(getClass().getResourceAsStream("/menu/Menu.png"));
			quitImage= ImageIO.read(getClass().getResourceAsStream("/menu/Quit.png"));
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	/**
	 * Metodo che aggiorna i dati da disegnare.
	 */
	@Override
	public void update(Observable o, Object arg) {
		cursorIndex = gameOverM.getCursorIndex();
	}

	/**
	 * Metodo che disegna i dati da disegnare.
	 */
	@Override
	public void drawPanel(Graphics2D g2, GamePanel gamePanel) {

		// Background
	    g2.drawImage(backgroundImage, 0, 0, GameWindow.SCREENWIDTH, GameWindow.SCREENHEIGHT, null);
	    // Not Happy end!!
	    g2.drawImage(gameOverImage, 0, -100, GameWindow.SCREENWIDTH, GameWindow.SCREENHEIGHT, null);
	    // Replay
	    g2.drawImage(retryImage, 308, 300, 120, 22, null);
	    // Menu
	    g2.drawImage(menuImage, 318, 370, 98, 22, null);
	    // Quit
	    g2.drawImage(quitImage, 318, 440, 98, 22, null);
	    // Per disegnare il cursore
	    g2.drawImage(cursorImage, 250, cursorPos[cursorIndex], 22, 22, null);
	    g2.drawImage(cursorImage, 470, cursorPos[cursorIndex], 22, 22, null);
	}
}

package view;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.Observable;

import javax.imageio.ImageIO;

import model.GameModel;
import model.GameWonModel;

/**
 * Questa classe rappresenta la view del GamewonModel.
 */
public class GameWonScreen implements Screen {

	private GameWonModel gameWonM;



	private int[] cursorPos = {300, 370, 440};
	private int cursorIndex = 0;

	private BufferedImage gameWonImage;
	private BufferedImage cursorImage;
	private BufferedImage backgroundImage;
	private BufferedImage replayImage;
	private BufferedImage menuImage;
	private BufferedImage quitImage;

	/**
	 * Costruttore della classe.
	 * @param gameWonModel
	 */
	public GameWonScreen(GameWonModel gameWonModel) {
		this.gameWonM = gameWonModel;
		try {
			backgroundImage = ImageIO.read(getClass().getResourceAsStream("/menu/background.png"));
			cursorImage = ImageIO.read(getClass().getResourceAsStream("/menu/cursor.png"));
			gameWonImage= ImageIO.read(getClass().getResourceAsStream("/gameWon/GameWon.png"));
			replayImage = ImageIO.read(getClass().getResourceAsStream("/menu/Replay.png"));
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
		cursorIndex = gameWonM.getCursorIndex();
	}

	/**
	 * Metodo che disegna i dati da disegnare.
	 */
	@Override
	public void drawPanel(Graphics2D g2, GamePanel gamePanel) {

		if (GameModel.getGameWon()) {

			// Background
		    g2.drawImage(backgroundImage, 0, 0, GameWindow.SCREENWIDTH, GameWindow.SCREENHEIGHT, null);
		    // Happy end!!
		    g2.drawImage(gameWonImage, 0, -100, GameWindow.SCREENWIDTH, GameWindow.SCREENHEIGHT, null);
		    // Replay
		    g2.drawImage(replayImage, 295, 300, 150, 22, null);
		    // Menu
		    g2.drawImage(menuImage, 318, 370, 98, 22, null);
		    // Quit
		    g2.drawImage(quitImage, 318, 440, 98, 22, null);
		    // Per disegnare il cursore
		    g2.drawImage(cursorImage, 250, cursorPos[cursorIndex], 22, 22, null);
		    g2.drawImage(cursorImage, 470, cursorPos[cursorIndex], 22, 22, null);

		}
	}
}

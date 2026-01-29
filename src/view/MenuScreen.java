package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Observable;
import java.util.Set;
import java.util.stream.Collectors;

import javax.imageio.ImageIO;

import model.MenuModel;

/**
 * Questa classe rappresenta la view del MenuModel.
 */
public class MenuScreen implements Screen {


	private BufferedImage backgroundImage;
	private BufferedImage newGameImage;
	private BufferedImage continueImage;
	private BufferedImage cursorImage;
	private BufferedImage gameLogoImage;
	private BufferedImage settingsImage;
	private BufferedImage leaderboardImage;

	private MenuModel menuM;


	private int[] cursorPos = {300, 370, 440};
	private int cursorIndex = 0;

	private Map<String, Integer> leaderboard = new HashMap<>();

	/**
	 * Costruttore della classe.
	 * @param menuM
	 * @param window
	 */
	public MenuScreen(MenuModel menuM, GameWindow window) {
		this.menuM = menuM;

		try {
	        backgroundImage = ImageIO.read(getClass().getResourceAsStream("/menu/background.png"));
	        newGameImage = ImageIO.read(getClass().getResourceAsStream("/menu/NewGame.png"));
	        continueImage = ImageIO.read(getClass().getResourceAsStream("/menu/Continue.png"));
	        settingsImage = ImageIO.read(getClass().getResourceAsStream("/menu/Settings.png"));
	        cursorImage = ImageIO.read(getClass().getResourceAsStream("/menu/cursor.png"));
	        gameLogoImage = ImageIO.read(getClass().getResourceAsStream("/menu/gameLogoImage.png"));
	        leaderboardImage = ImageIO.read(getClass().getResourceAsStream("/menu/Leaderboard.png"));
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	/**
	 * Metodo che aggiorna i dati da disegnare.
	 */
	@Override
	public void update(Observable o, Object arg) {
		cursorIndex = menuM.getCursorIndex();
	}

	/**
	 * Metodo che aggiorna la classifica.
	 * @param dataList
	 */
	public void updateLeaderboard(Set<Map<String,String>> dataList) {

		leaderboard = dataList.stream()
							  .collect(Collectors
							  .toMap(map -> map.get("NN"), map -> Integer.parseInt(map.get("BS")),
							  (oldValue, newValue) -> newValue, HashMap::new));

	}

	/**
	 * Metodo che disegna i dati da disegnare.
	 */
	@Override
	public void drawPanel(Graphics2D g2, GamePanel gamePanel) {
		// TODO Auto-generated method stub
		g2.setColor(Color.BLACK);
	    g2.fillRect(0, 0, GameWindow.SCREENWIDTH, GameWindow.SCREENHEIGHT);
	    // Background
	    g2.drawImage(backgroundImage, 0, 0, GameWindow.SCREENWIDTH, GameWindow.SCREENHEIGHT, null);
	    // GameLogo
	    g2.drawImage(gameLogoImage, 225, 50, 300, 200, null);
	    // New Game
	    g2.drawImage(newGameImage, 295, 300, 150, 22, null);
	    // Continue
	    g2.drawImage(continueImage, 295, 370, 150, 22, null);
	    // Settings
	    g2.drawImage(settingsImage, 295, 440, 150, 22, null);
	    // Per disegnare il cursore
	    g2.drawImage(cursorImage, 250, cursorPos[cursorIndex], 22, 22, null);
	    g2.drawImage(cursorImage, 470, cursorPos[cursorIndex], 22, 22, null);
		// LEADERBOARD
	    g2.drawImage(leaderboardImage, 535, 270, 180, 22, null);

	    drawLeaderboard(g2);
	}

	/**
	 * Metodo che disegna la classifica.
	 * @param g2
	 */
	private void drawLeaderboard(Graphics2D g2) {
		int yIniziale = 320;
		int xIniziale = 550;
		int distanzaTraLinee = 30;
		Font bigFont = new Font("Arial", Font.BOLD, 22);
		g2.setFont(bigFont);
		g2.setColor(Color.WHITE);


		Map<String, Integer> sortedLeaderboard = leaderboard.entrySet().stream()
																	   .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
																	   .collect(Collectors
																	   .toMap(entry -> entry.getKey(),
																			  entry -> entry.getValue(),
																			  (oldValue, newValue) -> oldValue,
																			  () -> new LinkedHashMap<>()));


		for (Map.Entry<String, Integer> entry : sortedLeaderboard.entrySet()) {
            String nickname = entry.getKey();
            int score = entry.getValue();
            g2.drawString(nickname + ": " + score, xIniziale, yIniziale);
            yIniziale += distanzaTraLinee;
        }
	}

}



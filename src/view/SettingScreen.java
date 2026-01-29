package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;

import javax.imageio.ImageIO;

import model.SettingModel;

/**
 * Questa classe rappresenta la view del SettingModel.
 */
public class SettingScreen implements Screen{

	private SettingModel settingM;


	private int[] cursorPos = {370, 440};
	private int cursorIndex = 0;

	private int avatarIndex = 0;

	private BufferedImage menuImage;
	private BufferedImage cursorImage;
	private BufferedImage backgroundImage;
	private BufferedImage getDataImage;
	private BufferedImage nicknameAndDataSpace;
	private BufferedImage avatarText;
	private BufferedImage[] avatars;

	private String nickname;

	private Map<String, String> dataMap;

	/**
	 * Costruttore della classe.
	 * @param settingModel
	 */
	public SettingScreen(SettingModel settingModel) {
		dataMap = new HashMap<>();
		this.nickname = "here";
		this.settingM = settingModel;
		try {
			backgroundImage = ImageIO.read(getClass().getResourceAsStream("/menu/background.png"));
			cursorImage = ImageIO.read(getClass().getResourceAsStream("/menu/cursor.png"));
			avatarText = ImageIO.read(getClass().getResourceAsStream("/settings/Avatar.png"));
			menuImage = ImageIO.read(getClass().getResourceAsStream("/menu/Menu.png"));
			getDataImage = ImageIO.read(getClass().getResourceAsStream("/settings/GetData.png"));
			nicknameAndDataSpace = ImageIO.read(getClass().getResourceAsStream("/settings/NicknameAndDataSpace.png"));

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		loadAvatars();
	}

	/**
	 * Metodo per caricare i disegni degli avatars.
	 */
	private void loadAvatars() {
		BufferedImage img = null;
		try
		{
			img = ImageIO.read(LoadAndSaveFile.class.getResourceAsStream("/settings/Avatars.png"));
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
		// L'immagine in se è una matrice di mini sprite con righe=diversi sprite e colonne=diversi frame della stessa sprite
		avatars = new BufferedImage[11];
		// Questo for annidato serve per ritagliare la matrice e inserirla dentro la lista delle immagini da disegnare
		for (int i=0; i < avatars.length; i++)
		{
				avatars[i] = img.getSubimage(i*16, 0, 16, 16);
		}
	}

	/**
	 * Metodo che aggiorna i dati da disegnare.
	 */
	@Override
	public void update(Observable o, Object arg) {
		cursorIndex = settingM.getCursorIndex();
		avatarIndex = settingM.getAvatarIndex();
		nickname = settingM.getPlayerNickname();
	}

	/**
	 * Metodo per disegnare lo schermo.
	 */
	@Override
	public void drawPanel(Graphics2D g2, GamePanel gamePanel) {

		// Per disegnare il background
	    g2.drawImage(backgroundImage, 0, 0, GameWindow.SCREENWIDTH, GameWindow.SCREENHEIGHT, null);
	    // Per disegnare lo spazio dove risiedono il nickname e il data
	    g2.drawImage(nicknameAndDataSpace, 220, 40, 500, 300, null);
	    // Per disegnare l'avatar
	    g2.drawImage(avatars[avatarIndex], 75, 150, 100, 100, null);
	    // Per disegnare la scritta AVATAR
	    g2.drawImage(avatarText, 50, 100, 150, 22, null);
	    // Per disegnare GETDATA
	    g2.drawImage(getDataImage, 290, 370, 155, 22, null);
	    // per disegnare MENU
	    g2.drawImage(menuImage, 318, 440, 98, 22, null);
	    // Per disegnare il cursore
	    g2.drawImage(cursorImage, 250, cursorPos[cursorIndex], 22, 22, null);
	    g2.drawImage(cursorImage, 470, cursorPos[cursorIndex], 22, 22, null);

	    // Per disegnare il nickname

		Font bigFont = new Font("Arial", Font.BOLD, 22);
		g2.setFont(bigFont);
		g2.setColor(Color.WHITE);
		// Testo per segnalare dove sta il nickname
		g2.drawString("Nickname:", 300, 250);
	    g2.drawString(nickname, 300, 290);
	    g2.drawString("Played: "+dataMap.get("PG"), 300, 100);
	    g2.drawString("W/L:"+dataMap.get("WG")+"/"+dataMap.get("LG"), 300, 150);
	    g2.drawString("Max Score:"+dataMap.get("BS"), 450, 100);
	    g2.drawString("Max Level:"+dataMap.get("ML"), 450, 150);
	}



	/**
	 * Metodo per impostare la mappa dei dati del giocatore da disegnare.
	 * @param dataMap
	 */
	public void setDataMap(Map<String, String> dataMap) {
		this.dataMap = dataMap;
	}

	/**
	 * Metodo che restituisce l'index dell'avatarSprite.
	 * @return
	 */
	public int getAvatarSpriteIndex() {
		return avatarIndex;
	}
}

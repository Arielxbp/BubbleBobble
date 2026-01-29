package view;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Observable;
import java.util.Observer;

import model.GameModel;
import model.PowerUp;
import model.ThunderBubble;

/**
 * Questa classe rappresenta una view dei powerUps
 */
public class PowerUpManager implements Observer{

	/**
	 * POWER UP SPRITES
	 */
	private BufferedImage[][] animationsThunderBubble;

	private BufferedImage[][] animationsPinkCandy;
	private BufferedImage[][] animationsBlueCandy;
	private BufferedImage[][] animationsYellowCandy;

	private BufferedImage[][] animationsPinkRing;
	private BufferedImage[][] animationsRedRing;
	private BufferedImage[][] animationsBlueRing;

	private BufferedImage[][] animationsBlueLantern;
	private BufferedImage[][] animationsYellowLantern;

	private BufferedImage[][] animationsClock;

	private BufferedImage[][] animationsMagicCloak;

	/**
	 * ANIMATION SETTINGS
	 */
	// La sprite default del Thunder Bubble
	private int thunderBubbleSpriteORDefault = Constants.PowerUpsConstants.THUNDER_BUBBLE_OR_DEFAULT;

	// QUI ALTRE SPRITE


	// Se animationTick supera animationSpeed, allora cambio index della sprite
	private int animationSpeed = 25;
	// Ogni istanza da disegnare avrà un suo animationTick
	private int animationTick = 0;
	// Ogni istanza da disegnare avrà un suo animationIndex
	private int animationIndex = 0;

	private int scaledTileSize = GameWindow.TILESIZE;

	/**
	 * POWER UP ARRAYLIST
	 */
	// Copia della lista originale presa dal model (senza concurrency problems)
	private ArrayList<PowerUp> powerUpsList;

	// Mappa che uso per iterare sui powerUp da disegnare
	private Map<PowerUp, ArrayList<Integer>> powerUpsMap = new HashMap<>();


	public PowerUpManager() {

		loadPowerUpsAnimations();

		loadUpdatedMap();
	}

	/**
	 * Metodo che carica i powerUps aggiornati.
	 */
	public void loadUpdatedMap() {

		// Come detto qua creo una copia della lista originale presa dal model e la assegno a powerUpsList
		powerUpsList = new ArrayList<>(GameModel.getPowerUps());

		// Per ogni powerUp nella lista copiata
		for (PowerUp powerUp : powerUpsList) {
			// Se nella mappa esiste già la chiave(powerUp) allora non la metto
			powerUpsMap.putIfAbsent(powerUp, new ArrayList<>(Arrays.asList(thunderBubbleSpriteORDefault, animationIndex, animationTick)));
		}
		// Creo una mappa temporanea per inserire le vecchie pairs da ricordare
		Map<PowerUp, ArrayList<Integer>> temp = new HashMap<>();
		// Per ogni chiave nella mappa che uso per iterare (quindi potrebbero esserci sia vecchie che nuovi powerUps)
		for (PowerUp powerUp : powerUpsMap.keySet()) {
			// Se la bolla è stata designata come da cancellare
			// (Possibile solo nei casi se colpisce un nemico o se viene cambiata forzatamente da exploded a eligibleToDelete)
			// allora NON la inserisco nella mappa che uso per iterare (per disegnarle)
			if (powerUp.isEligibleToDelete()) {
				// Prima di rendere invisibile e in seguito cancellarlo, riproduco l'audio sample di quando viene pickuppato un powerUp
				AudioManager.getInstance().playPowerUpSFX();
				continue;
			}
			// se non è eligibleToDelete allora la inserisco nella mappa temporanea con gli animationFields che aveva prima
			temp.put(powerUp, powerUpsMap.get(powerUp));
		}
		// Fuori dal for assegno temp a powerUpsMap
		powerUpsMap = temp;
	}

	/**
	 * Metodo che carica le animazioni da disegnare.
	 */
	private void loadPowerUpsAnimations() {
		// Mi carico tramite un metodo della classe che serve a caricare files le immagini necessarie
		// Le sprite del Thunder Bubble
		BufferedImage img = LoadAndSaveFile.getSprites(LoadAndSaveFile.THUNDER_BUBBLE);
		// L'immagine in se è una matrice di mini sprite con righe=diversi sprite e colonne=diversi frame della stessa sprite
		animationsThunderBubble = new BufferedImage[3][3];
		// Questo for annidato serve per ritagliare la matrice e inserirla dentro la lista delle immagini da disegnare
		for (int i=0; i < animationsThunderBubble.length; i++)
		{
			for (int j=0; j<animationsThunderBubble[i].length; j++)
			{
				animationsThunderBubble[i][j] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}
		//                                 Queste costanti sono i path delle immagini nella cartella res
		img = LoadAndSaveFile.getSprites(LoadAndSaveFile.PINK_CANDY);
		// L'immagine in se è una matrice di mini sprite con righe=diversi sprite e colonne=diversi frame della stessa sprite
		animationsPinkCandy = new BufferedImage[3][3];
		// Questo for annidato serve per ritagliare la matrice e inserirla dentro la lista delle immagini da disegnare
		for (int i=0; i < animationsPinkCandy.length; i++)
		{
			for (int j=0; j<animationsPinkCandy[i].length; j++)
			{
				animationsPinkCandy[i][j] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}

		img = LoadAndSaveFile.getSprites(LoadAndSaveFile.BLUE_CANDY);
		// L'immagine in se è una matrice di mini sprite con righe=diversi sprite e colonne=diversi frame della stessa sprite
		animationsBlueCandy = new BufferedImage[3][3];
		// Questo for annidato serve per ritagliare la matrice e inserirla dentro la lista delle immagini da disegnare
		for (int i=0; i < animationsBlueCandy.length; i++)
		{
			for (int j=0; j<animationsBlueCandy[i].length; j++)
			{
				animationsBlueCandy[i][j] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}

		img = LoadAndSaveFile.getSprites(LoadAndSaveFile.YELLOW_CANDY);
		// L'immagine in se è una matrice di mini sprite con righe=diversi sprite e colonne=diversi frame della stessa sprite
		animationsYellowCandy = new BufferedImage[3][3];
		// Questo for annidato serve per ritagliare la matrice e inserirla dentro la lista delle immagini da disegnare
		for (int i=0; i < animationsYellowCandy.length; i++)
		{
			for (int j=0; j<animationsYellowCandy[i].length; j++)
			{
				animationsYellowCandy[i][j] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}

		img = LoadAndSaveFile.getSprites(LoadAndSaveFile.PINK_RING);
		// L'immagine in se è una matrice di mini sprite con righe=diversi sprite e colonne=diversi frame della stessa sprite
		animationsPinkRing = new BufferedImage[3][3];
		// Questo for annidato serve per ritagliare la matrice e inserirla dentro la lista delle immagini da disegnare
		for (int i=0; i < animationsPinkRing.length; i++)
		{
			for (int j=0; j<animationsPinkRing[i].length; j++)
			{
				animationsPinkRing[i][j] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}

		img = LoadAndSaveFile.getSprites(LoadAndSaveFile.RED_RING);
		// L'immagine in se è una matrice di mini sprite con righe=diversi sprite e colonne=diversi frame della stessa sprite
		animationsRedRing = new BufferedImage[3][3];
		// Questo for annidato serve per ritagliare la matrice e inserirla dentro la lista delle immagini da disegnare
		for (int i=0; i < animationsRedRing.length; i++)
		{
			for (int j=0; j<animationsRedRing[i].length; j++)
			{
				animationsRedRing[i][j] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}

		img = LoadAndSaveFile.getSprites(LoadAndSaveFile.BLUE_RING);
		// L'immagine in se è una matrice di mini sprite con righe=diversi sprite e colonne=diversi frame della stessa sprite
		animationsBlueRing = new BufferedImage[3][3];
		// Questo for annidato serve per ritagliare la matrice e inserirla dentro la lista delle immagini da disegnare
		for (int i=0; i < animationsBlueRing.length; i++)
		{
			for (int j=0; j<animationsBlueRing[i].length; j++)
			{
				animationsBlueRing[i][j] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}

		img = LoadAndSaveFile.getSprites(LoadAndSaveFile.BLUE_LANTERN);
		// L'immagine in se è una matrice di mini sprite con righe=diversi sprite e colonne=diversi frame della stessa sprite
		animationsBlueLantern = new BufferedImage[3][3];
		// Questo for annidato serve per ritagliare la matrice e inserirla dentro la lista delle immagini da disegnare
		for (int i=0; i < animationsBlueLantern.length; i++)
		{
			for (int j=0; j<animationsBlueLantern[i].length; j++)
			{
				animationsBlueLantern[i][j] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}

		img = LoadAndSaveFile.getSprites(LoadAndSaveFile.YELLOW_LANTERN);
		// L'immagine in se è una matrice di mini sprite con righe=diversi sprite e colonne=diversi frame della stessa sprite
		animationsYellowLantern = new BufferedImage[3][3];
		// Questo for annidato serve per ritagliare la matrice e inserirla dentro la lista delle immagini da disegnare
		for (int i=0; i < animationsYellowLantern.length; i++)
		{
			for (int j=0; j<animationsYellowLantern[i].length; j++)
			{
				animationsYellowLantern[i][j] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}

		img = LoadAndSaveFile.getSprites(LoadAndSaveFile.CLOCK);
		// L'immagine in se è una matrice di mini sprite con righe=diversi sprite e colonne=diversi frame della stessa sprite
		animationsClock = new BufferedImage[3][3];
		// Questo for annidato serve per ritagliare la matrice e inserirla dentro la lista delle immagini da disegnare
		for (int i=0; i < animationsClock.length; i++)
		{
			for (int j=0; j<animationsClock[i].length; j++)
			{
				animationsClock[i][j] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}

		img = LoadAndSaveFile.getSprites(LoadAndSaveFile.MAGIC_CLOAK);
		// L'immagine in se è una matrice di mini sprite con righe=diversi sprite e colonne=diversi frame della stessa sprite
		animationsMagicCloak = new BufferedImage[3][3];
		// Questo for annidato serve per ritagliare la matrice e inserirla dentro la lista delle immagini da disegnare
		for (int i=0; i < animationsMagicCloak.length; i++)
		{
			for (int j=0; j<animationsMagicCloak[i].length; j++)
			{
				animationsMagicCloak[i][j] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}
	}


	/**
	 * Metodo che aggiorna le animazioni da disegnare.
	 * @param powerUpSprite
	 * @param animationIndex
	 * @param animationTick
	 * @return
	 */
	private List<Integer> updateAnimations(int powerUpSprite, int animationIndex, int animationTick) {
		// Aggiorno il frame della sprite da disegnare
		animationTick++;
		if (animationTick >= animationSpeed) {
			animationTick = 0;
			animationIndex++;
			if (animationIndex >= Constants.PowerUpsConstants.getpowerUpSpriteAmount(powerUpSprite)) {
				animationIndex = 0;
			}
		}
		// Restituisco una lista contenente il nuovo frame da disegnare e il tick attuale (serve a cambiare il frame ogni animationSpeed)
		return Arrays.asList(animationIndex, animationTick);
	}

	/**
	 * Metodo che imposta quale animazione da disegnare.
	 * @param powerUp
	 * @param powerUpSprite
	 * @param animationIndex
	 * @param animationTick
	 * @return
	 */
	public List<Integer> setAnimation(PowerUp powerUp, int powerUpSprite, int animationIndex, int animationTick) {
		// Creo un nuovo int uguale a powerUpSprite
		int startAnimation = powerUpSprite;


		// Ridondante ma per sicurezza lo metto
		if (!powerUp.isEligibleToDelete()) {
			powerUpSprite = Constants.PowerUpsConstants.THUNDER_BUBBLE_OR_DEFAULT;
		}

		// Se il powerUp è eligibleToDelete allora cambio la sprite in quella vuota
		if (powerUp.isEligibleToDelete()) {
			powerUpSprite = Constants.PowerUpsConstants.ELIGIBLE_TO_DELETE;
		}


		if (powerUp instanceof ThunderBubble) {
			if (((ThunderBubble) powerUp).getDirection()!=0) {
				powerUpSprite = Constants.PowerUpsConstants.THUNDER_NOT_BUBBLE_OR_DEFAULT;
			}
		}

		// Se la powerUpSprite in input è diversa da quella che devo restituire allora resetto gli animationField
		// per disegnare una nuova animazione piena ( non flickera la sprite disegnata)
		if (startAnimation != powerUpSprite) {
			animationTick = 0;
			animationIndex = 0;
		}
		return Arrays.asList(powerUpSprite, animationIndex, animationTick);
	}

	// Chiamato ogni volta che un singolo powerUp viene aggiornato ( nel gameModel.update() )
	/**
	 * Metodo richiamato da notifyObservers.
	 */
	@Override
	public void update(Observable o, Object arg) {
		loadUpdatedMap();
	}

	/**
	 * Metodo che disegna i powerUps.
	 * @param g
	 */
	public void drawPowerUps(Graphics g) {
		// Per ogni pair chiave:valore nella mappa dei powerUp da disegnare
		for (Entry<PowerUp, ArrayList<Integer>> entry : powerUpsMap.entrySet()) {
			// mi prendo la chiave
	        PowerUp powerUp = entry.getKey();
	        // mi prendo il valore associato alla chiave
	        List<Integer> attributes = entry.getValue();

	        int sprite = attributes.get(0);
        	int index = attributes.get(1);
        	int tick = attributes.get(2);

            // Metodo interno della view per aggiornare il frame di una sprite
            List<Integer> m1 = updateAnimations(sprite, index, tick);
            // Mi salvo nelle variabili create prima le nuove animationField aggiornate
            index = m1.get(0);
            tick  = m1.get(1);
            // Aggiorno nella value (lista) gli animationFields
            attributes.set(1, index);
            attributes.set(2, tick);
            // Metodo interno della view per aggiornare quale sprite
 			List<Integer> m2 = setAnimation(powerUp, sprite , index, tick);
 			// Mi salvo nelle variabili create prima le nuove animationField aggiornate
 			sprite = m2.get(0);
 			index  = m2.get(1);
 			tick   = m2.get(2);
 			// Aggiorno nella value (lista) gli animationFields
 			attributes.set(0, sprite);
 			attributes.set(1, index);
            attributes.set(2, tick);

 			int powerUpX = (int) powerUp.getHitbox().x;
			int powerUpY = (int) powerUp.getHitbox().y;

			// AGGIORNARE QUI CON I NUOVI POWERUP
			if (powerUp.getIdentifier().equals("ThunderBubble")) {
				g.drawImage(animationsThunderBubble[sprite][index], powerUpX, powerUpY, scaledTileSize, scaledTileSize, null);
			} else if (powerUp.getIdentifier().equals("PinkCandy")) {
				g.drawImage(animationsPinkCandy[sprite][index], powerUpX, powerUpY, scaledTileSize, scaledTileSize, null);
			} else if (powerUp.getIdentifier().equals("BlueCandy")) {
				g.drawImage(animationsBlueCandy[sprite][index], powerUpX, powerUpY, scaledTileSize, scaledTileSize, null);
			} else if (powerUp.getIdentifier().equals("YellowCandy")) {
				g.drawImage(animationsYellowCandy[sprite][index], powerUpX, powerUpY, scaledTileSize, scaledTileSize, null);
			} else if (powerUp.getIdentifier().equals("PinkRing")) {
				g.drawImage(animationsPinkRing[sprite][index], powerUpX, powerUpY, scaledTileSize, scaledTileSize, null);
			} else if (powerUp.getIdentifier().equals("RedRing")) {
				g.drawImage(animationsRedRing[sprite][index], powerUpX, powerUpY, scaledTileSize, scaledTileSize, null);
			} else if (powerUp.getIdentifier().equals("BlueRing")) {
				g.drawImage(animationsBlueRing[sprite][index], powerUpX, powerUpY, scaledTileSize, scaledTileSize, null);
			} else if (powerUp.getIdentifier().equals("BlueLantern")) {
				g.drawImage(animationsBlueLantern[sprite][index], powerUpX, powerUpY, scaledTileSize, scaledTileSize, null);
			} else if (powerUp.getIdentifier().equals("YellowLantern")) {
				g.drawImage(animationsYellowLantern[sprite][index], powerUpX, powerUpY, scaledTileSize, scaledTileSize, null);
			} else if (powerUp.getIdentifier().equals("Clock")) {
				g.drawImage(animationsClock[sprite][index], powerUpX, powerUpY, scaledTileSize, scaledTileSize, null);
			} else if (powerUp.getIdentifier().equals("MagicCloak")) {
				g.drawImage(animationsMagicCloak[sprite][index], powerUpX, powerUpY, scaledTileSize, scaledTileSize, null);
			}

		}
	}
}

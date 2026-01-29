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

import model.Bubble;
import model.GameModel;

/**
 * Questa classe rappresenta una view delle bolle.
 */
public class BubbleManager implements Observer{

	/**
	 * BUBBLE SPRITES
	 */
	private BufferedImage[][] animationsBubble;


	/**
	 * ANIMATION SETTINGS
	 */
	// La sprite default di ogni bubble è quella non esplosa
	private int bubbleSprite = Constants.BubbleConstants.NOTEXPL;
	// Se animationTick supera animationSpeed, allora cambio index della sprite
	private int animationSpeed = 25;
	// Ogni istanza da disegnare avrà un suo animationTick
	private int animationTick = 0;
	// Ogni istanza da disegnare avrà un suo animationIndex
	private int animationIndex = 0;

	private int scaledTileSize = GameWindow.TILESIZE;

	// NON SERVONO DATO CHE VENGONO AUTOMATICAMENTE DESIGNATI COME DA CANCELLARE
	// QUINDI AVRANNO UNA LORO SPRITE PER QUANDO SONO DA CANCELLARE
	// PER AUMENTARE IL TEMPO DI DISEGNO DI EXPLODED ANDARE A CAMBIARE NEL MODEL
	// SE NON SI HA ACCESSO AL MODEL UNLUCKY
//	private int bombExplInitDrawTime = 0;
//	private int bombExplFinalDrawTime = 10; // Modificare questo per cambiare la durata di draw dell'esplosione

	/**
	 * BUBBLE ARRAYLIST
	 */
	// Copia della lista originale presa dal model (senza concurrency problems)
	private ArrayList<Bubble> bubbles;

	// Mappa che uso per iterare sulle bolle da disegnare
	private Map<Bubble, ArrayList<Integer>> bubblesMap = new HashMap<>();


	/**
	 * Costruttore della classe.
	 */
	public BubbleManager() {

		loadBubbleAnimations();

		loadUpdatedMap();
	}

	/**
	 * Metodo che carica le bolle aggiornate.
	 */
	public void loadUpdatedMap() {

//		int bubbleSprite = Constants.BubbleConstants.NOTEXPL; // Decide che sprite far disegnare
//		int animationIndex = 0; // Decide quale frame di una sprite disegnare
//		int animationTick = 0;

		// DATO CHE SONO COPIE NON CI DOVREBBERO ESSERE PROBLEMI
		// ANCHE IN QUANTO NON SI CANCELLA NESSUNA ISTANZA IN QUESTA CLASSE

		// Come detto qua creo una copia della lista originale presa dal model e la assegno a bubbles
		bubbles = new ArrayList<>(GameModel.getBubbles());

		// Per ogni bubble nella lista copiata
		for (Bubble bubble : bubbles) {
			// Se nella mappa esiste già la chiave(bubble) allora non la metto
			bubblesMap.putIfAbsent(bubble, new ArrayList<>(Arrays.asList(bubbleSprite, animationIndex, animationTick)));
		}
		// Creo una mappa temporanea per inserire le vecchie pairs da ricordare
		Map<Bubble, ArrayList<Integer>> temp = new HashMap<>();
		// Per ogni chiave nella mappa che uso per iterare (quindi potrebbero esserci sia vecchie che nuove bubble)
		for (Bubble bubble : bubblesMap.keySet()) {
			// Se la bolla è stata designata come da cancellare
			// (Possibile solo nei casi se colpisce un nemico o se viene cambiata forzatamente da exploded a eligibleToDelete)
			// allora NON la inserisco nella mappa che uso per iterare (per disegnarle)
			if (bubble.isEligibleToDelete()) {
				continue;
			}
			// se non è eligibleToDelete allora la inserisco nella mappa temporanea con gli animationFields che aveva prima
			temp.put(bubble, bubblesMap.get(bubble));
		}
		// Fuori dal for assegno temp a bubblesMap
		bubblesMap = temp;
	}

	/**
	 * Metodo che carica le animazioni da disegnare.
	 */
	private void loadBubbleAnimations() {
		// Mi carico tramite un metodo della classe che serve a caricare files le immagini necessarie
		// Le sprite della bubble normale
		BufferedImage img = LoadAndSaveFile.getSprites(LoadAndSaveFile.BUBBLE_SPRITES);
		// L'immagine in se è una matrice di mini sprite con righe=diversi sprite e colonne=diversi frame della stessa sprite
		animationsBubble = new BufferedImage[3][3];
		// Questo for annidato serve per ritagliare la matrice e inserirla dentro la lista delle immagini da disegnare
		for (int i=0; i < animationsBubble.length; i++)
		{
			for (int j=0; j<animationsBubble[i].length; j++)
			{
				animationsBubble[i][j] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}
	}

	/**
	 * Metodo che aggiorna le animazioni da disegnare.
	 * @param bubbleSprite
	 * @param animationIndex
	 * @param animationTick
	 * @return
	 */
	private List<Integer> updateAnimations(int bubbleSprite, int animationIndex, int animationTick) {
		// Aggiorno il frame della sprite da disegnare
		animationTick++;
		if (animationTick >= animationSpeed) {
			animationTick = 0;
			animationIndex++;
			if (animationIndex >= Constants.BubbleConstants.getBubbleSpriteAmount(bubbleSprite)) {
				animationIndex = 0;
			}
		}
		// Restituisco una lista contenente il nuovo frame da disegnare e il tick attuale (serve a cambiare il frame ogni animationSpeed)
		return Arrays.asList(animationIndex, animationTick);
	}

	/**
	 * Metodo che imposta quale animazione da disegnare.
	 * @param bubble
	 * @param bubbleSprite
	 * @param animationIndex
	 * @param animationTick
	 * @return
	 */
	public List<Integer> setAnimation(Bubble bubble, int bubbleSprite, int animationIndex, int animationTick) {
		// Creo un nuovo int uguale a bubbleSprite
		int startAnimation = bubbleSprite;

		// Se la bubble non è esplosa allora cambio la sprite in quella non esplosa (inserisco questo caso anche se non dovrebbe mai entrare dentro)
		if (!bubble.isExploded()) {
			bubbleSprite = Constants.BubbleConstants.NOTEXPL;
		}
		// Se la bubble è esplosa allora cambio la sprite in quella esplosa
		if (bubble.isExploded()) {
			bubbleSprite = Constants.BubbleConstants.EXPL;
		}
		// Se la bubble è eligibleToDelete allora cambio la sprite in quella vuota
		if (bubble.isEligibleToDelete()) {
			bubbleSprite = Constants.BubbleConstants.ELIGIBLE_TO_DELETE;
		}
		// Se la bubbleSprite in input è diversa da quella che devo restituire allora resetto gli animationField
		// per disegnare una nuova animazione piena ( non flickera la sprite disegnata)
		if (startAnimation != bubbleSprite) {
			animationTick = 0;
			animationIndex = 0;
		}
		return Arrays.asList(bubbleSprite, animationIndex, animationTick);
	}

	// Chiamato ogni volta che una singola bubble viene aggiornata ( nel gameModel.update() )
	/**
	 * Metodo richiamato da notifyObservers.
	 */
	@Override
	public void update(Observable o, Object arg) {
		loadUpdatedMap();
	}

	/**
	 * Metodo che disegna le bolle.
	 * @param g
	 */
	public void drawBubbles(Graphics g) {
		// Per ogni pair chiave:valore nella mappa delle bubble da disegnare
		for (Entry<Bubble, ArrayList<Integer>> entry : bubblesMap.entrySet()) {
			// mi prendo la chiave
	        Bubble bubble = entry.getKey();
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
 			List<Integer> m2 = setAnimation(bubble, sprite , index, tick);
 			// Mi salvo nelle variabili create prima le nuove animationField aggiornate
 			sprite = m2.get(0);
 			index  = m2.get(1);
 			tick   = m2.get(2);
 			// Aggiorno nella value (lista) gli animationFields
 			attributes.set(0, sprite);
 			attributes.set(1, index);
            attributes.set(2, tick);

 			int bubbleX = (int) bubble.getHitbox().x;
			int bubbleY = (int) bubble.getHitbox().y;
			g.drawImage(animationsBubble[sprite][index], bubbleX, bubbleY, scaledTileSize, scaledTileSize, null);
		}
	}
}

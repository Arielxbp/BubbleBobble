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
import model.Projectile;

/**
 * Questa classe rappresenta una view dei proiettili nemici.
 */
public class EnemiesProjectileManager implements Observer{

	/**
	 * ENEMY PROJECTILE SPRITES
	 */
	private BufferedImage[][] animationsRum;


	/**
	 * ANIMATION SETTINGS
	 */
	// La sprite default del proiettile Rum di Drunk
	private int rumSprite = Constants.EnemiesProjectileConstants.RUM;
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
	 * ENEMY PROJECTILE ARRAYLIST
	 */
	// Copia della lista originale presa dal model (senza concurrency problems)
	private ArrayList<Projectile> enemiesProjectileList;

	// Mappa che uso per iterare sui proiettili da disegnare
	private Map<Projectile, ArrayList<Integer>> enemiesProjectileMap = new HashMap<>();

	/**
	 * Costruttore della classe.
	 */
	public EnemiesProjectileManager() {

		loadEnemiesProjectileAnimations();

		loadUpdatedMap();
	}

	/**
	 * Metodo che carica i proiettili nemici aggiornati.
	 */
	public void loadUpdatedMap() {

//		int bubbleSprite = Constants.BubbleConstants.NOTEXPL; // Decide che sprite far disegnare
//		int animationIndex = 0; // Decide quale frame di una sprite disegnare
//		int animationTick = 0;

		// DATO CHE SONO COPIE NON CI DOVREBBERO ESSERE PROBLEMI
		// ANCHE IN QUANTO NON SI CANCELLA NESSUNA ISTANZA IN QUESTA CLASSE

		// Come detto qua creo una copia della lista originale presa dal model e la assegno a enemiesProjectileList
		enemiesProjectileList = new ArrayList<>(GameModel.getRums());

		// Per ogni proiettile nemico nella lista copiata
		for (Projectile rum : enemiesProjectileList) {
			// Se nella mappa esiste già la chiave(proiettile nemico) allora non la metto
			enemiesProjectileMap.putIfAbsent(rum, new ArrayList<>(Arrays.asList(rumSprite, animationIndex, animationTick)));
		}
		// Creo una mappa temporanea per inserire le vecchie pairs da ricordare
		Map<Projectile, ArrayList<Integer>> temp = new HashMap<>();
		// Per ogni chiave nella mappa che uso per iterare (quindi potrebbero esserci sia vecchie che nuovi proiettili nemici)
		for (Projectile rum : enemiesProjectileMap.keySet()) {
			// Se la bolla è stata designata come da cancellare
			// (Possibile solo nei casi se colpisce un nemico o se viene cambiata forzatamente da exploded a eligibleToDelete)
			// allora NON la inserisco nella mappa che uso per iterare (per disegnarle)
			if (rum.isEligibleToDelete()) {
				continue;
			}
			// se non è eligibleToDelete allora la inserisco nella mappa temporanea con gli animationFields che aveva prima
			temp.put(rum, enemiesProjectileMap.get(rum));
		}
		// Fuori dal for assegno temp a enemiesProjectileMap
		enemiesProjectileMap = temp;
	}

	/**
	 * Metodo che carica le animazioni da disegnare.
	 */
	private void loadEnemiesProjectileAnimations() {
		// Mi carico tramite un metodo della classe che serve a caricare files le immagini necessarie
		// Le sprite del Rum normale
		BufferedImage img = LoadAndSaveFile.getSprites(LoadAndSaveFile.RUM_SPRITES);
		// L'immagine in se è una matrice di mini sprite con righe=diversi sprite e colonne=diversi frame della stessa sprite
		animationsRum = new BufferedImage[2][4];
		// Questo for annidato serve per ritagliare la matrice e inserirla dentro la lista delle immagini da disegnare
		for (int i=0; i < animationsRum.length; i++)
		{
			for (int j=0; j<animationsRum[i].length; j++)
			{
				animationsRum[i][j] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}
	}


	/**
	 * Metodo che aggiorna le animazioni da disegnare.
	 * @param rumSprite
	 * @param animationIndex
	 * @param animationTick
	 * @return
	 */
	private List<Integer> updateAnimations(int rumSprite, int animationIndex, int animationTick) {
		// Aggiorno il frame della sprite da disegnare
		animationTick++;
		if (animationTick >= animationSpeed) {
			animationTick = 0;
			animationIndex++;
			if (animationIndex >= Constants.EnemiesProjectileConstants.getEnemiesProjectileSpriteAmount(rumSprite)) {
				animationIndex = 0;
			}
		}
		// Restituisco una lista contenente il nuovo frame da disegnare e il tick attuale (serve a cambiare il frame ogni animationSpeed)
		return Arrays.asList(animationIndex, animationTick);
	}
	
	/**
	 * Metodo che imposta quale animazione da disegnare.
	 * @param rum
	 * @param rumSprite
	 * @param animationIndex
	 * @param animationTick
	 * @return
	 */
	public List<Integer> setAnimation(Projectile rum, int rumSprite, int animationIndex, int animationTick) {
		// Creo un nuovo int uguale a rumSprite
		int startAnimation = rumSprite;

		// Se il proiettile nemico è eligibleToDelete allora cambio la sprite in quella vuota
		if (rum.isEligibleToDelete()) {
			rumSprite = Constants.EnemiesProjectileConstants.ELIGIBLE_TO_DELETE;
		}
		// Se la rumSprite in input è diversa da quella che devo restituire allora resetto gli animationField
		// per disegnare una nuova animazione piena ( non flickera la sprite disegnata)
		if (startAnimation != rumSprite) {
			animationTick = 0;
			animationIndex = 0;
		}
		return Arrays.asList(rumSprite, animationIndex, animationTick);
	}

	// Chiamato ogni volta che un singolo proiettile nemico viene aggiornato ( nel gameModel.update() )
	/**
	 * Metodo richiamato da notifyObservers.
	 */
	@Override
	public void update(Observable o, Object arg) {
		loadUpdatedMap();
	}

	/**
	 * Metodo che disegna i proiettili nemici.
	 * @param g
	 */
	public void drawEnemiesProjectile(Graphics g) {
		// Per ogni pair chiave:valore nella mappa dei proiettili nemici da disegnare
		for (Entry<Projectile, ArrayList<Integer>> entry : enemiesProjectileMap.entrySet()) {
			// mi prendo la chiave
	        Projectile rum = entry.getKey();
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
 			List<Integer> m2 = setAnimation(rum, sprite , index, tick);
 			// Mi salvo nelle variabili create prima le nuove animationField aggiornate
 			sprite = m2.get(0);
 			index  = m2.get(1);
 			tick   = m2.get(2);
 			// Aggiorno nella value (lista) gli animationFields
 			attributes.set(0, sprite);
 			attributes.set(1, index);
            attributes.set(2, tick);

 			int rumX = (int) rum.getHitbox().x;
			int rumY = (int) rum.getHitbox().y;
			g.drawImage(animationsRum[sprite][index], rumX, rumY, scaledTileSize, scaledTileSize, null);
		}
	}

}

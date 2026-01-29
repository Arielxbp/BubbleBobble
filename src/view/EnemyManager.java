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

import model.EnemiesMapping;
import model.Enemy;
/**
 * Questa classe rappresenta una view dei nemici.
 */
public class EnemyManager implements Observer{

	/**
	 * ENEMIES SPRITES
	 */
	private BufferedImage[][] animationsZenChan;
	private BufferedImage[][] animationsDrunk;
	private BufferedImage[][] animationsInvader;

	/**
	 * ANIMATION SETTINGS
	 */
	// La sprite default di ogni nemico è quella che cammina/vola normalmente
	private int enemySprite = Constants.EnemyConstants.RUNNING;
	// Se animationTick supera animationSpeed, allora cambio index della sprite
	private int animationSpeed = 25;
	// Ogni istanza da disegnare avrà un suo animationTick
	private int animationTick = 0;
	// Ogni istanza da disegnare avrà un suo animationIndex
	private int animationIndex = 0;

	private int scaledTileSize = GameWindow.TILESIZE;

	/**
	 * ENEMIES ARRAYLIST
	 */
	// Copia della lista originale presa dal model (senza concurrency problems)
	// Questi enemy possono essere di diversi tipi
	private ArrayList<Enemy> enemyList;

	// Mappa che uso per iterare sui nemici da disegnare
	private Map<Enemy, ArrayList<Integer>> enemiesMap = new HashMap<>();

	/**
	 * Costruttore della classe.
	 */
	public EnemyManager() {

		loadEnemiesAnimations();

		loadUpdatedMap();
	}

	/**
	 * Metodo che carica i nemici aggiornati.
	 */
	public void loadUpdatedMap() {
		// Mi copio la lista dei nemici originale
		enemyList = new ArrayList<>(EnemiesMapping.getEnemies());
		// Per ogni nemico in questa lista copiata
		for (Enemy enemy : enemyList) {
			// Lo metto detto la mappa che uso per iterare se non presente già come chiave
			enemiesMap.putIfAbsent(enemy, new ArrayList<>(Arrays.asList(enemySprite, animationIndex, animationTick)));
		}
		// Creo una mappa temporanea che diventerà quella che uso per iterare
		Map<Enemy, ArrayList<Integer>> temp = new HashMap<>();
		// Per ogni nemico nella mappa da iterare, se esiste un nemico da cancellare lo cancello
		for (Enemy enemy: enemiesMap.keySet()) {
			if (enemy.isEligibleToDelete()) {
				continue;
			}
			// Sennò lo aggiungo alla mappa temporanea che diventerà quella che uso per iterare
			temp.put(enemy, enemiesMap.get(enemy));
		}
		// Rinnovo la mappa
		enemiesMap = temp;
	}

	/**
	 * Metodo che carica le animazioni da disegnare.
	 */
	private void loadEnemiesAnimations() {

		BufferedImage img = LoadAndSaveFile.getSprites(LoadAndSaveFile.ZENCHAN_SPRITES);
		animationsZenChan = new BufferedImage[6][4];
		for (int i=0; i < animationsZenChan.length; i++)
		{
			for (int j=0; j<animationsZenChan[i].length; j++)
			{
				animationsZenChan[i][j] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}

		img = LoadAndSaveFile.getSprites(LoadAndSaveFile.DRUNK_SPRITES);
		animationsDrunk = new BufferedImage[6][4];
		for (int i=0; i < animationsDrunk.length; i++)
		{
			for (int j=0; j<animationsDrunk[i].length; j++)
			{
				animationsDrunk[i][j] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}

		img = LoadAndSaveFile.getSprites(LoadAndSaveFile.INVADER);
		animationsInvader = new BufferedImage[6][4];
		for (int i=0; i < animationsInvader.length; i++)
		{
			for (int j=0; j<animationsInvader[i].length; j++)
			{
				animationsInvader[i][j] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}
	}

	/**
	 * Metodo che aggiorna le animazioni da disegnare.
	 * @param enemySprite
	 * @param animationIndex
	 * @param animationTick
	 * @return
	 */
	private List<Integer> updateAnimations(int enemySprite, int animationIndex, int animationTick) {
		animationTick++;
		if (animationTick >= animationSpeed) {
			animationTick = 0;
			animationIndex++;
			if (animationIndex >= Constants.EnemyConstants.getSpriteAmount(enemySprite)) {
				animationIndex = 0;
			}
		}
		return Arrays.asList(animationIndex, animationTick);
	}

	/**
	 * Metodo che imposta quale animazione da disegnare.
	 * @param enemy
	 * @param enemySprite
	 * @param animationIndex
	 * @param animationTick
	 * @return
	 */
	public List<Integer> setAnimation(Enemy enemy, int enemySprite, int animationIndex, int animationTick) {
		int startAnimation = enemySprite;


		if (!enemy.isBubbled() && enemy.getFacing().equals("left") && !enemy.isEnraged()) {
			enemySprite = Constants.EnemyConstants.LRUNNING;
		}
		if (!enemy.isBubbled() && enemy.getFacing().equals("right") && !enemy.isEnraged()) {
			enemySprite = Constants.EnemyConstants.RUNNING;
		}
		if (!enemy.isBubbled() && enemy.getFacing().equals("left") && enemy.isEnraged()) {
			enemySprite = Constants.EnemyConstants.LENRAGED;
		}
		if (!enemy.isBubbled() && enemy.getFacing().equals("right") && enemy.isEnraged()) {
			enemySprite = Constants.EnemyConstants.ENRAGED;
		}
		if (enemy.isBubbled()) {
			enemySprite = Constants.EnemyConstants.INBUBBLE;
		}
		if (enemy.isEligibleToDelete()) {
			enemySprite = Constants.EnemyConstants.ELIGIBLE_TO_DELETE;
		}
		if (startAnimation != enemySprite) {
			animationTick = 0;
			animationIndex = 0;
		}
		return Arrays.asList(enemySprite, animationIndex, animationTick);
	}

	/**
	 * Metodo che disegna i nemici.
	 * @param g
	 */
	public void drawEnemies(Graphics g)
	{
		for (Entry<Enemy, ArrayList<Integer>> entry : enemiesMap.entrySet()) {
            Enemy enemy = entry.getKey();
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
 			List<Integer> m2 = setAnimation(enemy, sprite , index, tick);
 			// Mi salvo nelle variabili create prima le nuove animationField aggiornate
 			sprite = m2.get(0);
 			index  = m2.get(1);
 			tick   = m2.get(2);
 			// Aggiorno nella value (lista) gli animationFields
 			attributes.set(0, sprite);
 			attributes.set(1, index);
            attributes.set(2, tick);

 			int enemyX = (int) enemy.getHitbox().x;
			int enemyY = (int) enemy.getHitbox().y;

			//(tipo un ID se vogliamo)
			// Se il tipo è 1 allora si tratta di Zen-Chan
			if (enemy.getType()==1) {
				g.drawImage(animationsZenChan[sprite][index], enemyX, enemyY, scaledTileSize, scaledTileSize, null);
			}
			// Se il tipo è 2 allora si tratta di Drunk
			else if (enemy.getType()==2) {
				g.drawImage(animationsDrunk[sprite][index], enemyX, enemyY, scaledTileSize, scaledTileSize, null);
			}
			// Se il tipo è 3 allora si tratta di Invader
			else if (enemy.getType()==3) {
				g.drawImage(animationsInvader[sprite][index], enemyX, enemyY, scaledTileSize, scaledTileSize, null);
			}
        }
	}

	/**
	 * Each of the enemies model will call this update when they get updated
	 */

	/**
	 * Metodo richiamato da notifyObservers.
	 */
	@Override
	public void update(Observable o, Object arg) {
		loadUpdatedMap();
	}
}

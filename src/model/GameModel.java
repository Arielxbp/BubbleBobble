package model;

import java.util.ArrayList;
import java.util.Observable;
import java.util.Random;

/**
 * Questa class rappresenta il modello del gioco.
 */
public class GameModel extends Observable{

	private static boolean gameOver;
	private static boolean gameWon;
	private static boolean stopped;

	private Player player;


	/**
	 * Spawner powerUps Settings
	 */

	private Random random = new Random();
	private static boolean pauseSpawner;

	protected static int ogSpawnTime = 500;
	protected static int spawnTime = 500; // Periodo fra un spawn di un powerUp
	protected static int startSpawnTime = 0; // Ogni volta che arriva a 500, quindi spawnTime, viene creato un nuovo powerUp casuale

	private static int powerUpTimeEffect = 0;

	/**
	 * Costruttore della classe.
	 */
	public GameModel() {

		gameOver = false;
		gameWon = false;
		stopped = false;
		pauseSpawner = false;
		// Resetto lo score
		ScoreSystem.resetScore();
		// Quando inizializzo una nuova istanza di GameModel il livello attuale è il primo
		TilesC.currentLevelData = TilesC.levelOneData;

		// Dopo aver inserito il data del livello attuale inizializzo le entità (hanno bisogno dei dati del livello per inizializzarsi)
		initEntities();

		initPowerUpSpawner();

		// Resetto tutti i condizionali del caso
		resumeGame();
	}

	/**
	 * Metodo che aggiorna tutto quello che è il gioco: player, nemici, bolle, proiettili nemici e powerUp.
	 * <p> Notifica in seguito i suoi osservatori.
	 */
	public void update() {

		// Se il player ha superato l'ultimo livello cadendo nel buco dell'ottavo livello quando non sono più presenti nemici allora ha vinto
		// Queste condizioni vengono controllate nella classe del player (quando cade nei buchi) e se il livello è il livello 8 allora
		// dal metodo presente nel player si setterà gameModel.setGameWon a true
		if (getGameWon() || getGameOver()) {
			stopped = true;
			setChanged();
			notifyObservers();
			return;
		}


		// Se un powerUp è in effetto ( lo sappiamo perché quando viene startato il powerUpTimeEffect, esiste un metodo che lo setta a 100
		if (powerUpTimeEffect > 0) {
			powerUpTimeEffect--;
		}
		// Se invece è 0 ( quindi è finito l'effetto del powerUp )
		else {
			// Se lo spawnTime è diverso da quello default=500 e se il tempo del powerUp è terminato, allora lo resetto al default
			if (spawnTime!=500) {
				setSpawntime(GameModel.ogSpawnTime);
			}
		}

		// Aumento il tempo finché non arriva a 1000 e spawna un powerUp (poi lo resetta da solo per ricominciare)
		updateSpawner();

		player.update();
		// Aggiungere le altre entita'

		for (Enemy enemy : new ArrayList<>(EnemiesMapping.getEnemies())) {
			enemy.update(); // prima aggiorno

			/**
			 * dentro il metodo update(riga sopra) del enemy specifico si controlla se una qualsiasi bolla colpisce il nemico
			 * Se esiste questa bolla che colpisce il nemico, allora il nemico avrà isBubbled=True
			 * e la bolla che lo colpisce avrà eligibleToDelete=True
			 */
			// Controllo se il player ha toccato il nemico
			if (CollisionCheck.isTouchingPlayer(player, enemy)) {

				// Se viene toccato dal player mentre è bubblato allora il enemy diventa eligibleToDelete
				if (enemy.isBubbled()) {
					enemy.setEligibleToDelete(true);
				}
				// Mentre se il nemico non è bubblato E VIENE TOCCATO DAL PLAYER allora perde una vita ->
				else if(!enemy.isBubbled()) {
					// Ma solo se il player non è invincibile
					if (!player.isInvincible()) {
						player.loseHealth();
						player.startInvincibility();
					}
					// Se dopo aver perso un cuore raggiunge 0 cuori allora gameOver
					if (!player.isAlive()) {
						setGameOver(true);
					}
				}
			}
		}

		for (Bubble bubble : new ArrayList<>(getBubbles())) {
			bubble.update();
		}

		for (Rum rum : new ArrayList<>(getRums())) {
			rum.update();
		}

		for (PowerUp powerUp : new ArrayList<>(getPowerUps())) {
			powerUp.update();
			// Controllo se il player ha toccato il powerUp
			if (CollisionCheck.isTouchingPlayer(player, powerUp)) {

				// Se è una Thunder bubble
				if (powerUp instanceof ThunderBubble) {
					// verso sinistra (se direction==-1) o verso destra (se direction==1)
					switch (player.getFacing()) {
					case "left":
						((ThunderBubble) powerUp).setDirection(-1);
						break;
					case "right":
						((ThunderBubble) powerUp).setDirection(1);
						break;
					}
				}
				// Se non è una Thunder bubble, quindi solo powerUp normale ed è stato preso dal player
				else {
					powerUp.applyEffect();
					powerUp.setEligibleToDelete(true);
				}
			}
		}
		setChanged();
		notifyObservers();

	}


	/**
	 * Metodo che inizializza tutte le entità del gioco.
	 */
	private void initEntities() {
		this.player = new Player();

		// Pulisco la mappa dei nemici in quanto sto inizializzando un nuovo gameModelzz
		EnemiesMapping.resetEnemiesList();
		// Init only one level of enemies
		EnemiesMapping.insertEnemies(TilesC.currentLevelData); // Come argomento inserire il TilesC del livello, ovvero la matrice int[][]

		// Da implementare: metodo che usa insertEnemies quando si cambia livello e che di default quando si chiama initEnties
		// lo fa per il primo livello
	}

	// Inizializza un nuovo spawner di powerUps
	/**
	 * Metodo che inizializza lo spawn dei powerUps.
	 */
	private void initPowerUpSpawner() {
		if (startSpawnTime!=0) {
			startSpawnTime = 0;
		}

	}


	/**
	 * Metodo che aggiorna lo spawner dei powerUps.
	 */
	private void updateSpawner() {

		if (getPauseSpawner()) {
			return;
		}

		if (startSpawnTime < spawnTime) {
			startSpawnTime++;

		}
		// Se però sono finiti i nemici presenti nel livello attuale allora non spawno più powerUps
		else if (!(EnemiesMapping.getEnemies().size()==0)) {
			// Finché non trovo posizione adatta casuale continuo
			int powerUpX = 0;
			int powerUpY = 0;
			while (true) {
				int tryX = (int)(Math.random() * 10 + 1);
				int tryY = (int)(Math.random() * 13 + 1);

				// Se ho trovato posizione adatta break dal while
				if (TilesC.canPlace(tryX, tryY)) {
					powerUpX = tryY*48-1;
					powerUpY = tryX*48;
					break;
				}
			}
			// Intero da 0 a 10 (quindi 11 possibili casi) (10 powerUp e 1 Thunder bubble)
			int powerUpType = random.nextInt(11);
			switch (powerUpType) {
			case 0:
				new ThunderBubble(powerUpX, powerUpY);
				break;
			case 1:
				new Candy(powerUpX, powerUpY, "PinkCandy");
				break;
			case 2:
				new Candy(powerUpX, powerUpY, "BlueCandy");
				break;
			case 3:
				new Candy(powerUpX, powerUpY, "YellowCandy");
				break;
			case 4:
				new Ring(powerUpX, powerUpY, "PinkRing");
				break;
			case 5:
				new Ring(powerUpX, powerUpY, "RedRing");
				break;
			case 6:
				new Ring(powerUpX, powerUpY, "BlueRing");
				break;
			case 7:
				new Lantern(powerUpX, powerUpY, "BlueLantern");
				break;
			case 8:
				new Lantern(powerUpX, powerUpY, "YellowLantern");
				break;
			case 9:
				new Clock(powerUpX, powerUpY, "Clock");
				break;
			case 10:
				new MagicCloak(powerUpX, powerUpY, "MagicCloak");
				break;
			}
			// Resetto lo spawnTime
			startSpawnTime = 0;

		}
	}

	/**
	 * Metodo che restituisce se la partita è stata vinta o no.
	 * @return
	 */
	public static boolean getGameWon() {
		return gameWon;
	}

	/**
	 * Metodo che imposta se la partita è stata vinta o no.
	 * @param gameWon
	 */
	public static void setGameWon(boolean gameWon) {
		GameModel.gameWon = gameWon;
	}

	/**
	 * Metodo che restituisce se la partita è stata persa o no.
	 * @return
	 */
	public static boolean getGameOver() {
		return gameOver;
	}

	/**
	 * Metodo che imposta se la partita è stata persa o no.
	 * @param gameOver
	 */
	public static void setGameOver(boolean gameOver) {
		GameModel.gameOver = gameOver;
	}


	/**
	 * Metodo che restituisce l'istanza del Player.
	 * @return
	 */
	public Player getPlayerModel() {
		return player;
	}

	/**
	 * Metodo che restituisce la lista dei nemici.
	 * <p> Chiama il metodo che restituisce la lista dei nemici presente nella classe {@code EnemiesMapping}.
	 * @return
	 */
	public static ArrayList<Enemy> getEnemies() {
		return EnemiesMapping.getEnemies();
	}

	/**
	 * Metodo che restituisce la lista delle bolle. 
	 * <p> Chiama il metodo che restituisce la lista delle bolle presente nella classe {@code Bubble}.
	 * @return
	 */
	public static ArrayList<Bubble> getBubbles() {
		return Bubble.getBubbles();
	}

	/**
	 * Metodo che restituisce la lista dei proiettili nemici (Rum). 
	 * <p> Chiama il metodo che restituisce la lista dei proiettili nemici presente nella classe {@code Rum}.
	 * @return
	 */
	public static ArrayList<Rum> getRums(){
		return Rum.getRums();
	}

	/**
	 * Metodo che restituisce la lista dei powerUps. 
	 * <p> Chiama il metodo che restituisce la lista dei powerUps presente nella classe {@code PowerUp}.
	 * @return
	 */
	public static ArrayList<PowerUp> getPowerUps(){
		return PowerUp.getPowerUps();
	}

	/**
	 *  Metodo che fa cominciare la durata dell'effetto dei powerUp inerenti allo spawn dei PowerUp.
	 */
	public static void startPowerUpTimeEffect() {
		powerUpTimeEffect = 500;
	}

	/**
	 * Metodo che imposta lo spawnTime dei powerUp.
	 * <p> Usato per ridurre il tempo di spawn dei powerUp, usato quando il player prende il magic cloak powerUp.
	 */
	public static void setSpawntime(int spawnTime) {
		GameModel.spawnTime = spawnTime;
	}

	/**
	 * Metodo che restituisce lo spawnTime dei powerUp.
	 * @return
	 */
	public static int getSpawnTime() {
		return spawnTime;
	}

	/**
	 * Metodo che restituisce lo spawnTime originale dei powerUp.
	 * @return
	 */
	public static int getOgSpawnTime() {
		return ogSpawnTime;
	}

	/**
	 * Metodo che restituisce se la partita attuale è finita a seguito di gameWon o gameOver.
	 * @return
	 */
	public static boolean getStopped() {
		return stopped;
	}

	/**
	 * Metodo che mette in pausa la partita.
	 */
	public static void pauseGame() {
		// Uso il powerUp del Clock per "Pausare il gioco"
		Enemy.setFrozen(true);
		// Aumento il tempo del powerUp del Clock a infinito
		Enemy.setPowerUpTimeEffectForPausing();
		// Fermo anche la generazione dei powerUp
		setPauseSpawner(true);
	}

	/**
	 * Metodo che fa riprende la partita.
	 */
	public static void resumeGame() {
		// Uso il powerUp del Clock per "riprendere il gioco"
		Enemy.setFrozen(false);
		// Resetto a default il tempo del powerUp del Clock
		Enemy.setPowerUpTimeEffectForResuming();
		// Riprendo la generazione dei powerUp
		setPauseSpawner(false);
	}

	/**
	 * Metodo che mette in pausa lo spawn dei PowerUp.
	 * @param pause
	 */
	public static void setPauseSpawner(boolean pause) {
		pauseSpawner = pause;
	}

	/**
	 * Metodo che restituisce se lo spawn dei powerUp è stato fermato o no.
	 * @return
	 */
	public static boolean getPauseSpawner() {
		return pauseSpawner;
	}
}

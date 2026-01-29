package model;

/**
 * Questa classe astratta rappresenta quello che deve essere un nemico.
 */
public abstract class Enemy extends Entity{

	protected int enemyType;

	protected boolean eligibleToDelete;
	protected boolean bubbled = false;
	protected int bubbledSpeed = -1;
	protected boolean enraged;
	private String facing = "right"; // di default è verso destra
	protected boolean thunderHitted = false;


	protected static boolean isFrozen = false;
	protected static int powerUpTimeEffect = 0;

	/**
	 * Costruttore della classe.
	 * @param x
	 * @param y
	 * @param enemyType
	 */
	public Enemy(int x, int y, int enemyType) {
		super(x, y);
		this.enemyType = enemyType;
		initHitbox(x,y-1);
		this.eligibleToDelete = false;
	}

	/**
	 * Metodo che restituisce se il nemico è bloccato o meno grazie a un powerUp.
	 * @return
	 */
	public static boolean getFrozen() {
		return isFrozen;
	}

	/**
	 * Metodo che imposta se il nemico è bloccato o meno grazie a un powerUp.
	 * @param frozen
	 */
	public static void setFrozen(boolean frozen) {
		isFrozen = frozen;
	}

	/**
	 * Quanto dura l'effetto dei powerUp inerenti alle bubble
	 *  Metodo che fa cominciare la durata dell'effetto dei powerUp inerenti ai nemici (orologio).
	 */
	public static void startPowerUpTimeEffect() {
		powerUpTimeEffect = 500;
	}

	/**
	 * Metodo che imposta la durata dell'effetto del powerUp orologio a infinito.
	 * <p> Usato per mettere in pausa il gioco.
	 */
	public static void setPowerUpTimeEffectForPausing() {
		powerUpTimeEffect = -1;
	}

	/**
	 * Metodo che imposta la durata dell'effetto del powerUp orologio a default.
	 * <p> Usato per riprendere il gioco.
	 */
	public static void setPowerUpTimeEffectForResuming() {
		powerUpTimeEffect = 0;
	}

	/**
	 * Metodo che aggiorna il nemico.
	 * <p> In seguito notifica i suoi osservatori.
	 */
	public void update() {
		setChanged();
		notifyObservers();
	}

	/**
	 * Metodo che restituisce l'identificatore del nemico.
	 * @return
	 */
	public int getEnemyType() {
		return enemyType;
	}

	/**
	 * Metodo astratto che serve per restituire l'identificatore del nemico.
	 * @return
	 */
	public abstract int getType();

	/**
	 * Metodo che restituisce in che direzione sta guardando il nemico.
	 * @return
	 */
	public String getFacing() { return facing;}
	
	/**
	 * Metodo che imposta in che direzione guarda il nemico.
	 * @param facing
	 */
	public void setFacing(String facing) { this.facing = facing; }

	/**
	 * Metodo che restituisce se il nemico è intrappolato in una bolla.
	 * @return
	 */
	public boolean isBubbled() { return bubbled; }
	/**
	 * Metodo che imposta se il nemico è intrappolato in una bolla.
	 * @param bubbled
	 */
	public void setBubbled(boolean bubbled) { this.bubbled = bubbled; }

	/**
	 * Metodo che restituisce se il nemico è arrabbiato.
	 * @return
	 */
	public boolean isEnraged() { return enraged; }

	/**
	 * Metodo che imposta se il nemico è arrabbiato.
	 * @param enraged
	 */
	public void setEnraged(boolean enraged) { this.enraged = enraged; }

	// Probabilmente questo boolean touchedWhenBubbled lo cambierò
	// chiamando i metodi isCollisioneConPlayer && isBubbled
	// quindi si

	/**
	 * Metodo che imposta se questo nemico è da cancellare o no.
	 * @param eligible
	 */
	public void setEligibleToDelete(boolean eligible) {
		this.eligibleToDelete = eligible;
	}

	/**
	 * Metodo che restituisce se questo nemico è da cancellare o no.
	 * @return
	 */
	public boolean isEligibleToDelete() {
		return eligibleToDelete;
	}

	/**
	 * Metodo che imposta se questo nemico viene colpito da una bolla tuono.
	 * @param thunderHitted
	 */
	public void setThunderHitted(boolean thunderHitted) {
		this.thunderHitted = thunderHitted;
	}

	/**
	 * Metodo che restituisce se questo nemico viene colpito da una bolla tuono.
	 */
	public boolean isThunderHitted() {
		return thunderHitted;
	}
}

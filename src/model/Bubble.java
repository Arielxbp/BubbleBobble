package model;

import java.awt.geom.Rectangle2D;
import java.util.ArrayList;

/**
 * Questa classe rappresenta il modello di una bolla del gioco.
 */
public class Bubble extends Projectile{

	private Rectangle2D.Float hitbox;
	private int direction;
	private boolean exploded;

	private static int powerUpTimeEffect = 0;

	private static int ogBubbleSpeed = 4;
	private static int bubbleSpeed = 4;

	private int startX = 0;

	private static int ogMaxDistance = 250;
	private static int maxDistance = 250; // Quanto vale la distanza massima di una bubble, ovvero quanto lontano può andare dal suo spawn

	// Effetto Speciale settato quando il player prende il redRing
	private static boolean redRingEffect = false;


	private boolean eligibleToDelete;
	private ArrayList<Bubble> bubblesToDelete = new ArrayList<>();

	private int timeInitFromExplodedToDeleted = 0;
	private int timeFromExplodedToDeleted = 10; // Periodo di tempo prima che la bolla da esplosa diventa da cancellare

	private int timeInitStopped = 0; // Init del tempo per esplodere se raggiunto maxDistance
	private int timeToExplode = 1000; // Periodo di tempo prima esploda se ha raggiunto maxDistance

	protected static ArrayList<Bubble> bubbles = new ArrayList<>();



	/**
	 * Costruttore della classe.
	 * @param x
	 * @param y
	 * @param direction
	 */
	public Bubble(int x, int y, int direction) {
		hitbox = new Rectangle2D.Float(x,y, 48, 48);
		this.direction = direction;
		this.eligibleToDelete = false;
		startX = 0;

		// Se il static redRingEffect è true
		if (redRingEffect) {
			ScoreSystem.addScore(100);
		}

		bubbles.add(this);
	}

	/**
	 * Metodo che aggiorna la logica della bolla.
	 * <p> Notifica in seguito i suoi osservatori.
	 */
	public void update() {

		// RICORDO CHE ELIGIBLETODELETE >>> EXPLODED QUANDO SI PARLA DI DISEGNARLO

		// Se un powerUp è in effetto
		if (powerUpTimeEffect > 0) {
			powerUpTimeEffect--;
		}
		// Se invece è 0
		else {
			// Se uno dei due ha subito un effetto speciale lo ricambio a quello default
			if (Bubble.getMaxDistance()!=250) {
				Bubble.setMaxDistance(ogMaxDistance);
			}
			if (Bubble.getSpeed()!=4) {
				Bubble.setSpeed(ogBubbleSpeed);
			}
			if (Bubble.redRingEffect) {
				Bubble.setRedRingEffect(false);
			}
		}

		// Se lo stato exploded è true
		if (exploded) {
			// Se la durata di tempo per diventare da exploded a da cancellare non viene raggiunto -> aumento di 1 la durata che ha attualmente
			if (timeInitFromExplodedToDeleted < timeFromExplodedToDeleted) {
				timeInitFromExplodedToDeleted++;
			}
			// Se la durata di tempo per diventare da exploded a da cancellare viene raggiunto allora cambio il suo stato di isEligibleToDelete a true
			else if (timeInitFromExplodedToDeleted == timeFromExplodedToDeleted) {
				setEligibleToDelete(true);
			}
		}

		// Se è eligibleToDelete, che è vero solo se questa bolla ha toccato un nemico allora lo aggiungo
		// alla lista delle bolle da cancellare
		if (isEligibleToDelete()) {
			bubblesToDelete.add(this);
		}
		// Aggiorno la posizione ( ATTENZIONE, durante l'esecuzione di questo metodo POSSONO essere designate come esplose)
		updatePosition();
		// Controllo se la bolla deve diventare esplosa (non cancello ancora la bolla anche se ha lo stato esplosa==true)
		checkIfExploded();
		// Prima aggiorno la posizione della bolla e poi notifico tutti gli osservatori così gli aggiornamenti vengono disegnati subito
		setChanged();
		notifyObservers();

		// Cancello tutte le bolle designate "da cancellare"
		deleteBubblesToDelete();
	}

	/**
	 * Metodo che cancella le bolle da cancellare.
	 */
	private void deleteBubblesToDelete() {
		for (Bubble bubble : bubblesToDelete) {
			bubbles.remove(bubble);
		}
	}

	/**
	 * Metodo che controlla se la bolla è esplosa.
	 */
	public void checkIfExploded() {

		// Se ho raggiunto il soffitto esplode
		if (hitbox.y < 48) {
			setExploded(true);
		}
		// Se tocca il muro non esplode
		if (hitbox.x < 48 || hitbox.x > 671 ) { return; }

		// alto sinistra
		if (CollisionCheck.isSolid(hitbox.x, hitbox.y+1, TilesC.currentLevelData)) {
			setExploded(true);
		}
		// basso destra
		if (CollisionCheck.isSolid(hitbox.x+hitbox.width, hitbox.y+hitbox.height-1, TilesC.currentLevelData)) {
			setExploded(true);
		}
		// alto destra
		if (CollisionCheck.isSolid(hitbox.x+hitbox.width, hitbox.y+1, TilesC.currentLevelData)) {
			setExploded(true);
		}
		// basso sinistra
		if (CollisionCheck.isSolid(hitbox.x, hitbox.y+hitbox.height-1, TilesC.currentLevelData)) {
			setExploded(true);
		}
	}

	/**
	 * Metodo che aggiorna la posizione della bolla.
	 */
	public void updatePosition() {
		// Se la bolla è esplosa non deve cambiare x
		if (isExploded()) {
			hitbox.x = hitbox.x;
		}
		// Se invece la bolla non ha lo stato esplosa==true
		else {
			// Se ha raggiunto la distanza massima
			if (Math.abs(startX) > maxDistance) {
				// Fermo la x
				hitbox.x = hitbox.x;
				// Comincia a salire in y
				hitbox.y += -1;
				// Se tocca un blocco mentre sta salendo prima del tetto allora esplode lo stesso
				// alto sinistra
				if (CollisionCheck.isSolid(hitbox.x, hitbox.y+1, TilesC.currentLevelData)) {
					setExploded(true);
				}
				// alto destra
				if (CollisionCheck.isSolid(hitbox.x+hitbox.width, hitbox.y+1, TilesC.currentLevelData)) {
					setExploded(true);
				}
				// Se il tempo richiesto per esplodere non è stato raggiunto -> lo aumento
				if (timeInitStopped < timeToExplode) {
					this.timeInitStopped++;
				}
				// Se il tempo per esplodere da quanto ha raggiunto il maxDistance è stato raggiunto allora setto exploded a true
				else if (timeInitStopped==this.timeToExplode) {
					this.setExploded(true);
				}
				return;
			}
			// Se quindi non ha raggiunto la distanza massima
			// Se è contro il muro allora sale un pò prima di esplodere
			if (hitbox.x < 48 || hitbox.x > 671) {
				// Comincia a salire in y
				hitbox.y += -1;

				// Se il tempo richiesto per esplodere non è stato raggiunto -> lo aumento
				if (timeInitStopped < timeToExplode) {
					this.timeInitStopped++;
				}
				// Se il tempo per esplodere da quanto ha raggiunto il maxDistance è stato raggiunto allora setto exploded a true
				else if (timeInitStopped==this.timeToExplode) {
					this.setExploded(true);
				}
			}
			// Se non è esplosa e non ha raggiunto la distanza massima e se non è contro il muro allora aggiorno la x
			// verso sinistra (se direction==-1) o verso destra (se direction==1)
			else {
				hitbox.x += direction * bubbleSpeed;
				startX += direction * bubbleSpeed;
			}
		}

	}

	/**
	 * Metodo che imposta la cancellazione della bolla.
	 * @param eligible
	 */
	public void setEligibleToDelete(boolean eligible) {
		this.eligibleToDelete = eligible;
	}

	/**
	 * Metodo che controlla se la bolla è da cancellare.
	 */
	@Override
	public boolean isEligibleToDelete() {
		return eligibleToDelete;
	}

	//Quanto dura l'effetto dei powerUp inerenti alle bubble
	/**
	 * Metodo che fa cominciare la durata dell'effetto dei powerUp inerenti alla bolla.
	 */
	public static void startPowerUpTimeEffect() {
		powerUpTimeEffect = 500;
	}

	/**
	 * Metodo che imposta la velocità della bolla.
	 * @param speed
	 */
	public static void setSpeed(int speed) {
		bubbleSpeed = speed;
	}

	/**
	 * Metodo che restituisce la velocità della bolla.
	 * @return
	 */
	public static int getSpeed() {
		return bubbleSpeed;
	}

	/**
	 * Metodo che imposta la distanza massima della bolla.
	 * @param distance
	 */
	public static void setMaxDistance(int distance) {
		maxDistance = distance;
	}

	/**
	 * Metodo che restituisce la distanza massima della bolla.
	 * @return
	 */
	public static int getMaxDistance() {
		return maxDistance;
	}

	/**
	 * Metodo che restituisce la velocità originale della bolla.
	 * @return
	 */
	public static int getOgBubbleSpeed() {
		return ogBubbleSpeed;
	}

	/**
	 * Metodo che restituisce la distanza massima originale della bolla.
	 * @return
	 */
	public static int getOgMaxDistance() {
		return ogMaxDistance;
	}

	/**
	 * Metodo che restituisce il hitbox della bolla.
	 */
	@Override
	public Rectangle2D.Float getHitbox() {
		return hitbox;
	}

	/**
	 * Metodo che restituisce la lista delle bolle attualmente presenti.
	 * @return
	 */
	public static ArrayList<Bubble> getBubbles() {
		return bubbles;
	}

	/**
	 * Metodo che restituisce se l'effetto speciale del RedRing è attivo o meno.
	 * @return
	 */
	public static boolean isRedRingEffect() {
		return redRingEffect;
	}

	/**
	 * Metodo che imposta l'effetto speciale del RedRing.
	 * @param redRingEffect
	 */
	public static void setRedRingEffect(boolean redRingEffect) {
		Bubble.redRingEffect = redRingEffect;
	}

	/**
	 * Metodo che restituisce se la bolla è esplosa o meno.
	 * @return
	 */
	public boolean isExploded() { return exploded; }
	
	/**
	 * Metodo che imposta se la bolla esplode o meno.
	 * @param exploded
	 */
	public void setExploded(boolean exploded) {
		this.exploded = exploded;
	}
}

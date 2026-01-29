package model;

import java.awt.geom.Rectangle2D;
import java.util.ArrayList;

/**
 * Questa classe rappresenta un modello di proiettile nemico di tipo Rum.
 */
public class Rum extends Projectile{

	private Rectangle2D.Float hitbox;
	private int direction;


	private float rumSpeed = 4f;

	private int startX = 0;
	private int maxDistance = 500; // Quanto vale la distanza massima di un Rum, ovvero quanto lontano può andare dal suo spawn

	private boolean eligibleToDelete;
	private ArrayList<Rum> rumsToDelete = new ArrayList<>();

	private int timeInitStopped = 0; // Init del tempo per esplodere se raggiunto maxDistance
	private int timeToCancel = 1000; // Periodo di tempo prima esploda se ha raggiunto maxDistance

	protected static ArrayList<Rum> rums = new ArrayList<>();

	/**
	 * Costruttore della classe.
	 * @param x
	 * @param y
	 * @param direction
	 */
	public Rum(int x, int y, int direction) {
		hitbox = new Rectangle2D.Float(x,y, 48, 48);
		this.direction = direction;
		this.eligibleToDelete = false;

		startX = 0;
		rums.add(this);
	}

	/**
	 * Metodo che aggiorna la logica del Rum (proiettile nemico).
	 * <p> Notifica in seguito i suoi osservatori.
	 */
	public void update() {

		// RICORDO CHE ELIGIBLETODELETE >>> EXPLODED QUANDO SI PARLA DI DISEGNARLO


		// Se è eligibleToDelete, che è vero solo se questa bolla ha toccato un nemico allora lo aggiungo
		// alla lista delle bolle da cancellare
		if (isEligibleToDelete()) {
			rumsToDelete.add(this);
		}
		// Aggiorno la posizione ( ATTENZIONE, durante l'esecuzione di questo metodo POSSONO essere designate come esplose)
		updatePosition();
		// Controllo se deve essere cancellata perché tocca il player o tocca un blocco
		checkIfToBeDeleted();
		// Prima aggiorno la posizione della bolla e poi notifico tutti gli osservatori così gli aggiornamenti vengono disegnati subito
		setChanged();
		notifyObservers();

		// Cancello tutte le bolle designate "da cancellare"
		deleteRumsToDelete();
	}

	/**
	 * Metodo che cancella i proiettili nemici (Rum) da cancellare.
	 */
	private void deleteRumsToDelete() {
		for (Rum rum : rumsToDelete) {
			rums.remove(rum);
		}
	}

	/**
	 * Metodo che controlla se questo proiettile nemico (Rum) deve essere cancellato.
	 */
	public void checkIfToBeDeleted() {

		// Se tocca il muro non esplode
		if (hitbox.x < 48 || hitbox.x > 671 ) { return; }

		// alto sinistra
		if (CollisionCheck.isSolid(hitbox.x, hitbox.y+1, TilesC.currentLevelData)) {
			setEligibleToDelete(true);
		}
		// basso destra
		if (CollisionCheck.isSolid(hitbox.x+hitbox.width, hitbox.y+hitbox.height, TilesC.currentLevelData)) {
			setEligibleToDelete(true);
		}
		// alto destra
		if (CollisionCheck.isSolid(hitbox.x+hitbox.width, hitbox.y+1, TilesC.currentLevelData)) {
			setEligibleToDelete(true);
		}
		// basso sinistra
		if (CollisionCheck.isSolid(hitbox.x, hitbox.y+hitbox.height, TilesC.currentLevelData)) {
			setEligibleToDelete(true);
		}
	}

	/**
	 * Metodo che aggiorna la posizione del proiettile nemico (Rum).
	 */
	public void updatePosition() {

		if (hitbox.x < 48 || hitbox.x > 671) {
			setEligibleToDelete(true);
		}

		// Se ha raggiunto la distanza massima
		if (Math.abs(startX) > maxDistance) {
			setEligibleToDelete(true);
			}
		// Se quindi non ha raggiunto la distanza massima
		// Se il tempo richiesto per esplodere non è stato raggiunto -> lo aumento
		if (timeInitStopped < timeToCancel) {
			this.timeInitStopped++;
		}
		// Se il tempo per esplodere da quanto ha raggiunto il maxDistance è stato raggiunto allora setto exploded a true
		else if (timeInitStopped==this.timeToCancel) {
			this.setEligibleToDelete(true);
		}
		// Se non ha raggiunto la distanza massima allora aggiorno la x
		// verso sinistra (se direction==-1) o verso destra (se direction==1)

		hitbox.x += direction * rumSpeed;
		startX += direction * rumSpeed;
	}

	/**
	 * Metodo che imposta se questo proiettile nemico (Rum) deve essere cancellato o no.
	 * @param eligible
	 */
	public void setEligibleToDelete(boolean eligible) {
		this.eligibleToDelete = eligible;
	}

	/**
	 * Metodo che restituisce se questo proiettile nemico (Rum) deve essere cancellato o no.
	 */
	@Override
	public boolean isEligibleToDelete() {
		return eligibleToDelete;
	}

	/**
	 * Metodo che imposta la velocità di questo proiettile nemico (Rum).
	 * @param speed
	 */
	public void setRumSpeed(int speed) {
		this.rumSpeed = speed;
	}

	/**
	 * Metodo che imposta la distanza massima di questo proiettile nemico (Rum).
	 * @param distance
	 */
	public void setMaxDistance(int distance) {
		this.maxDistance = distance;
	}

	/**
	 * Metodo che restituisce l'hitbox di questo proiettile nemico (Rum).
	 */
	@Override
	public Rectangle2D.Float getHitbox() {
		return hitbox;
	}

	/**
	 * Metodo che restituisce la lista dei proiettili nemici (Rums).
	 * @return
	 */
	public static ArrayList<Rum> getRums() {
		return rums;
	}
}

package model;

import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Observable;

/**
 * Questa classe astratta rappresenta cosa deve essere un PowerUp.
 */
public abstract class PowerUp extends Observable{

	// Hitbox
	protected Rectangle2D.Float hitbox;

	protected String identifier;

	// Se possibile cancellare il PowerUp dopo averlo preso quindi: NOTEXPL -> EXPL -> ELIGIBLETODELETE
	protected boolean eligibleToDelete = false;

	// Lista dei powerUp da cancellare dalla lista
	protected static ArrayList<PowerUp> powerUpsToDelete = new ArrayList<>();

	// Lista dei powerUps presenti nel gioco
	protected static ArrayList<PowerUp> powerUps = new ArrayList<>();


	/**
	 * Costruttore della classe.
	 * @param x
	 * @param y
	 */
	public PowerUp(int x, int y) {
		// Init hitbox
		this.hitbox = new Rectangle2D.Float(x,y,48,48);
		// Aggiungo questo nuovo powerUp alla lista dei powerUps
		powerUps.add(this);
	}

	/**
	 * Metodo astratto che aggiorna il PowerUp.
	 * <p> Deve notificare in seguito gli osservatori di questo powerUp.
	 */
	public abstract void update();

	/**
	 * Metodo astratto che deve restituire l'identificatore del powerUp.
	 * @return
	 */
	public abstract String getIdentifier();

	/**
	 * Metodo astratto che deve applicare l'effetto del powerUp.
	 */
	public abstract void applyEffect();

	/**
	 * Metodo che cancella le powerUp da cancellare.
	 */
	public static void deletePowerUpsToDelete() {
		for (PowerUp powerUp: powerUpsToDelete) {
			powerUps.remove(powerUp);
		}
	}

	/**
	 * Metodo che restituisce la lista dei powerUp.
	 * @return
	 */
	public static ArrayList<PowerUp> getPowerUps() {
		return powerUps;
	}

	/**
	 * Metodo che restituisce l'hitbox del powerUp.
	 * @return
	 */
	public Rectangle2D.Float getHitbox() {
		return hitbox;
	}

	/**
	 * Metodo che restituisce se questo powerUp deve essere cancellato o no.
	 */
	public boolean isEligibleToDelete() {
		return eligibleToDelete;
	}

	/**
	 * Metodo che imposta se questo powerUp deve essere cancellato o no.
	 * @param eligibleToDelete
	 */
	public void setEligibleToDelete(boolean eligibleToDelete) {
		this.eligibleToDelete = eligibleToDelete;
	}
}

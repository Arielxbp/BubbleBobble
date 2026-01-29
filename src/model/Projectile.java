package model;

import java.awt.geom.Rectangle2D;
import java.util.Observable;

/**
 * Questa classe rappresenta un modello di proiettle.
 */
public abstract class Projectile extends Observable{

	private Rectangle2D.Float hitbox;
	private int direction;

	private int startX;
	private int maxDistance;

	private boolean eligibleToDelete;


	/**
	 * Costruttore della classe.
	 */
	public Projectile() {}

	/**
	 * Metodo astratto che deve restituisce se questo proiettile deve essere cancellato o no.
	 * @return
	 */
	public abstract boolean isEligibleToDelete();

	/**
	 * Metodo astratto che deve restituire l'hitbox di questo proiettile.
	 * @return
	 */
	public abstract Rectangle2D.Float getHitbox();
}

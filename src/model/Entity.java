package model;

import java.awt.geom.Rectangle2D;
import java.util.Observable;

/**
 * Questa classe rappresenta un'entità del gioco.
 */
public abstract class Entity extends Observable
{
	protected int x;
	protected int y;
	protected boolean alive = true;
	protected Rectangle2D.Float hitbox;

	/**
	 * GRAVITY SETTINGS
	 */

	protected float airSpeed = 0f;
	protected float gravity = 0.04f*3; // 3 sarebbe lo scale
	protected float jumpSpeed = -2.25f*3;
	protected boolean inAir = false;
	
	/**
	 * Costruttore della classe.
	 * @param x
	 * @param y
	 */
	public Entity(int x, int y)
	{
		this.x = x;
		this.y = y;

	}

	/**
	 * Metodo che inizializza l'hitbox dell'entità.
	 * @param x
	 * @param y
	 */
	protected void initHitbox(float x, float y) {
		hitbox = new Rectangle2D.Float(x, y, 48, 48);

	}


	/**
	 * Metodo che restituisce l'hitbox dell'entità.
	 * @return
	 */
	public Rectangle2D.Float getHitbox() {
		return hitbox;
	}


}

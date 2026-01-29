package model;

/**
 * Questa classe rappresenta la bolla speciale: bolla tuono. (Fa comunque parte dei PowerUps)
 */
public class ThunderBubble extends PowerUp {

	// Direzione x verso la quale si muove, cancellando ogni nemico che trova;
	private int direction;

	// Velocità con la quale si muove sulla x
	private int xSpeed = 10;

    /**
	 * Costruttore della classe.
	 * @param x
	 * @param y
	 */
	public ThunderBubble(int x, int y) {
		super(x, y);
		// sta fermo finché non viene toccato dal player
		direction = 0;
		// Il costruttore della superclasse lo inserisce dentro la lista
		this.identifier = "ThunderBubble";
	}

	/**
	 * Metodo che aggiorna la logica del powerUp della bolla tuono.
	 * <p> Notifica in seguito i suoi osservatori.
	 */
	@Override
	public void update() {
		// Se è eligibleToDelete, che è vero solo se questo powerUp tocca il muro o un qualsiasi blocco, allora lo aggiungo
		// alla lista dei powerUp da cancellare
		// Lo stato eligibleToDelete viene settato nella classe del gameModel, quando viene iterata la lista dei powerUp
		if (isEligibleToDelete()) {
			powerUpsToDelete.add(this);
		}
		// Aggiorno la posizione
		updatePosition();
		// Setto eligibleToDelete se colpisce un qualsiasi blocco
		checkIfToBeDeleted();
		// Prima aggiorno lo stato del powerUp e poi notifico tutti gli osservatori così gli aggiornamenti vengono disegnati subito
		setChanged();
		notifyObservers();

		// Cancello tutte le bolle designate "da cancellare"
		deletePowerUpsToDelete();
	}

	/**
	 * Metodo che aggiorna la posizione del powerUp bolla tuono.
	 */
	public void updatePosition() {
		// Ridondante credo perché gia presente in checkIfToBeDeleted
//		if (hitbox.x < 48 || hitbox.x > 671) {
//			setEligibleToDelete(true);
//		}

		// Aggiorno x verso sinistra (se direction==-1) o verso destra (se direction==1)
		// direction viene settato prima di chiamare update dell'oggetto in quanto usato qui
		hitbox.x += direction * xSpeed;
	}

	/**
	 * Metodo per controllare se deve essere cancellato.
	 */
	public void checkIfToBeDeleted() {

		// Se tocca un blocco viene cancellato
		if (hitbox.x < 48 || hitbox.x > 671 ) {
			setEligibleToDelete(true);
		}
		// alto sinistra
		if (CollisionCheck.isSolid(hitbox.x, hitbox.y+1, TilesC.currentLevelData)) {
			setEligibleToDelete(true);
		}
		// basso destra
		if (CollisionCheck.isSolid(hitbox.x+hitbox.width, hitbox.y+hitbox.height-1, TilesC.currentLevelData)) {
			setEligibleToDelete(true);
		}
		// alto destra
		if (CollisionCheck.isSolid(hitbox.x+hitbox.width, hitbox.y+1, TilesC.currentLevelData)) {
			setEligibleToDelete(true);
		}
		// basso sinistra
		if (CollisionCheck.isSolid(hitbox.x, hitbox.y+hitbox.height-1, TilesC.currentLevelData)) {
			setEligibleToDelete(true);
		}
	}

	/**
	 * Usato nel gameModel, l'input viene fornito dal campo facing del player.
	 * (Questo metodo) viene Usato prima di chiamare il update method di questo oggetto, in quanto updatePosition usa direction per muoversi
	 * @param direction
	 */

	/**
	 * Metodo che imposta la direzione verso la quale si muove questa bolla tuono.
	 * @param direction
	 */
	public void setDirection(int direction) {
		this.direction = direction;
	}

	/**
	 * Metodo che restituisce la direzione verso la quale si muove questa bolla tuono.
	 * @return
	 */
	public int getDirection() {
		return direction;
	}

	/**
	 * Metodo che restituisce l'identificatore della bolla tuono.
	 */
	@Override
	public String getIdentifier() {
		return identifier;
	}

	/**
	 * Non usato. ( La bolla tuono se colpisce un nemico lo uccide istantaneamente)
	 */
	@Override
	public void applyEffect() {}


}

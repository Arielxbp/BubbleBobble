package model;

import java.util.ArrayList;

/**
 * Questa classe rappresenta un tipo di nemico che si muove solo volando in obliquo.
 */
public class Invader extends Enemy{

	protected static final int INVADER = 3;
	private boolean moving = false;

	// Override del airSpeed di entity dato che vola
	private float airSpeed = 3.0f;

	private float xSpeed = airSpeed;
	private float ySpeed= airSpeed;



	private int timeInitEnraged = 0; // Init del tempo per arrabbiarsi
	private int timeToEnraged = 300; // Periodo di tempo prima che zenChan diventi arrabbiato



	private static ArrayList<Enemy> enemiesToDelete = new ArrayList<>();

	/**
	 * Costruttore della classe.
	 * @param x
	 * @param y
	 */
	public Invader(int x, int y) {
		super(x, y, INVADER);
	}

	/**
	 * Metodo che aggiorna la logica del nemico.
	 * <p> Notifica in seguito i suoi osservatori.
	 */
	@Override
	public void update() {

		if (powerUpTimeEffect > 0) {
			powerUpTimeEffect --;
		}// Se invece è 0
		else if (powerUpTimeEffect==0){
			setFrozen(false);
			powerUpTimeEffect = 0;
		}
		// Usato per pausare la partita corrente
		else if (powerUpTimeEffect < 0) {
			// Se entra in questo caso rimarrà -1 finché non riprenderà la partita o ne comincia una nuova
			powerUpTimeEffect = -1;
		}

		// Se il nemico sta dentro una bolla ed è stato già toccato dal player in quanto eligibleToDelete==true
		// allora lo aggiungo alla lista da cancellare
		if ((bubbled && eligibleToDelete) || (thunderHitted && eligibleToDelete)) {
			ScoreSystem.addScore(500);
			enemiesToDelete.add(this);
		}
		// Se è solamente dentro una bolla allora aumento il tempo (quindi non toccato dal player mentre bubblato)
		else if (bubbled) {
			if (timeInitEnraged < timeToEnraged) {
				this.timeInitEnraged++;
			}
		}
		// Prima controllo se il tempo per arrabbiarsi ha raggiunto il limite
		if (timeInitEnraged==this.timeToEnraged) {
			// Se ha raggiunto il limite allora non sta più nella bubble e aumento la sua velocità
			setBubbled(false);
			airSpeed =7.0f;
			// Resetto inoltre il timeInitEnraged
			timeInitEnraged = 0;
			// Setto il boolean enraged a true
			setEnraged(true);
		}

		// Se esiste una bolla che colpisce il nemico, allora il nemico avrà isBubbled=True
		// e la bolla che lo colpisce avrà eligibleToDelete=True
		// Non uso un iterator perché qui non cancello nessun bubble
		for (Bubble bubble : Bubble.getBubbles()) {
			// Se effettivamente una bolla colpisce
			if (CollisionCheck.isTouchingEnemy(bubble, this)) {
				// La bubble diventa eligibleToDelete
				bubble.setEligibleToDelete(true); // <<<------------------------- QUI SETTO LA BUBBLE COME ELIGIBLETODELETE
				// Il nemico diventa bubblato
				setBubbled(true);
			}
		}

		// Se esiste una Thunder bubble che colpisce il nemico, allora il nemico muore diretto
		// e la thunder bubble che lo colpisce viene cancellato (eligibleToDelete=true)
		for (PowerUp powerUp : PowerUp.getPowerUps()) {
			// Se colpisce
			if (powerUp instanceof ThunderBubble) {
				if (CollisionCheck.isTouchingThunderBubble(powerUp, this) && ((ThunderBubble) powerUp).getDirection()!=0) {
					// Il thunder Bubble diventa eligibleToDelete
					powerUp.setEligibleToDelete(true);
					// Il nemico muore
					setThunderHitted(true);
					setEligibleToDelete(true);
				}
			}
		}

		if (!getFrozen()) {
			// Prima aggiorno la posizione del nemico e poi notifico tutti gli osservatori così gli aggiornamenti vengono disegnati subito
			updatePosition();
		}
		setChanged();
		// Notifico gli osservatori
		notifyObservers();
		// Cancello tutti i nemici designati "da cancellare"
		deleteEnemiesToDelete();
	}

	/**
	 * Metodo che cancella i nemici da cancellare.
	 */
	private void deleteEnemiesToDelete() {
		for (Enemy enemy : enemiesToDelete) {
			EnemiesMapping.getEnemies().remove(enemy);
		}
	}

	/**
	 * Metodo che aggiorna la posizione del nemico.
	 */
	public void updatePosition() {
	    moving = false;

	    if (bubbled) {
	        if (!CollisionCheck.isSolid(hitbox.x, hitbox.y, TilesC.currentLevelData)) {
	            hitbox.y += bubbledSpeed;
	            inAir = true;
	            moving = true;
	            return;
	        }
	        return;
	    }

	    // Se atterrato riparte
	    if (CollisionCheck.isEntityOnFloor(hitbox, TilesC.getCurrentLevelData())) {
	    	ySpeed = airSpeed;
	    }

        // Se non posso muovermi in quella direzione obliqua
        if (!CollisionCheck.canMoveHereFullHitbox(hitbox.x+xSpeed, hitbox.y+ySpeed, hitbox.width, hitbox.width, TilesC.getCurrentLevelData())) {

        	// Se quella direzione era il muro sinistro o destro
        	if (hitbox.x+xSpeed < 48 || hitbox.x+xSpeed >671) {
                xSpeed = -xSpeed;
            }
        	// Se la direzione era il soffitto o la terra
        	else if (hitbox.y+ySpeed < 48){ // collision from top or bottom
                ySpeed = -ySpeed;
            }
        	else if (hitbox.y+ySpeed > 480) {
        		ySpeed = -ySpeed;
        	}

        	// Se non erano i blocchi posizionati ai bordi allora è sicuro uno dei blocchi del livello

        	// Se il lato del blocco toccato è il lato del blocco sinistro
        	else if (CollisionCheck.whichSide(hitbox, xSpeed, ySpeed, TilesC.getCurrentLevelData()).equals("left")) {
        		xSpeed = -xSpeed;
        	}
        	// Se il lato del blocco toccato è il lato del blocco destro
        	else if (CollisionCheck.whichSide(hitbox, xSpeed, ySpeed, TilesC.getCurrentLevelData()).equals("right")) {
        		xSpeed = -xSpeed;
        	}
        	// Se il lato del blocco toccato è il lato del blocco da sotto
        	else if (CollisionCheck.whichSide(hitbox, xSpeed, ySpeed, TilesC.getCurrentLevelData()).equals("down")) {
        		ySpeed = -ySpeed;
        	}
        	// Se il lato del blocco toccato è il lato del blocco da sopra
        	else if (CollisionCheck.whichSide(hitbox, xSpeed, ySpeed, TilesC.getCurrentLevelData()).equals("up")) {
        		ySpeed = -ySpeed;
        	}
        }
        hitbox.x += xSpeed;
        hitbox.y += ySpeed;
        if (hitbox.y>576) {
			hitbox.y= 49;
		}
	    moving = true;
	}


	/**
	 * Metodo che restituisce se questo nemico si sta muovendo o no.
	 * @return
	 */
	public boolean isMoving() {
		return moving;
	}

	/**
	 * Metodo che imposta se questo nemico si muove o no.
	 * @param moving
	 */
	public void setMoving(boolean moving) {
		this.moving = moving;
	}

	/**
	 * Metodo che restituisce l'identificatore di questo nemico.
	 */
	@Override
	public int getType() {
		return INVADER;
	}

}

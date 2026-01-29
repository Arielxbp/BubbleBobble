package model;

import java.util.ArrayList;
import java.util.Random;

/**
 * Questa classe rappresenta un nemico base.
 */
public class ZenChan extends Enemy{

	protected static final int ZEN_CHAN = 1;
	private boolean moving = false;
	private boolean left, right;
	private float enemySpeed = 2.0f;


	private int timeInitEnraged = 0; // Init del tempo per arrabbiarsi
	private int timeToEnraged = 300; // Periodo di tempo prima che zenChan diventi arrabbiato

	private String facing = "right"; // di default è verso destra

	private static ArrayList<Enemy> enemiesToDelete = new ArrayList<>();

	/**
	 * Field for random movement
	 */
    private Random random = new Random();
    private int direction = 1; // 1 for right, -1 for left
    private int changeDirectionCounter = 0;


	/**
	 * Costruttore della classe.
	 * @param x
	 * @param y
	 */
	public ZenChan(int x, int y) {
		super(x, y, ZEN_CHAN);
	}

	/**
	 * dentro il metodo update del enemy specifico si controlla se una qualsiasi bolla colpisce il nemico
	 * Se esiste questa bolla che colpisce il nemico, allora il nemico avrà isBubbled=True
	 * e la bolla che lo colpisce avrà eligibleToDelete=True
	 * RICORDA CHE ESISTE IL CASO DOVE PLAYER TOCCA IL BUBBLED ENEMY
	 * IL METODO PER CONTROLLARE STA IN CLASS ENEMY
	 */

	/**
	 * Metodo che aggiorna la logica di questo nemico.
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
			ScoreSystem.addScore(300);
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
			enemySpeed =3.0f;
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
	 * <p> Lo fa muovere a caso.
	 */
	public void updatePosition() {

		moving = false;

		// Se è stato catturato dentro a una bubble
		if (bubbled) {
			if (!CollisionCheck.isSolid(hitbox.x, hitbox.y, TilesC.currentLevelData)) {
				hitbox.y+= bubbledSpeed;
				inAir=true;
				moving = true;
				return;
			}
			return;
		}

		changeDirectionCounter++;
        if (changeDirectionCounter >= 80) {
            direction = random.nextInt(3) - 1; // -1 for left, 0 for stop, 1 for right
            changeDirectionCounter = 0;
        }

        left = direction == -1;
        right = direction == 1;

		if (!left && !right && !inAir) {
			if (!CollisionCheck.isEntityOnFloor(hitbox, TilesC.currentLevelData)) {
				inAir = true;
			}
			return;
		}

		// temp storage of speed
		float xSpeed = 0;

		if (left) {
			setFacing("left");
			xSpeed -= enemySpeed;
		}
		if (right) {
			setFacing("right");
			xSpeed += enemySpeed;
		}
		if (!inAir) {
			if (!CollisionCheck.isEntityOnFloor(hitbox, TilesC.currentLevelData)) {
				inAir = true;
			}
		}
		// Se sto in aria
		if (inAir) {

			// Se invece sto cadendo quindi airSpeed positivo allora la collisione la conto
			if (CollisionCheck.canMoveHere(hitbox.x, hitbox.y+airSpeed, hitbox.width, hitbox.height, TilesC.currentLevelData)) {
				hitbox.y += airSpeed;
				airSpeed += gravity;
				updateXPos(xSpeed);
			} else {
				hitbox.y = CollisionCheck.getEntityYPosUnderRoofOrAboveFloor(hitbox, airSpeed);
				if (airSpeed > 0) {
					resetInAir();
				} else {
					if (!CollisionCheck.canMoveHereFullHitbox(hitbox.x, hitbox.y, hitbox.width, hitbox.height, TilesC.currentLevelData)) {
						hitbox.y +=49;
					}
					// Ho colliso con il soffitto
					airSpeed = 0;

				}
				updateXPos(xSpeed);
			}

		} else {
			updateXPos(xSpeed);
		}
		// Per implementare il buco al centro dei livelli
		if (hitbox.y>576) {
			hitbox.y= 36;
		}
		moving = true;
	}

	/**
	 * Metodo che aiuta a gestisce il sistema del salto del nemico.
	 * <p> Questo tipo di nemico non riesce a saltare.
	 */
	private void resetInAir() {
		inAir = false;
		airSpeed = 0;
	}

	/**
	 * Metodo che aggiorna la coordinata x del nemico.
	 * @param xSpeed
	 */
	private void updateXPos(float xSpeed) {

		// Se muovendosi verso sinistra o destra vado contro il bordo a sinitra o destra allora non aumento la posizione x
		if (hitbox.x+xSpeed < 48 || hitbox.x+xSpeed >671) { return; }
		// Se muovendosi verso sinistra o destra è possibile, allora si muove
		if (CollisionCheck.canMoveHere(hitbox.x+xSpeed, hitbox.y, hitbox.width, hitbox.height, TilesC.currentLevelData)) {
			hitbox.x += xSpeed;
		} else {
			// se muovendosi verso sinistra o destra tocca il muro, allora lo sposto
			// così in modo da non clipparmi e non potermi più muovere dopo
			float temp = hitbox.x;
			hitbox.x = CollisionCheck.getEntityXPosNextToWall(hitbox, xSpeed);
			// Non so come funziona ma non si tippa se quando salta sta compenetrato in un blocco con questo blocco di codice
			if (temp -48 < hitbox.x && hitbox.x < temp +48 && inAir && airSpeed<0) {

				hitbox.x = temp+xSpeed;
			}
		}
	}

	/**
	 * Metodo che restituisce l'identificatore di questo tipo di nemico.
	 */
	@Override
	public int getType() {
		return ZEN_CHAN;
	}

}

package model;

import java.util.ArrayList;
import java.util.Random;

/**
 * Questa classe rappresenta il nemico che spara e salta.
 */
public class Drunk extends Enemy{

	protected static final int DRUNK = 2;
	private boolean moving = false;
	private boolean left, right;
	private boolean jump;
	private float enemySpeed = 3.0f;

	private boolean attacking = false;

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
	public Drunk(int x, int y) {
		super(x, y, DRUNK);
	}

	/**
	 * dentro il metodo update del enemy specifico si controlla se una qualsiasi bolla colpisce il nemico
	 * Se esiste questa bolla che colpisce il nemico, allora il nemico avrà isBubbled=True
	 * e la bolla che lo colpisce avrà eligibleToDelete=True
	 * RICORDA CHE ESISTE IL CASO DOVE PLAYER TOCCA IL BUBBLED ENEMY
	 * IL METODO PER CONTROLLARE STA IN CLASS ENEMY
	 */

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
			ScoreSystem.addScore(700);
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
			enemySpeed =4.0f;
			// QUI AUMENTARE LA VELOCITA DEL SUO PROIETTILE <-------------------------------------------------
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
	 * Metodo che cancella i nemici che sono da cancellare.
	 */
	private void deleteEnemiesToDelete() {
		for (Enemy enemy : enemiesToDelete) {
			EnemiesMapping.getEnemies().remove(enemy);
		}
	}


	/**
	 * Metodo che aggiorna la posizione del nemico in modo casuale.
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

        // temp storage of speed
		float xSpeed = 0;

		// Aggiustare 0.05 per cambiare la frequenza d'attacco
		if (random.nextDouble() < 0.02) {
            setAttacking(true);
        }

		// Aggiustare 0.005 per cambiare la frequenza di salto
		if (random.nextDouble() < 0.005) {
			setJump(true);
		}

		if (left) {
			// Prendo un intero random tra 0 e 59


			setFacing("left");
			xSpeed -= enemySpeed;
		}
		if (right) {
			// Prendo un intero random tra 0 e 59

			setFacing("right");
			xSpeed += enemySpeed;
		}

		if (jump) {
			jump();
		}

		if (!left && !right && !inAir) {
			if (!CollisionCheck.isEntityOnFloor(hitbox, TilesC.currentLevelData)) {
				inAir = true;
			}
			return;
		}

		if (!inAir) {
			if (!CollisionCheck.isEntityOnFloor(hitbox, TilesC.currentLevelData)) {
				inAir = true;
			}
		}
		// Se sto in aria
		if (inAir) {

			// Se è sopra il frame lo faccio scendere (probabile bug con i buchi implementati dentro i livelli)
			if (hitbox.y < 0) {
				hitbox.y = 0;
			}
			// Se sto andando verso su quindi airSpeed negativo allora la collisione non la conto
			if (airSpeed < 0) {
				// Se sto saltando contro il soffitto -> non lo faccio passare comunque attraverso
				if (hitbox.y < 48) {
					airSpeed= 0;
				}

				hitbox.y += airSpeed;
				airSpeed += gravity;
				updateXPos(xSpeed);

			}
			// Se invece sto cadendo quindi airSpeed positivo allora la collisione la conto
			else {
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
					}
					updateXPos(xSpeed);
				}
			}

		} else {

			updateXPos(xSpeed);
		}
		// Per implementare il buco al centro dei livelli (serve oltre a questo anche un check in CollisionCheck.isSolid()
		if (hitbox.y>576) {
			hitbox.y= 36;
		}
		moving = true;
	}


	/**
	 * Metodo che permette al nemico di saltare.
	 */
	private void jump() {
		if (inAir) {
			return;
		}
		inAir = true;
		airSpeed = jumpSpeed;
	}

	/**
	 * Metodo che aiuta a gestisce il sistema del salto del nemico.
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
	 * Metodo che imposta il boolean del salto.
	 * @param jump
	 */
	public void setJump(boolean jump) { this.jump = jump;}

	/**
	 * Metodo che restituisce se il nemico sta saltando o no.
	 * @return
	 */
	public boolean isJump() { return jump; }

	/**
	 * Metodo che restituisce se il nemico sta attaccando o no.
	 * @return
	 */
	public boolean isAttacking() {
		return attacking;
	}

	/**
	 * Metodo che imposta se il nemico deve attaccare.
	 */
	public void setAttacking(boolean attacking) {
		this.attacking = attacking;
		// Va a creare una bottiglia di rum ogni volta che attacca
		if (facing.equals("left") && attacking && !CollisionCheck.isSolid(hitbox.x, hitbox.y, TilesC.currentLevelData)) {
			if (hitbox.x < 74) { // Se sto a sinistra e sparo a sinistra
				new Rum((int)this.hitbox.x, (int)this.hitbox.y, -1);
				return;
			}
			if (hitbox.x > 665) { // Se sto a destra e sparo a sinistra
				new Rum((int)this.hitbox.x-48, (int)this.hitbox.y, -1);
				return;
			}
			new Rum((int)this.hitbox.x-24, (int)this.hitbox.y, -1);
		}
		if (facing.equals("right") && attacking && !CollisionCheck.isSolid(hitbox.x, hitbox.y, TilesC.currentLevelData)) {
			if (hitbox.x < 50) { // Se sto a sinistra e sparo a destra
				new Rum((int)this.hitbox.x+48, (int)this.hitbox.y, 1);
				return;
			}
			if (hitbox.x> 665) { // Se sto a destra e sparo a destra
				new Rum((int)this.hitbox.x, (int)this.hitbox.y, 1);
				return;
			}
			new Rum((int)this.hitbox.x+24, (int)this.hitbox.y, 1);
		}
	}

	// restituisce l'ultimo verso del Drunk
	/**
	 * Metodo che restituisce in che direzione sta guardando il nemico.
	 */
	@Override
	public String getFacing() { return facing;}
	
	/**
	 * Metodo che imposta in che direzione guarda il nemico.
	 */
	@Override
	public void setFacing(String facing) { this.facing = facing; }

	/**
	 * Metodo che restituisce se il nemico si sta muovendo o no.
	 * @return
	 */
	public boolean isMoving() {
		return moving;
	}

	/**
	 * Metodo che imposta se il nemico si muove o no.
	 * @param moving
	 */
	public void setMoving(boolean moving) {
		this.moving = moving;
	}

	/**
	 * Metodo che restituisce l'identificatore del nemico.
	 */
	@Override
	public int getType() {
		return DRUNK;
	}
}

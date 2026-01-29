package model;

// estende entity che a sua volta estende observable quindi anche player ha observable

/**
 * Questa classe rappresenta il modello del Player.
 */
public class Player extends Entity
{
	/**
	 * PLAYER SETTINGS
	 */
	private int health;
	private boolean moving = false;
	private boolean attacking = false;
	private boolean left, right;
	private boolean jump;
	private float playerSpeed = 3.0f;

	private String facing = "right"; // di default è verso destra
	private boolean falling; // lo usa il manager di player

	private boolean startInvincibility;
	private int invincibilityStartTime = 0;
	private int invincibilityMaxTime = 60;
	private boolean invincible;

	private static int reloadTime = 0; // Periodo di tempo tra una bolla e un'altra
	private static boolean burst = false;
	private static int burstBubbleCounter = 0;

	private static int powerUpTimeEffect = 0;

	private static boolean pinkRingEffect = false;
	private static boolean blueRingEffect = false;

	/**
	 * PLAYER INIT FIELDS
	 */
	private static int playerInitX = 48; // Bub spawns at the bottom left of the game. Don't think it depends on the view.
	private static int playerInitY = 480;

	/**
	 * Costruttore della classe.
	 */
	public Player()
	{
		super(playerInitX, playerInitY);
		initHitbox(playerInitX, playerInitY-1);
		this.health = 5; // inizializzo il nuovo giocatore con 5 vite
		pinkRingEffect = false;
		blueRingEffect = false;
		burst = false;
		this.invincible = false;
		this.startInvincibility = true;

	}

	// Chiamato dal metodo update di gameModel, che è a sua volta chiamato dal gameLoop quindi:
	// Controller loop             Model               Model              Model                View                            View                  View
	// gameControl.run() -> gameModel.update() -> player.update() -> notifyObserver() -> playerManager.update() -> playerManager.getUpdatedData() -> draw
	/**
	 * Metodo che aggiorna la logica del Player.
	 * <p> Notifica in seguit i suoi osservatori.
	 */
	public void update() {

		decreaseReloadTime();

		if (powerUpTimeEffect > 0) {
			powerUpTimeEffect--;
		}// Se invece è 0
		else {
			// Se uno dei due ha subito un effetto speciale lo ricambio a quello default
			if (Player.pinkRingEffect) {
				Player.setPinkRingEffect(false);
			}
			if (Player.blueRingEffect) {
				Player.setBlueRingEffect(false);
			}
		}


		if (startInvincibility) {
			if (invincibilityStartTime < invincibilityMaxTime) {
				setInvincible(true);
				invincibilityStartTime++;
			}
			else {
				invincibilityStartTime = 0;
				setInvincible(false);
				startInvincibility = false;
			}
		}

		// Se esiste un proiettile nemico (rum) che colpisce il player, allora il player perde un cuore
		// e il proiettile nemico che lo colpisce avrà eligibleToDelete=True
		// Non uso un iterator perché qui non cancello nessun proiettile
		for (Rum rum : Rum.getRums()) {
			// Se effettivamente una bolla colpisce
			if (CollisionCheck.isTouchingPlayer(this, rum)) {
				// Il proiettile nemico diventa eligibleToDelete
				rum.setEligibleToDelete(true); // <<<------------------------- QUI SETTO IL PROIETTILE COME ELIGIBLETODELETE
				// Il player perde una vita se non nello stato Invincible
				if (!invincible) {
					this.loseHealth();
					startInvincibility = true;
				}
			}
		}


		updatePosition();
		setChanged();
		notifyObservers("player");
	}

	/**
	 * Mi ricordo che tra gli appunti c'era scritto che il game loop del controller incitava il model ad aggiornarsi, non so se vale per questo
	 * Does not update gravity effect
	 */

	/**
	 * Metodo che aggiorna la posizione del player.
	 */
	public void updatePosition() {


		moving = false;

		if (jump) {
			jump();
		}


		if (!left && !right && !inAir)  {
			// Se l'entità non sta per terra
			if (!CollisionCheck.isEntityOnFloor(hitbox, TilesC.currentLevelData)) {
				// Allora lo faccio cadere
				inAir = true;
			}
			return;
		}

		// temp storage of speed
		float xSpeed = 0;

		//float ySpeed = 0;
		if (left) {
			setFacing("left");
			xSpeed -= playerSpeed;
		}
		if (right) {
			setFacing("right");
			xSpeed += playerSpeed;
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
				// Se sto saltando control il soffitto -> non lo faccio passare comunque attraverso
				if (hitbox.y < 48) {
					airSpeed= 0;
				}
				if (Player.blueRingEffect) {
					applyBlueRingEffect();
				}
				hitbox.y += airSpeed;
				airSpeed += gravity;
				updateXPos(xSpeed);

			}
			// Se invece sto cadendo quindi airSpeed positivo allora la collisione la conto
			else {
				for (Bubble bubble : Bubble.getBubbles()) {
				    if (CollisionCheck.isTouchingBubble(this, bubble)) {
				    	// Finche non raggiungo qualcosa di solido salto
				    	if (!CollisionCheck.isSolid(hitbox.x, hitbox.y+airSpeed, TilesC.currentLevelData)) {
				    		if (Player.blueRingEffect) {
								applyBlueRingEffect();
							}
				    		hitbox.y += airSpeed;
					    	airSpeed = (float) (-2.25*2);
					    	updateXPos(xSpeed);
				    	}
				    }
				}
				// Se posso cadere nel blocco sotto allora continuo a cadere
				if (CollisionCheck.canMoveHere(hitbox.x, hitbox.y+airSpeed, hitbox.width, hitbox.height, TilesC.currentLevelData)) {
					if (Player.blueRingEffect) {
						applyBlueRingEffect();
					}
					hitbox.y += airSpeed;
					airSpeed += gravity;
					updateXPos(xSpeed);
				}
				// Se NON posso cadere nel blocco sotto
				else {
					// RIGUARDARE IL VIDEO CHE SPIEGA
					hitbox.y = CollisionCheck.getEntityYPosUnderRoofOrAboveFloor(hitbox, airSpeed);
					if (airSpeed > 0) {
						resetInAir();
					}
					// Qui sto nel caso dove mi blocco dentro i blocchi
					else {
						// Ho colliso con il soffitto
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
			// Se il player sta al ottavo livello e sono finiti i nemici, scendendo nel buco setterà gameWon a true
			if (EnemiesMapping.getEnemies().size()==0 && TilesC.getCurrentLevelData().equals(TilesC.getLeveleightdata())) {
				GameModel.setGameWon(true); // <-------------------------------------- GAME VINTO
				// Per non cadere all'infinito
				hitbox.x = playerInitX;
				hitbox.y = playerInitY;
				return;
			}
			// Se il numero dei nemici nella lista dei nemici è 0, vuol dire che posso passare al prossimo livello
			if (EnemiesMapping.getEnemies().size()==0) {
				// Vado al prossimo livello cadendo nel buco <--------------------------- PROSSIMO LIVELLO
				// Forzo la disattivazione del powerUp "Clock"
				Enemy.setFrozen(false);
				// Vado al prossimo livello
				TilesC.DEBUGgoToNextLevel();
				// Starto l'invicibilità per il nuovo livello
				startInvincibility();
			}
			hitbox.y= 36;
		}
		moving = true;
	}

	/**
	 * Metodo che permette al player di saltare.
	 */
	private void jump() {
		if (inAir) {
			return;
		}
		if (pinkRingEffect) {
			ScoreSystem.addScore(500);
		}
		inAir = true;
		airSpeed = jumpSpeed;
	}

	/**
	 * Metodo che aiuta a gestisce il sistema del salto del giocatore.
	 */
	private void resetInAir() {
		inAir = false;
		airSpeed = 0;
	}

	/**
	 * Metodo che aggiorna la coordinata x del player.
	 * @param xSpeed
	 */
	private void updateXPos(float xSpeed) {

		// Se muovendosi verso sinistra o destra vado contro il bordo a sinitra o destra allora non aumento la posizione x
		if (hitbox.x+xSpeed < 48 || hitbox.x+xSpeed >671) { return; }
		// Se muovendosi verso sinistra o destra è possibile, allora si muove
		if (CollisionCheck.canMoveHere(hitbox.x+xSpeed, hitbox.y, hitbox.width, hitbox.height, TilesC.currentLevelData)) {
			if (Player.blueRingEffect) {
				applyBlueRingEffect();
			}
			hitbox.x += xSpeed;
		} else {
			// se muovendosi verso sinistra o destra tocca un blocco, allora lo sposto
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
	 * Quanto dura l'effetto dei powerUp inerenti al player
	 */

	/**
	 * Metodo che fa cominciare la durata dell'effetto dei powerUp inerenti al player.
	 */
	public static void startPowerUpTimeEffect() {
		powerUpTimeEffect = 500;
	}

	/**
	 * Metodo che imposta l'effetto del PinkRing powerUp.
	 * @param pinkRingEffect
	 */
	public static void setPinkRingEffect(boolean pinkRingEffect) {
		Player.pinkRingEffect = pinkRingEffect;
	}

	/**
	 * Metodo che imposta l'effetto del BlueRing powerUp.
	 * @param blueRingEffect
	 */
	public static void setBlueRingEffect(boolean blueRingEffect) {
		Player.blueRingEffect = blueRingEffect;
	}

	// Aumento di 10 lo score ogni volta che updato il giocatore e se il blueRingEffect == true
	/**
	 * Metodo che applica l'effetto del BlueRing powerUp.
	 */
	private static void applyBlueRingEffect() {
		ScoreSystem.addScore(10);
	}

	/**
	 * Metodo che imposta il salto del giocatore.
	 * @param jump
	 */
	public void setJump(boolean jump) { this.jump = jump;}

	/**
	 * Metodo che restituisce se il giocatore sta saltando o no.
	 * @return
	 */
	public boolean isJump() { return jump; }

	/**
	 * Metodo che restituisce se il giocatore sta cadendo o no.
	 * @return
	 */
	public boolean isFalling() {
		return airSpeed > 0;
	}

	/**
	 * Metodo che imposta se il giocatore è invincibile o no.
	 * @param isInvincible
	 */
	public void setInvincible(boolean isInvincible) {
		this.invincible = isInvincible;
	}

	/**
	 * Metodo che restituisce se il giocatore è invincibile o no.
	 * @return
	 */
	public boolean isInvincible() {
		return invincible;
	}

	/**
	 * Metodo che fa partire l'invincibilità al giocatore.
	 */
	public void startInvincibility() {
		this.startInvincibility = true;
	}

	/**
	 * Metodo che restituisce il tempo di invincibilità.
	 * @return
	 */
	public int getInvincibleTimeIndex() {
		return invincibilityStartTime;
	}

	// Imposto i cuori (vite) del player ( o tutti i cuori, o 0 cuori )
	/**
	 * Metodo che imposta se il giocatore è vivo o no.
	 * @param alive
	 */
	public void setAlive(boolean alive) {
		if (alive) {
			this.health = 5;
		} else {
			this.health = 0;
		}
	}
	// Se ha ancora vite allora restituisce trues
	/**
	 * Metodo che restituisce se il giocatore è vivo o no.
	 * @return
	 */
	public boolean isAlive() {return health!=0;}
	// Fa perdere un cuore se i cuori non sono zero
	/**
	 * Metodo che fa perdere al giocatore un cuore.
	 */
	public void loseHealth() {
		if (health > 0) {
			health--;
		}
	}
	// Fa guadagnare un cuore se i cuori non sono zero o non sono più di 5
	/**
	 * Metodo che fa guadagnare al giocatore un cuore.
	 * <p> Non implementato.
	 */
	public void gainHealth() {
		if (health > 0 && health < 5) {
			health++;
		}
	}
	// Restituisce il numero di cuori attuali
	/**
	 * Metodo che restituisce il numero di cuori del giocatore.
	 * @return
	 */
	public int getHealth() { return health; }


	/**
	 * Metodo che restituisce in che direzione sta guardando il giocatore.
	 * @return
	 */
	public String getFacing() { return facing;}
	
	/**
	 * Metodo che imposta in che direzione sta guardando il giocatore.
	 * @param facing
	 */
	public void setFacing(String facing) { this.facing = facing; }

	/**
	 * Metodo che restituisce se il giocatore si sta muovendo o no.
	 * @return
	 */
	public boolean isMoving() {
		return moving;
	}

	/**
	 * Metodo che imposta se il giocatore si sta muovendo o no.
	 * @param moving
	 */
	public void setMoving(boolean moving) {
		this.moving = moving;
	}

	/**
	 * Metodo che restituisce se il giocatore sta sparando o no.
	 * @return
	 */
	public boolean isAttacking() {
		return attacking;
	}

	/**
	 * Metodo che imposta se il giocatore sta sparando o no.
	 * @param attacking
	 */
	public void setAttacking(boolean attacking) {
		this.attacking = attacking;

		// Va a creare una bubble ogni volta che attacca se il reloadTime==0
		if (facing.equals("left") && attacking && !CollisionCheck.isSolid(hitbox.x, hitbox.y, TilesC.currentLevelData) && reloadTime==0) {
			if (burst && burstBubbleCounter<10) {
				reloadTime = 0;
				burstBubbleCounter++;
			} else {
				reloadTime=50;
			}
			if (hitbox.x < 74) { // Se sto a sinistra e sparo a sinistra
				new Bubble((int)this.hitbox.x, (int)this.hitbox.y, -1);
				return;
			}
			if (hitbox.x > 665) { // Se sto a destra e sparo a sinistra
				new Bubble((int)this.hitbox.x-48, (int)this.hitbox.y, -1);
				return;
			}
			new Bubble((int)this.hitbox.x-24, (int)this.hitbox.y, -1);
		}
		if (facing.equals("right") && attacking && !CollisionCheck.isSolid(hitbox.x, hitbox.y, TilesC.currentLevelData) && reloadTime==0) {
			if (burst && burstBubbleCounter<10) {
				reloadTime = 0;
				burstBubbleCounter++;
			} else {
				reloadTime=50;
			}
			if (hitbox.x < 50) { // Se sto a sinistra e sparo a destra
				new Bubble((int)this.hitbox.x+48, (int)this.hitbox.y, 1);
				return;
			}
			if (hitbox.x> 665) { // Se sto a destra e sparo a destra
				new Bubble((int)this.hitbox.x, (int)this.hitbox.y, 1);
				return;
			}
			new Bubble((int)this.hitbox.x+24, (int)this.hitbox.y, 1);
		}
	}


	// Usato ogni volta che viene aggiornato il player model
	/**
	 * Metodo che diminuisce il tempo di ricarica della bolla del giocatore.
	 */
	public static void decreaseReloadTime() {
		if (reloadTime > 0) {
			reloadTime--;
		}
	}

	// Se burst==trua allora riaggiorno il counter delle bolle burst a 0 così posso fare un burst di 10 bolle
	/**
	 * Metodo che imposta il powerUp per sparare bolle a raffica o no.
	 * @param burst
	 */
	public static void setBurst(boolean burst) {
		if (burst) {
			Player.burst = true;
			burstBubbleCounter = 0;
		}
	}

	/**
	 * Metodo che imposta il tempo di ricarica del giocatore.
	 * @param reloadTime
	 */
	public static void setReloadTime(int reloadTime) {
		Player.reloadTime = reloadTime;
	}

	/**
	 * Metodo che restituisce il tempo di ricarica del giocatore.
	 * @return
	 */
	public static int getReloadTime() {
		return reloadTime;
	}

	/**
	 * Metodo che restituisce la velocità del giocatore.
	 * @return
	 */
	public float getPlayerSpeed() {
		return playerSpeed;
	}

	/**
	 * Metodo che imposta la velocità del giocatore.
	 * @param playerSpeed
	 */
	public void setPlayerSpeed(float playerSpeed) {
		this.playerSpeed = playerSpeed;

	}

	/**
	 * Metodo che restituisce la coordinata x del giocatore.
	 * @return
	 */
	public int getPlayerX() {
		return x;
	}

	// Usati per inizializzare il player

	/**
	 * Metodo che cambia la coordinata x del giocatore.
	 * <p> Inutilizzato in quanto sia il movimento che il disegno si basano sul hitbox.x.
	 * @param x
	 */
	public void changePlayerX(int x) {
		this.x = x;

	}

	/**
	 * Metodo che restituisce la coordinata y del giocatore.
	 * @return
	 */
	public int getPlayerY() {
		return y;
	}

	// Usati per inizializzare il player
    /**
	 * Metodo che cambia la coordinata y del giocatore.
	 * <p> Inutilizzato in quanto sia il movimento che il disegno si basano sul hitbox.y.
	 */
	public void changePlayerY(int y) {
		this.y = y;

	}

	/**
	 * Metodo che restituisce se il giocatore sta andando a sinistra o no.
	 * @return
	 */
	public boolean isLeft() {
		return left;
	}

	/**
	 * Metodo che imposta se il giocatore sta andando a sinistra o no.
	 * @param left
	 */
	public void setLeft(boolean left) {
		this.left = left;

	}

	/**
	 * Metodo che restituisce se il giocatore sta andando a destra o no.
	 * @return
	 */
	public boolean isRight() {
		return right;
	}

	/**
	 * Metodo che imposta se il giocatore sta andando a destra o no.
	 * @param right
	 */
	public void setRight(boolean right) {
		this.right = right;

	}


}

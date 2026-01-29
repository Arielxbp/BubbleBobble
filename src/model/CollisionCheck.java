package model;

import java.awt.geom.Rectangle2D;

/**
 * Questa classe gestisce tutte le collisioni del gioco.
 */
public class CollisionCheck {

	/**
	 * Metodo che controlla se un entità può muoversi o meno in una posizione.
	 * @param x
	 * @param y
	 * @param width
	 * @param height
	 * @param levelData
	 * @return
	 */
	public static boolean canMoveHere(float x, float y, float width, float height, int[][] levelData) {
		// if entity is pressing up or down it can move after trueing all the conditions



		if (!isSolid(x+width, y+height, levelData)) { // basso destra
			if (!isSolid(x, y+height, levelData)) {   // basso sinistra
				return true;
			}
		}

		return false;
	}

	// Una versione più rigida del metodo canMoveHere che controlla tutti e 4 i vertici del hitbox invece di
	// solamente controllare in basso a sinistra e in basso a destra
	/**
	 * Metodo simile a {@code canMoveHere} che controlla se l'intero hitbox dell'entità può muoversi o meno in una posizione.
	 * @param x
	 * @param y
	 * @param width
	 * @param height
	 * @param levelData
	 * @return
	 */
	public static boolean canMoveHereFullHitbox(float x, float y, float width, float height, int[][] levelData) {
		// if entity is pressing up or down it can move after trueing all the conditions

		if (!isSolid(x, y, levelData)) {
			if (!isSolid(x+width-1, y+height-1, levelData)) {
				if (!isSolid(x + width-1, y, levelData)) {
					if (!isSolid(x, y+height-1, levelData)) {   // basso sinistra
						return true;
					}
				}
			}
		}
		return false;
	}

	/**
	 * Metodo che controlla se una coordinata xy è solida.
	 * <p> Viene principalmente chiamata da {@code canMoveHere} e {@code canMoveHereFullHitbox}
	 * @param x
	 * @param y
	 * @param levelData
	 * @return
	 */
	public static boolean isSolid(float x, float y, int[][] levelData)
	{
		// se sto sbattendo contro il (limite della finestra) soffitto
		if(y < 48) {
			return true; // non posso andare (anche in parte) dentro al soffitto
		}
		// se sto cadendo nei buchi presenti nei livelli
		if (y>=576) {
			return false;
		}
		if ((x<0) || (x>768)) {
			return true;
		}

		int tileSize = 48;
		float xIndex = x / tileSize;
		float yIndex = y / tileSize;
		if ((int)yIndex==12) {
			int a =1;
		}
		int[][] c = TilesC.currentLevelData;
		int value = levelData[(int) xIndex][(int) yIndex];

		//
		if (value >= 12 || value <0 || value != 8) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Metodo che restituisce la coordinata x dell'entità accanto al blocco solido.
	 * @param hitbox
	 * @param xSpeed
	 * @return
	 */
	public static float getEntityXPosNextToWall(Rectangle2D.Float hitbox, float xSpeed) {
		int currentTile = (int)(hitbox.x/48);
		// Se mi scontro verso destra contro un qualsiasi tile non devo trapassarlo
		if (xSpeed > 0) {
			int tileXPos = currentTile *48 + 48;
			int xOffSet = (int)(48-hitbox.width); // sarebbe 0
			return tileXPos + xOffSet -1; // ecco perché il -1
		}
		// Stessa cosa per la sinistra
		else if (xSpeed <0){
			return currentTile*48+1;
		}
		// Ma se invece sto fermo sulla x ma in parte dentro un muro e parte libero
		// allora lo tippo verso la parte libera dove sta l'entity
		else {
			return currentTile*48;
		}
	}

	/**
	 * Metodo che restituisce la coordinata y dell'entità sopra o sotto il blocco solido.
	 * @param hitbox
	 * @param airSpeed
	 * @return
	 */
	public static float getEntityYPosUnderRoofOrAboveFloor(Rectangle2D.Float hitbox, float airSpeed) {
		int currentTile = (int)(hitbox.y/48);
		if (airSpeed > 0) {
			// Falling / touching floor
			int tileYPos = currentTile * 48 + 48;
			int yOffSet = (int)(48-hitbox.height); // sarebbe 0
			return tileYPos + yOffSet -1;
		} else {
			// Jumping
			return currentTile*48-1; // -1 Perché così non si blocca dentro al blocco
		}
	}

	/**
	 * Metodo che controlla se l'entità sta camminando su un blocco solido.
	 * @param hitbox
	 * @param levelData
	 * @return
	 */
	public static boolean isEntityOnFloor(Rectangle2D.Float hitbox, int[][] levelData) {
		// Check the pixel below bottom left and bottom right
		// if both not solid then we are in air
		if(!isSolid(hitbox.x, hitbox.y+hitbox.height+1, levelData)) {
			if (!isSolid(hitbox.x+hitbox.width, hitbox.y+hitbox.height+1, levelData)) {
				return false;
			}
		}
		return true;
	}

	/**
	 * Metodo che verifica se il giocatore sta toccando un nemico
	 * @param player
	 * @param enemy
	 * @return
	 */
	public static boolean isTouchingPlayer(Player player, Enemy enemy) {

		double x0 = player.getHitbox().x;
		double y0 = player.getHitbox().y;
		// Riciclato dal metodo intersects della classe Rectangle (ovvero gli hitbox)
		return (enemy.getHitbox().x +enemy.getHitbox().width > x0 && enemy.getHitbox().y + enemy.getHitbox().height > y0 &&
				enemy.getHitbox().x < x0 + player.getHitbox().width && enemy.getHitbox().y < y0 + player.getHitbox().height);
	}

	/**
	 * Metodo che verifica se il giocatore viene colpito da un proiettile nemico
	 * @param player
	 * @param rum
	 * @return
	 */
	public static boolean isTouchingPlayer(Player player, Projectile rum) {

		double x0 = player.getHitbox().x;
		double y0 = player.getHitbox().y;
		// Riciclato dal metodo intersects della classe Rectangle (ovvero gli hitbox)
		return (rum.getHitbox().x + rum.getHitbox().width > x0 &&
				rum.getHitbox().y + rum.getHitbox().height > y0 &&
				rum.getHitbox().x < x0 + player.getHitbox().width &&
				rum.getHitbox().y < y0 + player.getHitbox().height);
	}


	/**
	 * Metodo che verifica se il giocatore sta toccando una bolla per saltarci sopra.
	 * @param player
	 * @param bubble
	 * @return
	 */
	public static boolean isTouchingBubble(Player player, Bubble bubble) {
		double x0 = player.getHitbox().getCenterX();
		double y0 = player.getHitbox().y;

		// Intero che decide quanto della hitbox della bolla conta nell'interazione del salto sulla bolla
		int offset = 10;

		return (bubble.getHitbox().getCenterX() + offset > x0 &&
				bubble.getHitbox().y + bubble.getHitbox().height > y0 &&
				bubble.getHitbox().getCenterX() - offset < x0 &&
				bubble.getHitbox().y < y0 + player.getHitbox().height);
	}

	/**
	 * Metodo che verifica se un nemico viene colpito da una bolla.
	 * @param enemy
	 * @param bubble
	 * @return
	 */
	public static boolean isTouchingBubble(Enemy enemy, Bubble bubble) {

		double x0 = enemy.getHitbox().x;
		double y0 = enemy.getHitbox().y;
		// Riciclato dal metodo intersects della classe Rectangle (ovvero gli hitbox)
		return (bubble.getHitbox().x + bubble.getHitbox().width > x0 &&
				bubble.getHitbox().y + bubble.getHitbox().height > y0 &&
				bubble.getHitbox().x < x0 + enemy.getHitbox().width &&
				bubble.getHitbox().y < y0 + enemy.getHitbox().height);
	}



	/**
	 * Metodo che verifica se una bolla colpisce un nemico.
	 */
	public static boolean isTouchingEnemy(Bubble bubble, Enemy enemy) {
		double x0 = bubble.getHitbox().x;
		double y0 = bubble.getHitbox().y;

		// MAI FARE QUESTO HO PERSO 15 MINUTI PER DEBUGGARE QUESTO BUG
//		// Se è gia dentro una bolla allora ritorna true
//		if (enemy.isBubbled()) {
//			return true;
//		}
		return (enemy.getHitbox().x +enemy.getHitbox().width > x0 && enemy.getHitbox().y + enemy.getHitbox().height > y0 &&
				enemy.getHitbox().x < x0 + bubble.getHitbox().width && enemy.getHitbox().y < y0 + bubble.getHitbox().height);
	}

	/**
	 * Metodo che controlla quale lato del blocco è stato toccato dall'entità.
	 * @param hitbox
	 * @param xSpeed
	 * @param ySpeed
	 * @param levelData
	 * @return
	 */
	public static String whichSide(Rectangle2D.Float hitbox, float xSpeed, float ySpeed, int[][] levelData) {
		// Controllo quali sono i due blocchi interessati

		// Attraverso in input xSpeed posso sapere quale dei blocchi se esistono multipli blocchi vicini

        int nextX = (int) (hitbox.x + xSpeed);
        int nextY = (int) (hitbox.y + ySpeed);

        boolean collidesLeft = isSolid(nextX, hitbox.y, levelData) || isSolid(nextX, hitbox.y + hitbox.height - 1, levelData);
        boolean collidesRight = isSolid(nextX + hitbox.width, hitbox.y, levelData) || isSolid(nextX + hitbox.width, hitbox.y + hitbox.height - 1, levelData);
        boolean collidesTop = isSolid(hitbox.x, nextY, levelData) || isSolid(hitbox.x + hitbox.width - 1, nextY, levelData);
        boolean collidesBottom = isSolid(hitbox.x, nextY + hitbox.height, levelData) || isSolid(hitbox.x + hitbox.width - 1, nextY + hitbox.height, levelData);

        if (xSpeed < 0 && collidesLeft) {
            return "left";
        } else if (xSpeed > 0 && collidesRight) {
            return "right";
        } else if (ySpeed < 0 && collidesTop) {
            return "up";
        } else if (ySpeed > 0 && collidesBottom) {
            return "down";
        } else {
        	return "down";
        }
	}

	/**
	 * Metodo che verifica se il giocatore ha preso un powerUp.
	 * @param player
	 * @param powerUp
	 * @return
	 */
	public static boolean isTouchingPlayer(Player player, PowerUp powerUp) {
		double x0 = player.getHitbox().x;
		double y0 = player.getHitbox().y;
		// Riciclato dal metodo intersects della classe Rectangle (ovvero gli hitbox)
		return (powerUp.getHitbox().x + powerUp.getHitbox().width > x0 &&
				powerUp.getHitbox().y + powerUp.getHitbox().height > y0 &&
				powerUp.getHitbox().x < x0 + player.getHitbox().width &&
				powerUp.getHitbox().y < y0 + player.getHitbox().height);
	}

	/**
	 * Metodo che verifica se un nemico ha toccato una ThunderBubble.
	 * @param powerUp
	 * @param enemy
	 * @return
	 */
	public static boolean isTouchingThunderBubble(PowerUp powerUp, Enemy enemy) {
		double x0 = enemy.getHitbox().x;
		double y0 = enemy.getHitbox().y;
		// Riciclato dal metodo intersects della classe Rectangle (ovvero gli hitbox)
		return (powerUp.getHitbox().x + powerUp.getHitbox().width > x0 &&
				powerUp.getHitbox().y + powerUp.getHitbox().height > y0 &&
				powerUp.getHitbox().x < x0 + enemy.getHitbox().width &&
				powerUp.getHitbox().y < y0 + enemy.getHitbox().height);
	}
}

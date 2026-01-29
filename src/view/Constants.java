package view;

/**
 * Questa classe rappresenta tutte le costanti usate nella view.
 */
public class Constants {

	/**
	 * Questa classe rappresenta tutte le costanti usate dalla view dei powerUp
	 */
	public static class PowerUpsConstants{

		// Queste costanti sono le righe dell'immagine
		public static final int THUNDER_BUBBLE_OR_DEFAULT = 0;
		public static final int THUNDER_NOT_BUBBLE_OR_DEFAULT = 1;
		public static final int ELIGIBLE_TO_DELETE = 2;

		// Restituisce il numero di index di una sprite singola // INSERIRE TUTTI I CASI POSSIBILI
		/**
		 * Metodo che restituisce il numero di index di una sprite singola.
		 * @param powerUpSprite
		 * @return
		 */
		public static int getpowerUpSpriteAmount(int powerUpSprite) {
			switch (powerUpSprite) {
			case THUNDER_BUBBLE_OR_DEFAULT:
				return 3;
			case THUNDER_NOT_BUBBLE_OR_DEFAULT:
				return 3;
			case ELIGIBLE_TO_DELETE:
				return 3;
			default:
				return 0;
			}
		}

	}

	/**
	 * Questa classe rappresenta tutte le costanti usate dalla view dei proiettili nemici.
	 */
	public static class EnemiesProjectileConstants{

		public static final int RUM = 0;
		public static final int ELIGIBLE_TO_DELETE = 1;

		/**
		 * Metodo che restituisce il numero di index di una sprite singola.
		 * @param enemyProjectileSprite
		 * @return
		 */
		public static int getEnemiesProjectileSpriteAmount(int enemyProjectileSprite) {
			switch (enemyProjectileSprite) {
			case RUM:
				return 4;
			case ELIGIBLE_TO_DELETE:
				return 4;
			default:
				return 0;
			}
		}
	}

	/**
	 * Questa classe rappresenta tutte le costanti usate dalla view delle bolle.
	 */
	public static class BubbleConstants{

		public static final int NOTEXPL = 0;
		public static final int EXPL = 1;
		public static final int ELIGIBLE_TO_DELETE = 2;

		/**
		 * Metodo che restituisce il numero di index di una sprite singola.
		 * @param bubbleSprite
		 * @return
		 */
		public static int getBubbleSpriteAmount(int bubbleSprite) {
			switch (bubbleSprite) {
			case NOTEXPL:
				return 3;
			case EXPL:
				return 1;
			case ELIGIBLE_TO_DELETE: // Restituisco 3 come index (va in base a quanti index possono esserci nel png)
				return 3;
			default:
				return 0;
			}
		}
	}

	/**
	 * Questa classe rappresenta tutte le costanti usate dalla view dei nemici.
	 */
	public static class EnemyConstants{

		// Tutti i nemici hanno lo stesso numero di sprite e index

		public static final int LRUNNING = 0;
		public static final int RUNNING = 1;
		public static final int INBUBBLE = 2;
		public static final int LENRAGED = 3;
		public static final int ENRAGED = 4;
		public static final int ELIGIBLE_TO_DELETE = 5;

		/**
		 * Metodo che restituisce il numero di index di una sprite singola.
		 * @param enemy_Action
		 * @return
		 */
		public static int getSpriteAmount(int enemy_Action) {
			switch (enemy_Action) {
			case LRUNNING:
				return 4;
			case RUNNING:
				return 4;
			case INBUBBLE:
				return 4;
			case LENRAGED:
				return 4;
			case ENRAGED:
				return 4;
			case ELIGIBLE_TO_DELETE:
				return 4;
			default:
				return 0;
			}
		}
	}

	/**
	 * Questa classe rappresenta tutte le costanti usate dalla view del giocatore.
	 */
	public static class PlayerConstants // Righe del png completo. Ogni costante sta a una precisa riga. Sono i tipi di animazione che puo fare
	{
		public static final int RUNNING     = 0;
		public static final int RLEFT       = 1;
		public static final int IDLE        = 2;
		public static final int IDLELEFT    = 3;
		public static final int FALLING     = 4;
		public static final int FALLINGLEFT = 5;
		public static final int JUMPING     = 6;
		public static final int JUMPINGLEFT = 7;
		public static final int ATTACK      = 8;
		public static final int ATTACKLEFT  = 9;

		/**
		 * Metodo che restituisce il numero di index di una sprite singola.
		 * @param player_action
		 * @return
		 */
		public static int getSpriteAmount(int player_action) // returna il numero max di sprite di una riga. Quindi quante colonne ha.
		{
			switch(player_action)
			{
			case RUNNING:
				return 5;
			case RLEFT:
				return 5;
			case IDLE:
				return 2;
			case IDLELEFT:
				return 2;
			case FALLING:
				return 2;
			case FALLINGLEFT:
				return 2;
			case JUMPING:
				return 2;
			case JUMPINGLEFT:
				return 2;
			case ATTACK:
				return 1;
			case ATTACKLEFT:
				return 1;
			default:
				return 1;
			}
		}
	}


}

package model;

/**
 * Questa classe gestisce i punteggi delle partite.
 */
public class ScoreSystem {

	protected static int score;

	protected static int multiplier;

	/**
	 * Costruttore della classe.
	 */
	public ScoreSystem() {
		score = 0;
		multiplier = 1;
	}

	/**
	 * Metodo che imposta il moltiplicatore del punteggio.
	 * @param multiplier
	 */
	public static void setMultiplier(int multiplier) {
		ScoreSystem.multiplier = multiplier;
	}

	/**
	 * Metodo che restituisce il moltiplicatore del punteggio.
	 * @return
	 */
	public static int getMultiplier() {
		return multiplier;
	}

	/**
	 * Metodo che resetta il punteggio.
	 */
	public static void resetScore() {
		score = 0;
	}

	/**
	 * Metodo che aumenta il punteggio con quello in input.
	 * @param toAddScore
	 */
	public static void addScore(int toAddScore) {
		score += toAddScore;
	}

	/**
	 * Metodo che restituisce il punteggio.
	 * @return
	 */
	public static int getScore() {
		return score;
	}


}

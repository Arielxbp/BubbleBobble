package model;

import java.util.ArrayList;

/**
 * Questa classe gestisce la creazione dei nemici e la loro quantità per livello.
 */
public class EnemiesMapping {

	protected static ArrayList<Enemy> enemies = new ArrayList<>();

	// Nemici per livello
	// 4 3 3 4 6 7 4 10

	/**
	 * Metodo che restituisce il numero di nemici assegnati a ogni livello.
	 * @param levelData
	 * @return
	 */
	public static int getHowManyEnemiesPerLevel(int[][] levelData) {
		// Se primo livello allora creo 4 nemici
		if (levelData.equals(TilesC.levelOneData)) {
			return 4;
		}
		if (levelData.equals(TilesC.levelTwoData) || levelData.equals(TilesC.levelThreeData)) {
			return 3;
		}
		if (levelData.equals(TilesC.levelFourData)) {
			return 4;
		}
		if (levelData.equals(TilesC.levelFiveData)) {
			return 6;
		}
		if (levelData.equals(TilesC.levelSixData)) {
			return 7;
		}
		if (levelData.equals(TilesC.levelSevenData)) {
			return 4;
		}
		if (levelData.equals(TilesC.levelEightData)) {
			return 10;
		}
		// Se non ho un livello
		return 0;
	}

	/**
	 * Metodo che inserisce i nemici.
	 * @param levelData
	 */
	public static void insertEnemies(int[][] levelData) {
		// Numero di nemici da inserire
		int numEnemies = getHowManyEnemiesPerLevel(levelData);

		// Init posizione di un nemico
		int newEnemyX;
		int newEnemyY;

		// For per numero di nemici
		for (int i=0; i<numEnemies; i++) {
			// Finché non trovo posizione adatta casuale continuo
			while (true) {
				int tryX = (int)(Math.random() * 10 + 1);
				int tryY = (int)(Math.random() * 13 + 1);

				// Se ho trovato posizione adatta break dal while
				if (TilesC.canPlace(tryX, tryY)) {
					newEnemyX = tryY*48-1;
					newEnemyY = tryX*48;
					break;
				}
			}
			// Se esco dal while vuol dire che una posizione per init un nemico l'ho trovata e lo creo
			// Ho 3 tipi di nemici quindi il massimo numero random deve essere 3
			int randomEnemyType = (int)(Math.random() * 3 + 1);
			if (randomEnemyType==ZenChan.ZEN_CHAN) {
				Enemy newEnemy = new ZenChan(newEnemyX, newEnemyY);
				enemies.add(newEnemy);
			}
			// Se il tipo di nemico è Drunk
			else if (randomEnemyType==Drunk.DRUNK){
				Enemy newEnemy = new Drunk(newEnemyX, newEnemyY);
				enemies.add(newEnemy);
			}
			// Se il tipo di nemico è Monsta
			else if (randomEnemyType==Invader.INVADER) {
				Enemy newEnemy = new Invader(newEnemyX, newEnemyY);
				enemies.add(newEnemy);
			}

			// CONTINUARE QUI SE SI VUOLE AGGIUNGERE ALTRI NEMICI

		}
	}


	/**
	 * Usato quando si gioca una nuova partita
	 * Forse da cambiare con un remove nemico quando muore così la mappa automaticamente
	 * diventa vuota quando si uccidono tutti i nemici
	 * (nuovo livello quando questa mappa diventa vuota se si scende nel buco?) idea
	 */

	/**
	 * Metodo che resetta la lista dei nemici.
	 */
	public static void resetEnemiesList() {
		enemies.clear();
	}

	/**
	 * Metodo che restituisce la lista dei nemici.
	 * @return
	 */
	public static ArrayList<Enemy> getEnemies(){
		return enemies;
	}


}

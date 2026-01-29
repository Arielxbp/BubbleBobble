package model;

/**
 * Questa classe contiene tutti i dati dei livelli.
 */
public class TilesC {


	static final int[][]levelOneData = {{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
										{0, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 0},
										{0, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 0},
										{0, 8, 8, 0, 0, 0, 8, 8, 0, 8, 8, 0}, // gira la testa antiorario di 90 per vedere il livello
										{0, 8, 8, 8, 0, 8, 8, 8, 0, 8, 8, 0}, // Ricorda che è flippato, quindi sopra uguale sotto
										{8, 8, 8, 8, 0, 8, 8, 8, 0, 8, 8, 8},
										{8, 8, 8, 8, 0, 8, 8, 0, 0, 8, 8, 8},
										{0, 8, 8, 8, 8, 8, 8, 0, 8, 8, 8, 0}, // Se a sinistra di un 8 ce 8 e a destra ce 0 allora nemico
										{0, 8, 8, 8, 8, 8, 8, 0, 8, 8, 8, 0},
										{8, 8, 8, 8, 0, 8, 8, 0, 0, 8, 8, 8},
										{8, 8, 8, 8, 0, 8, 8, 8, 0, 8, 8, 8},
										{0, 8, 8, 8, 0, 8, 8, 8, 0, 8, 8, 0},
										{0, 8, 8, 0, 0, 0, 8, 8, 0, 8, 8, 0},
										{0, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 0},
										{0, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 0},
										{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}};

	static final int[][]levelTwoData = {{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
										{1, 8, 8, 8, 8, 8, 8, 1, 8, 8, 8, 1},
										{1, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 1},
										{1, 8, 8, 1, 8, 8, 8, 8, 8, 8, 8, 1},
										{1, 8, 8, 1, 1, 8, 8, 8, 8, 1, 1, 1},
										{8, 8, 8, 1, 1, 8, 8, 8, 8, 1, 8, 8},
										{8, 8, 8, 1, 1, 8, 8, 8, 8, 8, 8, 8},
										{8, 8, 8, 1, 1, 8, 8, 8, 8, 8, 8, 8},
										{8, 8, 8, 1, 1, 8, 8, 8, 8, 8, 8, 8},
										{8, 8, 8, 1, 1, 8, 8, 8, 8, 8, 8, 8},
										{8, 8, 8, 1, 1, 8, 8, 8, 8, 1, 8, 8},
										{1, 8, 8, 1, 1, 8, 8, 8, 8, 1, 1, 1},
										{1, 8, 8, 1, 8, 8, 8, 8, 8, 8, 8, 1},
										{1, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 1},
										{1, 8, 8, 8, 8, 8, 8, 1, 8, 8, 8, 1},
										{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}};

	static final int[][]levelThreeData = {{2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2},
										  {8, 8, 8, 2, 8, 8, 8, 8, 8, 8, 8, 8},
										  {8, 8, 8, 2, 8, 8, 8, 8, 8, 8, 8, 8},
										  {2, 8, 8, 2, 8, 8, 8, 2, 8, 8, 8, 2},
										  {2, 8, 8, 2, 8, 8, 8, 8, 8, 8, 8, 2},
										  {8, 8, 8, 2, 8, 8, 8, 8, 8, 8, 8, 2},
										  {8, 8, 8, 8, 8, 8, 8, 2, 8, 8, 8, 2},
										  {8, 8, 8, 8, 8, 8, 8, 2, 8, 8, 8, 2},
										  {8, 8, 8, 8, 8, 8, 8, 2, 8, 8, 8, 2},
										  {8, 8, 8, 8, 8, 8, 8, 2, 8, 8, 8, 2},
										  {8, 8, 8, 2, 8, 8, 8, 8, 8, 8, 8, 2},
										  {2, 8, 8, 2, 8, 8, 8, 8, 8, 8, 8, 2},
										  {2, 8, 8, 2, 8, 8, 8, 2, 8, 8, 8, 2},
										  {8, 8, 8, 2, 8, 8, 8, 8, 8, 8, 8, 8},
										  {8, 8, 8, 2, 8, 8, 8, 8, 8, 8, 8, 8},
										  {2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}};

	static final int[][]levelFourData = {{3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3},
										 {8, 8, 8, 8, 8, 3, 8, 8, 3, 8, 8, 8},
										 {8, 8, 8, 8, 8, 3, 8, 8, 8, 8, 8, 8},
										 {8, 8, 8, 8, 8, 3, 8, 8, 8, 8, 8, 8},
										 {3, 8, 8, 8, 8, 3, 8, 8, 8, 8, 8, 3},
										 {3, 8, 8, 8, 8, 3, 8, 8, 8, 8, 8, 3},
										 {3, 8, 8, 8, 8, 8, 8, 8, 3, 8, 8, 3},
										 {3, 3, 8, 8, 8, 8, 8, 8, 3, 3, 8, 3},
										 {3, 3, 8, 8, 8, 8, 8, 8, 3, 3, 8, 3},
										 {3, 8, 8, 8, 8, 8, 8, 8, 3, 8, 8, 3},
										 {3, 8, 8, 8, 8, 3, 8, 8, 8, 8, 8, 3},
										 {3, 8, 8, 8, 8, 3, 8, 8, 8, 8, 8, 3},
										 {8, 8, 8, 8, 8, 3, 8, 8, 8, 8, 8, 8},
										 {8, 8, 8, 8, 8, 3, 8, 8, 8, 8, 8, 8},
										 {8, 8, 8, 8, 8, 3, 8, 8, 3, 8, 8, 8},
										 {3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}};

	static final int[][]levelFiveData = {{4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4},
										 {8, 8, 8, 4, 8, 8, 8, 4, 8, 8, 8, 4},
										 {8, 8, 8, 4, 8, 8, 8, 4, 8, 8, 8, 4},
										 {8, 8, 8, 4, 8, 8, 8, 4, 8, 8, 8, 4},
										 {4, 8, 8, 4, 8, 8, 8, 4, 8, 8, 8, 4},
										 {4, 8, 8, 4, 8, 8, 8, 4, 8, 8, 8, 4},
										 {4, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 4},
										 {8, 8, 8, 8, 8, 4, 8, 8, 8, 4, 8, 8},
										 {8, 8, 8, 8, 8, 4, 8, 8, 8, 4, 8, 8},
										 {4, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 4},
										 {4, 8, 8, 4, 8, 8, 8, 4, 8, 8, 8, 4},
										 {4, 8, 8, 4, 8, 8, 8, 4, 8, 8, 8, 4},
										 {8, 8, 8, 4, 8, 8, 8, 4, 8, 8, 8, 4},
										 {8, 8, 8, 4, 8, 8, 8, 4, 8, 8, 8, 4},
										 {8, 8, 8, 4, 8, 8, 8, 4, 8, 8, 8, 4},
										 {4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}};

	static final int[][]levelSixData = {{5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5},
										{5, 8, 8, 5, 8, 8, 8, 8, 8, 8, 8, 5},
										{5, 8, 8, 5, 8, 8, 8, 8, 8, 8, 8, 5},
										{5, 8, 8, 5, 8, 8, 8, 5, 8, 8, 8, 5},
										{5, 8, 8, 5, 8, 8, 8, 5, 8, 8, 8, 5},
										{5, 8, 8, 5, 8, 8, 8, 5, 8, 8, 8, 5},
										{8, 8, 8, 5, 8, 8, 8, 5, 8, 8, 8, 8},
										{8, 8, 8, 5, 8, 8, 8, 5, 8, 8, 8, 8},
										{8, 8, 8, 5, 8, 8, 8, 5, 8, 8, 8, 8},
										{8, 8, 8, 5, 8, 8, 8, 5, 8, 8, 8, 8},
										{5, 8, 8, 5, 8, 8, 8, 5, 8, 8, 8, 5},
										{5, 8, 8, 5, 8, 8, 8, 5, 8, 8, 8, 5},
										{5, 8, 8, 5, 8, 8, 8, 5, 8, 8, 8, 5},
										{5, 8, 8, 8, 8, 8, 8, 5, 8, 8, 8, 5},
										{5, 8, 8, 8, 8, 8, 8, 5, 8, 8, 8, 5},
										{5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}};

	static final int[][]levelSevenData = {{6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6},
										  {6, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 6},
										  {6, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 6},
										  {6, 8, 8, 6, 6, 8, 8, 8, 8, 6, 8, 6},
										  {6, 8, 8, 8, 6, 8, 8, 6, 6, 6, 8, 6},
										  {6, 8, 8, 8, 6, 8, 8, 6, 8, 8, 8, 6},
										  {8, 8, 8, 8, 6, 8, 8, 6, 8, 8, 8, 8},
										  {8, 8, 8, 8, 6, 8, 8, 6, 8, 8, 8, 8},
										  {8, 8, 8, 8, 6, 8, 8, 6, 8, 8, 8, 8},
										  {8, 8, 8, 8, 6, 8, 8, 6, 8, 8, 8, 8},
										  {6, 8, 8, 8, 6, 8, 8, 6, 8, 8, 8, 6},
										  {6, 8, 8, 8, 6, 8, 8, 6, 6, 6, 8, 6},
										  {6, 8, 8, 6, 6, 8, 8, 8, 8, 6, 8, 6},
										  {6, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 6},
										  {6, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 6},
										  {6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}};

	static final int[][]levelEightData = {{7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7},
										  {7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 7},
										  {7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 7},
										  {7, 8, 8, 7, 8, 7, 8, 7, 8, 7, 8, 7},
										  {7, 8, 8, 7, 8, 7, 8, 7, 8, 7, 8, 7},
										  {8, 8, 8, 7, 8, 7, 8, 7, 8, 7, 8, 8},
										  {8, 8, 8, 8, 8, 7, 8, 8, 8, 7, 8, 8},
										  {8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8},
										  {8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8},
										  {8, 8, 8, 8, 8, 7, 8, 8, 8, 7, 8, 8},
										  {8, 8, 8, 7, 8, 7, 8, 7, 8, 7, 8, 8},
										  {7, 8, 8, 7, 8, 7, 8, 7, 8, 7, 8, 7},
										  {7, 8, 8, 7, 8, 7, 8, 7, 8, 7, 8, 7},
										  {7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 7},
										  {7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 7},
										  {7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7}};

	static int[][] currentLevelData = levelOneData;

	// Usato dal enemiesMapper per inserire i nemici nel livello
	// 8 sono gli spazi vuoti e 0 sono i blocchi

	/**
	 * Metodo che restituisce se qualcosa può essere piazzato in quella posizione.
	 * @param riga
	 * @param colonna
	 * @return
	 */
	public static boolean canPlace(int riga, int colonna) {
		if (currentLevelData[colonna][riga]==8 && currentLevelData[colonna][riga+1]!=8) {
			return true;
		}
		return false;
	}

	// Restituisco le coordinate dei blocchi del livello attuale
	/**
	 * Metodo che restituisce le coordinate dei blocchi del livello attuale.
	 * @return
	 */
	public static int[][] getCurrentLevelData() {
		return currentLevelData;
	}

	// Imposto il nuovo livello attuale
	/**
	 * Metodo che imposta il livello attuale.
	 * @param currentLevelData
	 */
	public static void setCurrentLevelData(int[][] currentLevelData) {
		TilesC.currentLevelData = currentLevelData;
	}

	/**
	 * USATO PER DEBUG. (non più)
	 * <p> Metodo che serve per cambiare livello.
	 */
	public static void DEBUGgoToNextLevel() {
		if (currentLevelData.equals(levelOneData)) {
			setCurrentLevelData(levelTwoData);
			EnemiesMapping.resetEnemiesList();
			EnemiesMapping.insertEnemies(currentLevelData);
		}
		else if (currentLevelData.equals(levelTwoData)) {
			setCurrentLevelData(levelThreeData);
			EnemiesMapping.resetEnemiesList();
			EnemiesMapping.insertEnemies(currentLevelData);
		}
		else if (currentLevelData.equals(levelThreeData)) {
			setCurrentLevelData(levelFourData);
			EnemiesMapping.resetEnemiesList();
			EnemiesMapping.insertEnemies(currentLevelData);
		}
		else if (currentLevelData.equals(levelFourData)) {
			setCurrentLevelData(levelFiveData);
			EnemiesMapping.resetEnemiesList();
			EnemiesMapping.insertEnemies(currentLevelData);
		}
		else if (currentLevelData.equals(levelFiveData)) {
			setCurrentLevelData(levelSixData);
			EnemiesMapping.resetEnemiesList();
			EnemiesMapping.insertEnemies(currentLevelData);
		}
		else if (currentLevelData.equals(levelSixData)) {
			setCurrentLevelData(levelSevenData);
			EnemiesMapping.resetEnemiesList();
			EnemiesMapping.insertEnemies(currentLevelData);
		}
		else if (currentLevelData.equals(levelSevenData)) {
			setCurrentLevelData(levelEightData);
			EnemiesMapping.resetEnemiesList();
			EnemiesMapping.insertEnemies(currentLevelData);
		}
		else if (currentLevelData.equals(levelEightData)) {
			setCurrentLevelData(levelOneData);
			EnemiesMapping.resetEnemiesList();
			EnemiesMapping.insertEnemies(currentLevelData);
		}
	}

	/**
	 * Metodo che restituisce le coordinate dei blocchi del livello uno
	 * @return
	 */
	public static int[][] getLevelonedata() {
		return levelOneData;
	}

	/**
	 * Metodo che restituisce le coordinate dei blocchi del livello due
	 * @return
	 */
	public static int[][] getLeveltwodata() {
		return levelTwoData;
	}

	/**
	 * Metodo che restituisce le coordinate dei blocchi del livello tre
	 * @return
	 */
	public static int[][] getLevelthreedata() {
		return levelThreeData;
	}

	/**
	 * Metodo che restituisce le coordinate dei blocchi del livello quattro
	 * @return
	 */
	public static int[][] getLevelfourdata() {
		return levelFourData;
	}

	/**
	 * Metodo che restituisce le coordinate dei blocchi del livello cinque
	 * @return
	 */
	public static int[][] getLevelfivedata() {
		return levelFiveData;
	}

	/**
	 * Metodo che restituisce le coordinate dei blocchi del livello sei
	 * @return
	 */
	public static int[][] getLevelsixdata() {
		return levelSixData;
	}

	/**
	 * Metodo che restituisce le coordinate dei blocchi del livello sette
	 * @return
	 */
	public static int[][] getLevelsevendata() {
		return levelSevenData;
	}

	/**
	 * Metodo che restituisce le coordinate dei blocchi del livello otto
	 * @return
	 */
	public static int[][] getLeveleightdata() {
		return levelEightData;
	}
}

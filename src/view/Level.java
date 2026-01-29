package view;

/**
 * Questa classe rappresenta un livello da disegnare.
 */
public class Level
{
	private int[][] levelData;

	/**
	 * Costruttore della classe.
	 * @param levelData
	 */
	public Level(int[][] levelData)
	{
		this.levelData = levelData;
	}

	/**
	 * Metodo che restituisce i dati da disegnare.
	 * @param x
	 * @param y
	 * @return
	 */
	public int getSpriteIndex(int x, int y)
	{
		return levelData[x][y];
	}
}

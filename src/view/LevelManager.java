package view;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import model.TilesC;

/**
 * Questa classe gestisce le immagini dei livelli da disegnare.
 */
public class LevelManager
{

	private BufferedImage[] levelSprites;
	private Level levelOne;
	private Level levelTwo;
	private Level levelThree;
	private Level levelFour;
	private Level levelFive;
	private Level levelSix;
	private Level levelSeven;
	private Level levelEight;

	private int scaledTileSize = GameWindow.TILESIZE;

	/**
	 * Costruttore della classe.
	 */
	public LevelManager()
	{
		loadSprites();
		// Qui inizializzo ogni livello con la sua matrice int[][] dei blocchi
		levelOne   = new Level(TilesC.getLevelonedata());
		levelTwo   = new Level(TilesC.getLeveltwodata());
		levelThree = new Level(TilesC.getLevelthreedata());
		levelFour  = new Level(TilesC.getLevelfourdata());
		levelFive  = new Level(TilesC.getLevelfivedata());
		levelSix   = new Level(TilesC.getLevelsixdata());
		levelSeven = new Level(TilesC.getLevelsevendata());
		levelEight = new Level(TilesC.getLeveleightdata());
		
	}

	/**
	 * Used to load the 8 different tile sprite needed for every level.
	 * Every levelSprites[index] has a different tile, taken from LevelsSprite.png.
	 * Level 1 has index 0; level 2 has index 1; etc...
	 */

	/**
	 * Metodo che carica le sprite dei singoli blocchi da disegnare.
	 */
	private void loadSprites()
	{
		BufferedImage img = LoadAndSaveFile.getSprites(LoadAndSaveFile.LEVEL_SPRITES);
		levelSprites = new BufferedImage[4*3]; // array of 12 elements, so from 0 to 11. from 8 inclusive is blank
		for (int i=0; i<3; i++) // i is height
		{
			for (int j=0; j<4; j++) // j is lenght
			{
				int index = i*4 + j;
				levelSprites[index] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}
	}

	/**
	 * Metodo che disegna i blocchi.
	 * @param g
	 */
	public void drawBlocks(Graphics g)
	{
		Level toDraw = null;
		if (TilesC.getCurrentLevelData()==TilesC.getLevelonedata()) {
			toDraw = levelOne;
		}
		if (TilesC.getCurrentLevelData()==TilesC.getLeveltwodata()) {
			toDraw = levelTwo;
		}
		if (TilesC.getCurrentLevelData()==TilesC.getLevelthreedata()) {
			toDraw = levelThree;
		}
		if (TilesC.getCurrentLevelData()==TilesC.getLevelfourdata()) {
			toDraw = levelFour;
		}
		if (TilesC.getCurrentLevelData()==TilesC.getLevelfivedata()) {
			toDraw = levelFive;
		}
		if (TilesC.getCurrentLevelData()==TilesC.getLevelsixdata()) {
			toDraw = levelSix;
		}
		if (TilesC.getCurrentLevelData()==TilesC.getLevelsevendata()) {
			toDraw = levelSeven;
		}
		if (TilesC.getCurrentLevelData()==TilesC.getLeveleightdata()) {
			toDraw = levelEight;
		}
		for (int i=0; i<GameWindow.SCREENROWS; i++)
		{
			for (int j=0; j<GameWindow.SCREENCOLUMNS; j++)
			{
				// questo index varia in base al colore Red dell'immagine
				// change this index to the other levels to draw other levels
				int index = toDraw.getSpriteIndex(j, i);

				g.drawImage(levelSprites[index], j*scaledTileSize, i*scaledTileSize, scaledTileSize, scaledTileSize, null);
			}
		}
	}

}

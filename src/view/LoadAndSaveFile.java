package view;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;


/**
 * Questa classe contiene tutti i path delle immagini da disegnare (tranne dei livelli).
 */
public class LoadAndSaveFile
{
	public static final String LEVEL_SPRITES   = "/levels/LevelsSprite.png";

	public static final String PLAYER_SPRITES = "/player/BubSprites.png";
	public static final String PLAYER_HEART = "/player/PlayerHeart.png";

	public static final String ZENCHAN_SPRITES = "/enemies/ZenChan.png";
	public static final String DRUNK_SPRITES = "/enemies/Drunk.png";
	public static final String INVADER = "/enemies/Invader.png";

	public static final String BUBBLE_SPRITES = "/bubble/Bubble.png";
	public static final String RUM_SPRITES = "/projectile/Rum.png";

	public static final String THUNDER_BUBBLE = "/powerUps/ThunderBubble.png";

	public static final String PINK_CANDY = "/powerUps/PinkCandy.png";
	public static final String BLUE_CANDY = "/powerUps/BlueCandy.png";
	public static final String YELLOW_CANDY = "/powerUps/YellowCandy.png";

	public static final String PINK_RING = "/powerUps/PinkRing.png";
	public static final String RED_RING = "/powerUps/RedRing.png";
	public static final String BLUE_RING= "/powerUps/BlueRing.png";

	public static final String BLUE_LANTERN = "/powerUps/BlueLantern.png";
	public static final String YELLOW_LANTERN = "/powerUps/YellowLantern.png";

	public static final String CLOCK = "/powerUps/Clock.png";

	public static final String MAGIC_CLOAK = "/powerUps/MagicCloak.png";


	/**
	 * Used to get an image from a file path.
	 * @param fileName
	 * @return An img : BufferedImage
	 */

	/**
	 * Metodo che carica gli sprite da disegnare.
	 * @param fileName
	 * @return
	 */
	public static BufferedImage getSprites(String fileName)
	{
		BufferedImage img = null;

		try
		{
			img = ImageIO.read(LoadAndSaveFile.class.getResourceAsStream(fileName));
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
		return img;
	}
}

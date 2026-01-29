package view;

import static view.Constants.PlayerConstants.ATTACK;
import static view.Constants.PlayerConstants.ATTACKLEFT;
import static view.Constants.PlayerConstants.FALLING;
import static view.Constants.PlayerConstants.FALLINGLEFT;
import static view.Constants.PlayerConstants.IDLE;
import static view.Constants.PlayerConstants.IDLELEFT;
import static view.Constants.PlayerConstants.JUMPING;
import static view.Constants.PlayerConstants.JUMPINGLEFT;
import static view.Constants.PlayerConstants.RLEFT;
import static view.Constants.PlayerConstants.RUNNING;
import static view.Constants.PlayerConstants.getSpriteAmount;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.Observable;
import java.util.Observer;

import model.Player;

/**
 * Questa classe rappresenta una view del Player.
 */
public class PlayerManager implements Observer{

	/**
	 * SPRITE SETTINGS
	 */
	//private BufferedImage img;
	private BufferedImage[][] animations;
	private int animationTick, animationIndex, animationSpeed=25;
	private int scaledTileSize = GameWindow.TILESIZE;
	private BufferedImage playerHeart = LoadAndSaveFile.getSprites(LoadAndSaveFile.PLAYER_HEART);

	/**
	 * PLAYER MODEL
	 */
	private Player model;

	/**
	 * PLAYER SETTINGS
	 */
	private int playerAction = IDLE;
	private int playerX;
	private int playerY;
	private boolean alive;

	/**
	 * Costruttore della classe.
	 * @param model
	 */
	public PlayerManager(Player model)
	{
		this.model = model;
		loadAnimations();
		getUpdatedData();
	}

	// Chiamato solo se viene creato una nuova partita
	/**
	 * Metodo che aggiorna il model osservato.
	 * @param player
	 */
	public void changeToNewPlayerModel(Player player) {
		this.model = player;
	}

	/**
	 * Metodo che carica le animazioni da disegnare.
	 */
	private void loadAnimations()
	{
		BufferedImage img = LoadAndSaveFile.getSprites(LoadAndSaveFile.PLAYER_SPRITES);

		animations = new BufferedImage[10][5];

		for (int i=0; i < animations.length; i++)
		{
			for (int j=0; j<animations[i].length; j++)
			{
				animations[i][j] = img.getSubimage(j*16, i*16, 16, 16);
			}
		}
	}

	/**
	 * Metodo che disegna il player.
	 * @param g
	 */
	public void drawPlayer(Graphics g)
	{
		// Metodo interno della view
		updateAnimations();
		// Metodo interno della view
		setAnimation();

		if (!alive) {
			// cambiare playerAction a una sprite nuova che non ho ancora inserito bruh
			// gameOver();
			// metodo che fa stoppare il gioco (forse smettendo di disegnare)
			// tramite tipo boolean gameOver() <- se true allora returna senza continuare
			// il metodo drawPlayer
		}

		// Disegno le vite
		int remainingHealth = model.getHealth();
		for (int i=0; i<remainingHealth; i++) {
			g.drawImage(playerHeart, 0, 480-48*i, scaledTileSize, scaledTileSize, null);
		}
		// Disegno a tratti se invincibile
		if (model.isInvincible() && model.getInvincibleTimeIndex()%10 == 0) {
			g.drawImage(animations[playerAction][animationIndex], playerX, playerY, scaledTileSize, scaledTileSize, null);
		}
		// Caso per non disegnarlo usando il resto del index di invincibleTime diviso 10 se non vale 0
		else if (model.isInvincible() && model.getInvincibleTimeIndex()%10 != 0) {
			// Non lo disegno.
		}
		else {
			g.drawImage(animations[playerAction][animationIndex], playerX, playerY, scaledTileSize, scaledTileSize, null);
		}

	}


	/**
	 * player model got updated if this method is called so we update to the new variables
	 */

	/**
	 * Metodo richiamato da notifyObservers.
	 */
	@Override
	public void update(Observable o, Object arg) {
		getUpdatedData();

	}

	// Chiamato solo se il model viene aggiornato
	/**
	 * Metodo che richiede i dati aggiornati del player.
	 */
	public void getUpdatedData() {
		playerX = (int) model.getHitbox().x;
		playerY = (int) model.getHitbox().y;
		alive = model.isAlive();
	}

	/**
	 * Metodo che aggiorna le animazioni da disegnare.
	 */
	private void updateAnimations()
	{
		animationTick++;
		if (animationTick >= animationSpeed)
		{
			animationTick = 0;
			animationIndex ++;

			if (animationIndex >= getSpriteAmount(playerAction)) //
			{
				animationIndex = 0;
				//model.setAttacking(false); // cambiare a setter del model
			}
		}
	}

	/**
	 * Metodo che imposta quale animazione da disegnare.
	 */
	public void setAnimation()
	{
		int startAnimation = playerAction;

		if (model.isMoving() && model.isLeft())
		{
			playerAction = RLEFT;
		}
		else if (model.isMoving() && model.isRight())
		{
			playerAction = RUNNING;

		}
		else if (model.getFacing()=="left" && !model.isMoving())
		{
			playerAction = IDLELEFT;
		}
		else if (model.getFacing()=="right" && !model.isMoving())
		{
			playerAction = IDLE;
		}

		if (model.isJump() && model.isMoving() && model.getFacing()=="left")
		{
			playerAction = JUMPINGLEFT;
		}
		else if (model.isJump() && model.isMoving())
		{
			playerAction = JUMPING;
		}
		else if (model.isJump() && !model.isMoving() && model.isLeft())
		{
			playerAction = JUMPINGLEFT;
		}
		else if (model.isJump())
		{
			playerAction = JUMPING;
		}

		if (model.isFalling() && model.getFacing().equals("right")) {
			playerAction = FALLING;
		}
		else if (model.isFalling() && model.getFacing()=="left") {
			playerAction = FALLINGLEFT;
		}

		if (model.isMoving() && model.getFacing().equals("left") && model.isAttacking())
		{
			playerAction = ATTACKLEFT;
		}
		else if (model.isMoving() && model.isAttacking())
		{
			playerAction = ATTACK;
		}
		else if (model.getFacing()=="left" && model.isAttacking())
		{
			playerAction = ATTACKLEFT;
		}
		else if (model.isAttacking())
		{
			playerAction = ATTACK;
		}

		if (startAnimation != playerAction) // If the playerAction changed from the beginning we reset animation fields to get a full new animation.
		{
			animationTick = 0;
			animationIndex = 0;
		}
	}
}

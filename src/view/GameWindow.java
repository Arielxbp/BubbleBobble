package view;

import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JFrame;
import javax.swing.WindowConstants;

/**
 * Questa classe rappresenta la finestra del programma.
 */
public class GameWindow extends JFrame {

	Thread gameThread;
	GamePanel gamePanel;

	// Screen/Game settings
	static final int ORIGINALTILESIZE = 16; // pixel
	static final int SCALE = 3;
	static final int TILESIZE = ORIGINALTILESIZE * SCALE;
	static final int SCREENCOLUMNS = 16; // n of tiles
	static final int SCREENROWS = 12; // n of tiles
	static final int SCREENWIDTH = TILESIZE * SCREENCOLUMNS; // size of width of the panel
	static final int SCREENHEIGHT = TILESIZE * SCREENROWS; // size of height of the panel

	// Game settings
	static final int FPS = 60;

	/**
	 * Costruttore della classe.
	 * <p> Crea la finestra del programma.
	 */
	public GameWindow() {


		setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE); // DEFAULT OPERATION TO DO WHEN CLOSING THE WINDOW
		setResizable(false); // SETS IF THE WINDOW IS RESIZABLE
		setTitle("JBubbleBobble"); // SETS THE TITLE OF THE WINDOW
		setLocationRelativeTo(null); // SETS THE LOCATION OF THE WINDOW ON THE SCREEN, IF NULL THEN SETS IT IN THE CENTER OF THE SCREEN
		setVisible(true); // SETS THE VISIBILITY OF THE WINDOW. PUT THIS LINE IN THE LAST LINE

	}

	/**
	 * Metodo per disegnare la finestra.
	 * @param g
	 */
	public void paintComponent(Graphics g)
	{
		// Better Graphics that adds more functionalities
		Graphics2D g2 = (Graphics2D) g;

		gamePanel.paintComponent(g2);
	}

	/**
	 * Metodo che restituisce il numero dei frame per secondo.
	 * @return
	 */
	public int getFPS() {return FPS;}
}

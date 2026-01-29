package view;

import java.awt.Graphics2D;
import java.util.Observer;

/**
 * Interfaccia usata da tutti gli schermi.
 * <p> Estende l'interfaccia Observer.
 */
public interface Screen extends Observer {

	/**
	 * Metodo usato per disegnare lo schermo.
	 * @param g2
	 * @param gamePanel
	 */
	public void drawPanel(Graphics2D g2, GamePanel gamePanel);
}

package model;

import java.util.Observable;

/**
 * Questa classe rappresenta il modello del GameOver.
 */
public class GameOverModel extends Observable{

	private int cursorIndex = 0;

	/**
	 * Metodo che aggiorna il modello.
	 */
	public void update() {
		this.setChanged();
		this.notifyObservers();
	}

	/**
	 * Metodo che restituisce l'indice del cursore.
	 * @return
	 */
	public int getCursorIndex() {
		return cursorIndex;
	}

	/**
	 * Metodo che imposta l'indice del cursore.
	 * @param cursorIndex
	 */
	public void setCursorIndex(int cursorIndex) {
		if (cursorIndex==3) {
			this.cursorIndex=0;
		} else if (cursorIndex==-1) {
			this.cursorIndex=2;
		} else {
			this.cursorIndex=cursorIndex;
		}
		update();
	}



}

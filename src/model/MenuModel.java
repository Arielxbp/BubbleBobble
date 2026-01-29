package model;

import java.util.Observable;

/**
 * Questa classe rappresenta il modello del Menu.
 */
public class MenuModel extends Observable{

	private int cursorIndex = 0;

	/**
	 * Metodo che aggiorna il modello.
	 */
	public void update() {
		// metto lo stato che sono stato aggiornato a true
		this.setChanged();

		// notifico ai miei osservatori che sono cambiato e che sono il menu
		this.notifyObservers();
	}

	/**
	 * Metodo che restituisce l'index del cursore.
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

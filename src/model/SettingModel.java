package model;

import java.util.Observable;

/**
 * Questa classe rappresenta il modello del Setting.
 */
public class SettingModel extends Observable{

	private int cursorIndex = 0;
	private int avatarIndex = 0;
	private String playerNickname = "";


	/**
	 * Metodo per aggiungere il nickname del giocatore.
	 * @param c
	 */
	public void addCharToNickname(String c) {
		playerNickname+=c;
		update();
	}

	/**
	 * Metodo per modificare il nickname del giocatore.
	 */
	public void backspaceToNickname() {
		if (playerNickname.length()>0) {
			playerNickname = playerNickname.substring(0, playerNickname.length()-1);
		}
		update();
	}

	/**
	 * Metodo che restituisce il nickname del giocatore.
	 * @return
	 */
	public String getPlayerNickname() {
		return playerNickname;
	}

	/**
	 * Metodo che aggiorna i dati.
	 * <p> Notifica i suoi osservatori dei cambi fatti.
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
		if (cursorIndex==2) {
			this.cursorIndex=0;
		} else if (cursorIndex==-1) {
			this.cursorIndex=1;
		} else {
			this.cursorIndex=cursorIndex;
		}
		update();
	}

	/**
	 * Metodo che restituisce l'indice dell'avatarSprite.
	 * @return
	 */
	public int getAvatarIndex() {
		return avatarIndex;
	}

	/**
	 * Metodo che imposta l'indice dell'avatarSprite.
	 * @param avatarIndex
	 */
	public void setAvatarIndex(int avatarIndex) {
		if (avatarIndex==11) {
			this.avatarIndex=0;
		} else if (avatarIndex==-1) {
			this.avatarIndex =10;
		} else {
			this.avatarIndex = avatarIndex;
		}
//		DataManager.saveSingleDataOfPlayer(DataManager.getNickname(), "AS");
		update();
	}

}

package controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import model.GameModel;
import model.GameOverModel;
import model.GameWonModel;
import model.MenuModel;
import model.SettingModel;
import model.TilesC;
import view.AudioManager;
import view.GamePanel;

/**
 * Questa classe gestisce gli input da tastiera.
 */
public class KeyManager implements KeyListener{

	private static KeyManager instance = null;

	private GameControl gameControl;
	
	private MenuModel menuM;
	private GameModel gameM;
	private GameOverModel gameOverM;
	private GameWonModel gameWonM;
	private SettingModel settingM;
	
	private GamePanel gamePanel;

	// Private constructor so it can only exist one instance of this class
	/**
	 * Costruttore della classe privato -> Design pattern Singleton.
	 */
	private KeyManager() {}

	// Only way to get the single instance of this class
	/**
	 * Restituisce l'istanza della classe se esiste.
	 * <p> Se non esiste un'istanza allora ne crea una e la restituisce.
	 * <p> Design pattern Singleton.
	 * @return
	 */
    public static KeyManager getInstance() {
        if(instance == null){
            instance = new KeyManager();}
        return instance;
    }

	/**
	 * Metodo per aggiungere un'istanza di GameOverModel.
	 * @param gameOverModel
	 */
    public void addGameOverM(GameOverModel gameOverModel) {
		this.gameOverM = gameOverModel;
	}

	/**
	 * Metodo per aggiungere un'istanza di GameWonModel.
	 * @param gameWonModel
	 */
    public void addGameWonM(GameWonModel gameWonModel) {
		this.gameWonM = gameWonModel;
	}

	/**
	 * Metodo per aggiungere un'istanza di SettingModel.
	 * @param settingModel
	 */
    public void addSettingM(SettingModel settingModel) {
    	this.settingM = settingModel;
    }

	/**
	 * Metodo per aggiungere un'istanza di MenuModel.
	 * @param model
	 */
    public void addMenuM(MenuModel model) {
    	this.menuM = model;
    }

	/**
	 * Metodo per aggiungere un'istanza di GameModel.
	 * @param model
	 */
    public void addGameM(GameModel model) {
    	this.gameM = model;
    }

	/**
	 * Metodo per aggiungere un'istanza di GamePanel.
	 * @param gamePanel
	 */
    public void addGamePanel(GamePanel gamePanel) {
    	this.gamePanel = gamePanel;
    }

	/**
	 * Metodo per aggiungere un'istanza di GameControl.
	 * @param gameControl
	 */
    public void addGameControl(GameControl gameControl) {
    	this.gameControl = gameControl;
    }


	/**
	 * Metodo che viene chiamato quando si preme un tasto.
	 */
	@Override
	public void keyPressed(KeyEvent e) {
		int code = e.getKeyCode();  // ritorna l'intero KeyCode associato con il tasto cliccato

		// Needed for the nickname input
        if(code == KeyEvent.VK_A && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("a");
        }
        if(code == KeyEvent.VK_B && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("b");
        }
        if(code == KeyEvent.VK_C && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("c");
        }
        if(code == KeyEvent.VK_D && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("d");
        }
        if(code == KeyEvent.VK_E && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("e");
        }
        if(code == KeyEvent.VK_F && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("f");
        }
        if(code == KeyEvent.VK_G && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("g");
        }
        if(code == KeyEvent.VK_H && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("h");
        }
        if(code == KeyEvent.VK_I && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("i");
        }
        if(code == KeyEvent.VK_J && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("j");
        }
        if(code == KeyEvent.VK_K && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("k");
        }
        if(code == KeyEvent.VK_L && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("l");
        }
        if(code == KeyEvent.VK_M && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("m");
        }
        if(code == KeyEvent.VK_N && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("n");
        }
        if(code == KeyEvent.VK_O && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("o");
        }
        if(code == KeyEvent.VK_P && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("p");
        }
        if(code == KeyEvent.VK_Q && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("q");
        }
        if(code == KeyEvent.VK_R && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("r");
        }
        if(code == KeyEvent.VK_S && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("s");
        }
        if(code == KeyEvent.VK_T && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("t");
        }
        if(code == KeyEvent.VK_U && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("u");
        }
        if(code == KeyEvent.VK_V && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("v");
        }
        if(code == KeyEvent.VK_W && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("w");
        }
        if(code == KeyEvent.VK_X && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("x");
        }
        if(code == KeyEvent.VK_Y && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.addCharToNickname("y");
        }
        if(code == KeyEvent.VK_Z && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {

        	settingM.addCharToNickname("z");
        }
        if(code == KeyEvent.VK_BACK_SPACE && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
        	settingM.backspaceToNickname();
        }
        if(code == KeyEvent.VK_0 && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {

        	settingM.addCharToNickname("0");
        }
        if(code == KeyEvent.VK_1 && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {

        	settingM.addCharToNickname("1");
        }
        if(code == KeyEvent.VK_2 && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {

        	settingM.addCharToNickname("2");
        }
        if(code == KeyEvent.VK_3 && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {

        	settingM.addCharToNickname("3");
        }
        if(code == KeyEvent.VK_4 && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {

        	settingM.addCharToNickname("4");
        }
        if(code == KeyEvent.VK_5 && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {

        	settingM.addCharToNickname("5");
        }
        if(code == KeyEvent.VK_6 && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {

        	settingM.addCharToNickname("6");
        }
        if(code == KeyEvent.VK_7 && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {

        	settingM.addCharToNickname("7");
        }
        if(code == KeyEvent.VK_8 && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {

        	settingM.addCharToNickname("8");
        }
        if(code == KeyEvent.VK_9 && gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {

        	settingM.addCharToNickname("9");
        }

        /**
         * Tasto Cheat che se premuto fa andare direttamente al prossimo livello. ( Non perfettamente funzionante )
         */
		if(code==KeyEvent.VK_D) {
			if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("GameScreen")) {
				TilesC.DEBUGgoToNextLevel();
			}
		}

		if(code==KeyEvent.VK_ENTER) {
			// Se sto nel settingScreen e il cursore sta su getData allora leggo i dati
			if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen") && settingM.getCursorIndex()==0) {
				// Mando il avatarSpriteIndex al dataManager
				DataManager.setAvatarSpriteIndex(settingM.getAvatarIndex());
				// Mando il nickname al dataManager
				DataManager.setNickName(settingM.getPlayerNickname());
				// Se sto in questo corpo vuol dire che sto cercando di avere dei dati di quel nickname oppure new player
				// Cerco di avere questi dati chiedendoli al datamanager
				// Questo metodo funziona che se esistono i dati allora ritorna la mappa di quel nickname ovvero i dati di quel nickname
				// Se non esistono allora restituisce una mappa con i dati inizializzati di un nuovo player con il nickname attuale
				gamePanel.getSettingScreen().setDataMap(DataManager.getDataOfNickname());
			}
		}

        if(code == KeyEvent.VK_LEFT) {  // se preme il tasto LEFT (freccetta sinistra) (sinistra)
        	// se il currentScreen disegnato è quello del gioco
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("GameScreen")) {
        		gameM.getPlayerModel().setLeft(true);
        	}
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen")) {
        		settingM.setAvatarIndex(settingM.getAvatarIndex()-1);
        	}
        }
        if(code == KeyEvent.VK_RIGHT) {  // se preme il tasto RIGHT (freccetta destra) (destra)
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("GameScreen")) {
        		gameM.getPlayerModel().setRight(true);
        	}
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen")) {
        		settingM.setAvatarIndex(settingM.getAvatarIndex()+1);
        	}
        }
        if(code == KeyEvent.VK_Z) {

            if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("MenuScreen")) {
            	// Se tasto START
            	if (menuM.getCursorIndex()==0) {
            		// Creo un nuovo gameModel
                	gameControl.linkNewGameModel();
                	// cambia screen in base a che posizione di cursor è stato cliccato z
                	gamePanel.changeCurrentScreen("GameScreen");
            	}
            	// Se tasto CONTINUE
            	else if (menuM.getCursorIndex()==1 && gameM!=null) {
            		// Se la partita è stata designata come stopped vuol dire che non è più giocabile
            		if (GameModel.getStopped()) {
            			return;
            		}
            		// Se la partita non è stata designata come stopped allora posso continuare a giocarci
            		else {
            		// Riprendo il game (era pausato)
            		GameModel.resumeGame();
            		// Ritorno al gameModel vecchio (istanza vecchia)
                	gamePanel.changeCurrentScreen("GameScreen");
            		}
            	}
            	// Se tasto SETTINGS
            	else if (menuM.getCursorIndex()==2) {
            		// Cambio a setting screen e mando i dati aggiornati se è finito un game
                	gamePanel.changeCurrentScreen("SettingScreen");
                	// Per aggiornare la leaderboard
                	gamePanel.getMenuScreen().updateLeaderboard(DataManager.getDataList());
            	}
            }
            else if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("GameWonScreen")) {

            	// Salvo i dati della partita vinta
				DataManager.saveSingleDataOfPlayer(DataManager.getNickname(), "WG");
				DataManager.saveSingleDataOfPlayer(DataManager.getNickname(), "BS");
				DataManager.saveSingleDataOfPlayer(DataManager.getNickname(), "ML");

            	// Se tasto RESTART
            	if (gameWonM.getCursorIndex()==0) {
            		// Salvo intanto i dati della partita vinta
            		gamePanel.getSettingScreen().setDataMap(DataManager.getDataOfNickname());
            		// Per aggiornare la leaderboard
            		gamePanel.getMenuScreen().updateLeaderboard(DataManager.getDataList());
            		// Creo un nuovo gameModel
                	gameControl.linkNewGameModel();
                	// e cambio il screen al gioco
                	gamePanel.changeCurrentScreen("GameScreen");
            	}
            	// Se tasto MENU
            	else if (gameWonM.getCursorIndex()==1) {
            		// Salvo i dati della partita vinta
            		gamePanel.getSettingScreen().setDataMap(DataManager.getDataOfNickname());
            		// Per aggiornare la leaderboard
            		gamePanel.getMenuScreen().updateLeaderboard(DataManager.getDataList());
                	gamePanel.changeCurrentScreen("MenuScreen");
            	}
            	// Se tasto QUIT
            	else if (gameWonM.getCursorIndex()==2) {
            		DataManager.writeFile();
            		System.exit(0);
            	}
            }
            else if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("GameOverScreen")) {
            	
            	// Salvo i dati della partita persa
				DataManager.saveSingleDataOfPlayer(DataManager.getNickname(), "LG");
				DataManager.saveSingleDataOfPlayer(DataManager.getNickname(), "BS");
				DataManager.saveSingleDataOfPlayer(DataManager.getNickname(), "ML");

				// Se tasto RETRY
            	if (gameOverM.getCursorIndex()==0) {
            		// Salvo i dati della partita persa
            		gamePanel.getSettingScreen().setDataMap(DataManager.getDataOfNickname());
            		// Per aggiornare la leaderboard
                	gamePanel.getMenuScreen().updateLeaderboard(DataManager.getDataList());
            		// Creo un nuovo gameModel
                	gameControl.linkNewGameModel();
                	// e cambio il screen al gioco
                	gamePanel.changeCurrentScreen("GameScreen");
            	}
            	// Se tasto MENU
            	else if (gameOverM.getCursorIndex()==1) {
            		// Salvo i dati della partita persa
            		gamePanel.getSettingScreen().setDataMap(DataManager.getDataOfNickname());
            		// Per aggiornare la leaderboard
                	gamePanel.getMenuScreen().updateLeaderboard(DataManager.getDataList());
                	gamePanel.changeCurrentScreen("MenuScreen");
            	}
            	// Se tasto QUIT
            	else if (gameOverM.getCursorIndex()==2) {
            		DataManager.writeFile();
            		System.exit(0);
            	}
            }
            else if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen")) {
            	// Solo se cursorIndex==1 allora premendo z torno al menu perché lo uso pure per scrivere il nickname
            	if (settingM.getCursorIndex()==1) {
            		gamePanel.changeCurrentScreen("MenuScreen");
            		// Per aggiornare la leaderboard
                	gamePanel.getMenuScreen().updateLeaderboard(DataManager.getDataList());
            	}
            }
            // Se inGame allora spara bolla
            else if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("GameScreen")) {
            	AudioManager.getInstance().playShootBubbleSFX();
        		gameM.getPlayerModel().setAttacking(true);
        	}
        }
        if(code == KeyEvent.VK_SPACE) {  // se preme il tast SPACE (salta)
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("GameScreen")) {
        		AudioManager.getInstance().playJumpSFX();
        		gameM.getPlayerModel().setJump(true);
        	}
        }
        if(code == KeyEvent.VK_ESCAPE) {  // preme il tasto ESCAPE (Pausa)
        	// se il currentScreen attualmente disegnato è quello del menu
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("MenuScreen")) {
        		DataManager.writeFile();
            	System.exit(0);
            }
        	// se invece è il gioco
        	else if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("GameScreen")) {
        		// Pauso la partita
        		GameModel.pauseGame();
        		// Cambio lo schermo al menu
        		gamePanel.changeCurrentScreen("MenuScreen");
        	}
        }

        // KeyEvent for the startMenus
        if (code == KeyEvent.VK_UP) { // viene premuto il tasto UP (sopra)
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("MenuScreen")) {
        		menuM.setCursorIndex(menuM.getCursorIndex()-1);
        	}
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen")) {
        		settingM.setCursorIndex(settingM.getCursorIndex()-1);
        	}
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("GameWonScreen")) {
        		gameWonM.setCursorIndex(gameWonM.getCursorIndex()-1);
        	}
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("GameOverScreen")) {
        		gameOverM.setCursorIndex(gameOverM.getCursorIndex()-1);
        	}

        }
        if (code == KeyEvent.VK_DOWN) { // viene premuto il tasto DOWN (sotto)
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("MenuScreen")) {
        		menuM.setCursorIndex(menuM.getCursorIndex()+1);
        	}
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("SettingScreen")) {
        		settingM.setCursorIndex(settingM.getCursorIndex()+1);
        	}
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("GameWonScreen")) {
        		gameWonM.setCursorIndex(gameWonM.getCursorIndex()+1);
        	}
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("GameOverScreen")) {
        		gameOverM.setCursorIndex(gameOverM.getCursorIndex()+1);
        	}
        }
	}

	/**
	 * Metodo che viene chiamato quando si rilascia un tasto.
	 */
	@Override
	public void keyReleased(KeyEvent e) {
		int code = e.getKeyCode();  // ritorna l'intero KeyCode associato con il tasto cliccato

        if(code == KeyEvent.VK_LEFT){  // se preme il tasto LEFT (freccetta sinistra) (sinistra)
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("GameScreen")) {
        		gameM.getPlayerModel().setLeft(false);
        	}
        }
        if(code == KeyEvent.VK_RIGHT){  // se preme il tasto RIGHT (freccetta destra) (destra)
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("GameScreen")) {
        		gameM.getPlayerModel().setRight(false);
        	}
        }
        if(code == KeyEvent.VK_Z){  // se preme il tast Z (spara)
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("GameScreen")) {
        		gameM.getPlayerModel().setAttacking(false);
        	}
        }
        if(code == KeyEvent.VK_SPACE){  // se preme il tast SPACE (salta)
        	if (gamePanel.getCurrentScreen().getClass().getSimpleName().equals("GameScreen")) {
        		gameM.getPlayerModel().setJump(false);
        	}
        }
	}

	/**
	 * Non usato.
	 */
	@Override
	public void keyTyped(KeyEvent e) {
	}



}

package controller;

import model.GameOverModel;
import model.GameWonModel;
import model.MenuModel;
import model.SettingModel;
import view.AudioManager;
import view.GamePanel;
import view.GameWindow;

/**
 * Questa è la classe che contiene il metodo {@code main}
 */
public class JBubbleBobble {

	public static void main(String[] args) {

		GameWindow window = new GameWindow();
		AudioManager.getInstance().playMainTheme();
		// Creo i vari Model "fissi", nel senso che dovranno essere ricreati una volta iniziato il programma
		MenuModel menuM = new MenuModel();
		GameWonModel gameWonM = new GameWonModel();
		GameOverModel gameOverM = new GameOverModel();
		SettingModel settingM = new SettingModel();

		DataManager dataM = new DataManager(settingM);
		GamePanel panel = new GamePanel(menuM, settingM, gameWonM, gameOverM, window);
		GameControl controller = new GameControl(menuM, settingM, gameWonM, gameOverM, window, panel);
		window.add(panel);
		window.pack();
		panel.requestFocus();
		window.setLocationRelativeTo(null);
		controller.gameThreadStart();


	}
}

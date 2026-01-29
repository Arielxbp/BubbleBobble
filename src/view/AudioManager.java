package view;


import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

/**
 * Questa classe gestisce i suoni del gioco.
 */
public class AudioManager {

	private static AudioManager instance;

	private String[] wavPath = new String[4];

	/**
	 * Metodo implementato per il Design Patter Singleton.
	 * <p> Restituisce un'istanza della classe se esiste.
	 * <p> Se non esiste un'istanza allora la crea e lo restituisce.
	 */
	public static AudioManager getInstance() {
		if (instance == null) {
			instance = new AudioManager();
		}
		return instance;
	}

	/**
	 * Costruttore della classe.
	 */
	private AudioManager() {
		wavPath[0] = "/audio/mainTheme.wav";
		wavPath[1] = "/audio/bubble2.wav";
		wavPath[2] = "/audio/jump4.wav";
		wavPath[3] = "/audio/powerUp10.wav";
	}

	/**
	 * Metodo per riprodurre audio.
	 * @param filename
	 */
	public void play(String filename) {

		try {
			// La riga commentata non funziona dentro un runnable jar quindi l'ho cambiato per tutti i metodi della classe
//			InputStream in = new BufferedInputStream(new FileInputStream(filename));
			InputStream in = getClass().getResourceAsStream(filename);
			AudioInputStream audioIn = AudioSystem.getAudioInputStream(in);
			Clip clip = AudioSystem.getClip();
			clip.open(audioIn);
			clip.start();
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (UnsupportedAudioFileException e1) {
			e1.printStackTrace();
		} catch (LineUnavailableException e1) {
			e1.printStackTrace();
		}
	}

	/**
	 * Metodo per riprodurre il suono di quando si prende un powerUp.
	 */
	public void playPowerUpSFX() {
		try {
			InputStream in = getClass().getResourceAsStream(wavPath[3]);
			AudioInputStream audioIn = AudioSystem.getAudioInputStream(in);
			Clip clip = AudioSystem.getClip();
			clip.open(audioIn);
			clip.start();

		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (UnsupportedAudioFileException e1) {
			e1.printStackTrace();
		} catch (LineUnavailableException e1) {
			e1.printStackTrace();
		}
	}

	/**
	 * Metodo per riprodurre il suono di quando si salta.
	 */
	public void playJumpSFX() {
		try {
			InputStream in = getClass().getResourceAsStream(wavPath[2]);
			AudioInputStream audioIn = AudioSystem.getAudioInputStream(in);
			Clip clip = AudioSystem.getClip();
			clip.open(audioIn);
			clip.start();

		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (UnsupportedAudioFileException e1) {
			e1.printStackTrace();
		} catch (LineUnavailableException e1) {
			e1.printStackTrace();
		}
	}

	/**
	 * Metodo per riprodurre il suono di quando si spara con il giocatore.
	 */
	public void playShootBubbleSFX() {
		try {
			InputStream in = getClass().getResourceAsStream(wavPath[1]);
			AudioInputStream audioIn = AudioSystem.getAudioInputStream(in);
			Clip clip = AudioSystem.getClip();
			clip.open(audioIn);
			clip.start();

		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (UnsupportedAudioFileException e1) {
			e1.printStackTrace();
		} catch (LineUnavailableException e1) {
			e1.printStackTrace();
		}
	}

	/**
	 * Metodo per riprodurre il tema principale del gioco.
	 */
	public void playMainTheme() {
		try {
			InputStream in = getClass().getResourceAsStream(wavPath[0]);
			AudioInputStream audioIn = AudioSystem.getAudioInputStream(in);
			Clip clip = AudioSystem.getClip();
			clip.open(audioIn);
			clip.start();
			clip.loop(Clip.LOOP_CONTINUOUSLY);
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (UnsupportedAudioFileException e1) {
			e1.printStackTrace();
		} catch (LineUnavailableException e1) {
			e1.printStackTrace();
		}
	}
}

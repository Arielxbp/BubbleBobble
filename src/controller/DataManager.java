package controller;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

import model.GameModel;
import model.ScoreSystem;
import model.SettingModel;
import model.TilesC;

/**
 * Questa classe gestisce il salvataggio dei dati dei giocatori.
 */
public class DataManager {

	// Set dei nickname dei giocatori
	/**
	 * Set contenente i nickname dei giocatori letti dal file.
	 */
	private static Set<String> nicknamesSet = new HashSet<>();

	// Lista delle mappe dei player ( ogni mappa contiene i dati di un player singolo)
	/**
	 * List delle Map dei giocatori.
	 * <p> Ogni mappa è record di un giocatore letto dal file.
	 */
	private static Set<Map<String,String>> dataList = new HashSet<>();

	// Nickname del giocatore attuale
	/**
	 * Nickname del giocatore salvato attualmente nel programma.
	 */
	private static String nickname;

	// Index del avatarSprite del giocatore attuale
	/**
	 * Sprite dell'avatarSprite del giocatore salvato attualmente nel programma.
	 */
	private static int avatarSpriteIndex;

	private static SettingModel settingM;

	// getListPlayerNicknames
	// CLicco getData in settings
	// Se non esiste : getNickName mi serve il nickname che viene inserito e poi si fa writeNewPlayer()

	/**
	 * Costruttore della classe.
	 * @param settingM
	 */
	public DataManager(SettingModel settingM) {
		DataManager.settingM = settingM;

		// Per avere la lista dei nickname da displayare nella classifica
		DataManager.getListPlayerNicknames();
	}

	/**
	 * Restituisce il record legato al nickname attualmente presente.
	 * <p> Se il nickname non è presente viene creato un nuovo record per questo nickname.
	 * @return
	 */
	public static Map<String,String> getDataOfNickname() {
		// Se nella lista dei nickname esiste questo nickname restituisco la mappa dei dati a lui appartenente
		if (nicknamesSet.contains(nickname)) {
			for (Map<String,String> map : dataList) {
				if (map.containsValue(nickname)) {

					// Prima di restituire i dati del giocatore precedentemente salvati, cambio nel settingModel anche l'index dell'avatar
					// Se l'avatarIndex attuale è diverso da quello recuperato dal file
					if (avatarSpriteIndex!=Integer.parseInt(map.get("AS"))) {
						// Allora lo aggiorno/cambio nel file
						DataManager.saveSingleDataOfPlayer(nickname, "AS");
						// E lo setto come da disegnare al posto di quello vecchio
						settingM.setAvatarIndex(Integer.parseInt(map.get("AS")));
					}
					return map;
				}
			}
		}
		// Se non esiste questo nickname nella lista dei nickname, allora creo un database per questo nickname
		else {
			writeNewPlayer();
			// Per aggiornare il set dei nicknames
			getListPlayerNicknames();
			System.out.println("DEBUG: Nuovo giocatore confermato.");
			System.out.println("DEBUG: È stato creato un nuovo record per il giocatore: "+nickname+".");
			for (Map<String,String> map : dataList) {
				if (map.containsValue(nickname)) {
					return map;
				}
			}
		}
		// NON DOVREBBE ESSERE POSSIBILE STARE IN QUESTA RIGA
		return new HashMap<>();
	}

	/**
	 * Legge il file e salva solo i nickname letti nel {@code nicknamesSet}.
	 */
	public static void getListPlayerNicknames() {
		// Leggo il file per avere la lista completa dei dati dei giocatori
		readFile();
		// Aggiungo ogni nickname presente nel file in un set locale al programma
		for (Map<String,String> map : dataList) {
			// Per ogni nicknameKey mi prendo il nicknameValue
			String playerNickname = map.get("NN");
			// Lo inserisco nella lista, se è già presente non mi cambia niente dato che un set che non allowa doppioni
			nicknamesSet.add(playerNickname);
		}
	}

	/**
	 * Ricordarsi di avere il nickname e il avatarSpriteIndex aggiornati prima di chiamare questo metodo
	 * Salva su una nuova riga del file i dati iniziali del nuovo giocatore
	 * Chiamato solo quando il nickname inserito non esiste nel set dei nicknames quando si preme getData(button)
	 */

	/**
	 * Salva su una nuova riga del file un nuovo record generato per il giocatore.
	 * <p> Chiamato solo quando il nickname inserito non esiste nel {@code nicknamesSet}.
	 */
	public static void writeNewPlayer() {
		// Init della String con i dati iniziali di un qualsiasi player (tutto a 0)
		String dataOnALine = "";
		// salva ogni valore come chiave (2char) + valore + spazio (es: "Bs120 ")
		dataOnALine += "NN"+nickname+" WG0"+" BS0"+" AS"+avatarSpriteIndex+" PG0"+" LG0"+" ML0";
        try (BufferedWriter w = new BufferedWriter(new FileWriter("res/data/data.txt", true))){
        	w.write(dataOnALine);
        	w.newLine();
        	w.close();
        } catch (IOException e){
            System.out.println("Error with writing new Player data");
            e.printStackTrace();
        }
        readFile();
	}


	/**
	 * Chiamato da getListPlayerNicknames
	 * Chiamato da saveSingleDataOfPlayer
	 */

	/**
	 * Legge il file e inserisce ogni record letto nel {@code dataList} come una {@code HashMap}.
	 */
	public static void readFile() {
		// resetto la lista delle mappe locale al programma per non avere elementi della lista duplicati
		dataList.clear();
		// Init della String contenente la linea attuale di dati di un player
		String line = "";
		// Leggo il file
        try (Scanner scan = new Scanner(new File("res/data/data.txt"))){
        	// Finché esiste una prossima riga
        	while (scan.hasNextLine()) {
        		// Leggo la riga di stringhe
        		line = scan.nextLine();
        		// Se la linea è vuota allora non faccio niente
        		if (line.length()==0) {
        			continue;
        		}
        		// Creo una mappa per questa linea di dati di un player che poi inserisco in dataList
        		Map<String, String> dataMap = new HashMap<>();
        		// Splitto per spazi vuoti
        		String[] data = line.split(" ");
        		// Per ogni dato singolo tipo nickname, partite giocate, ...
                for (String element : data) {
                	// Separo il dato tra chiave e valore
                	// La chiave sono i primi 2 caratteri
                    String key = element.substring(0, 2);
                    // Il valore sono i prossimi caratteri a partire dal beginIndex=2
                    String value = element.substring(2);
                    // Inserisco la coppia chiave valore nella mappa locale che poi inserisco nella lista
                    dataMap.put(key, value);
                }
                // Inserisco la mappa locale nella lista delle mappe dei giocatori
                dataList.add(dataMap);
        	}
        } catch (IOException e){
            System.out.println("Error while reading data");
            e.printStackTrace();
        }
	}

	/**
	 * Salva un singolo dato di un player
	 * @param nicknameValue
	 * @param dataToSaveKey
	 */

	/**
	 * Salva un singolo dato del giocatore attuale.
	 * <p> Ogni giocatore ha multipli dati e per ogni dato verrà chiamato questo metodo.
	 * @param nicknameValue
	 * @param dataToSaveKey
	 */
	public static void saveSingleDataOfPlayer(String nicknameValue, String dataToSaveKey) {
//		// Aggiorno la lista dei dati dei giocatori (nel caso serva)
//		readFile();
		// Cerco se esiste una mappa nella lista con il nickname uguale a quello in input
		for (Map<String,String> map : dataList) {
			// Se esiste una mappa che ha questo nickname dato in input (tipo NN=arielxbp con input arielxbp)
			if (map.containsValue(nicknameValue)) {

				// Condizionali per sapere che tipo di dato è, se è played, se è wongames

				// Se è BestScore
				if (dataToSaveKey.equals("BS")) {
					if(ScoreSystem.getScore() > Integer.parseInt(map.get("BS"))){
						// Allora aggiorno il dato da salvare
						map.put(dataToSaveKey, String.valueOf(ScoreSystem.getScore()));
			        }
				}
				// Se è WonGames
				else if (dataToSaveKey.equals("WG")) {
					if (GameModel.getGameWon()) {
			        	map.put("WG", String.valueOf(Integer.parseInt(map.get("WG"))+1));
			        }
				}
				// Se è LostGames
				else if (dataToSaveKey.equals("LG")) {
					if (GameModel.getGameOver()) {
			        	map.put("LG", String.valueOf(Integer.parseInt(map.get("LG"))+1));
			        }
				}
				// Se è PlayedGames
				else if (dataToSaveKey.equals("PG")) {
					map.put("PG", String.valueOf(Integer.parseInt(map.get("PG"))+1));
				}
				// Se è il avatarSpriteIndex
				else if (dataToSaveKey.equals("AS")) {
					map.put("AS", String.valueOf(avatarSpriteIndex));
				}
				// Se è MaxLevel
				else if (dataToSaveKey.equals("ML")) {
					if (TilesC.getCurrentLevelData().equals(TilesC.getLeveltwodata())) {
						// Se è meglio dell'ultimo livello
						if (Integer.parseInt(map.get("ML")) < 2) {
							  // salva l'ultimo livello
							map.put("ML", Integer.toString(2));
						}
					}
					else if (TilesC.getCurrentLevelData().equals(TilesC.getLevelthreedata())) {
						// Se è meglio dell'ultimo livello
						if (Integer.parseInt(map.get("ML")) < 3) {
							  // salva l'ultimo livello
							map.put("ML", Integer.toString(3));
						}
					}
					else if (TilesC.getCurrentLevelData().equals(TilesC.getLevelfourdata())) {
						// Se è meglio dell'ultimo livello
						if (Integer.parseInt(map.get("ML")) < 4) {
							  // salva l'ultimo livello
							map.put("ML", Integer.toString(4));
						}
					}
					else if (TilesC.getCurrentLevelData().equals(TilesC.getLevelfivedata())) {
						// Se è meglio dell'ultimo livello
						if (Integer.parseInt(map.get("ML")) < 5) {
							  // salva l'ultimo livello
							map.put("ML", Integer.toString(5));
						}
					}
					else if (TilesC.getCurrentLevelData().equals(TilesC.getLevelsixdata())) {
						// Se è meglio dell'ultimo livello
						if (Integer.parseInt(map.get("ML")) < 6) {
							  // salva l'ultimo livello
							map.put("ML", Integer.toString(6));
						}
					}
					else if (TilesC.getCurrentLevelData().equals(TilesC.getLevelsevendata())) {
						// Se è meglio dell'ultimo livello
						if (Integer.parseInt(map.get("ML")) < 7) {
							  // salva l'ultimo livello
							map.put("ML", Integer.toString(7));
						}
					}
					else if (TilesC.getCurrentLevelData().equals(TilesC.getLeveleightdata())) {
						// Se è meglio dell'ultimo livello
						if (Integer.parseInt(map.get("ML")) < 8) {
							  // salva l'ultimo livello
							map.put("ML", Integer.toString(8));
						}
					}
				}
			}
		}
		// Dopo aver aggiornato il dato che si doveva aggiornare MA AGGIORNATO SOLAMENTE NEL PROGRAMMA NON NEL FILE
	}

	/**
	 * Salva TUTTI i giocatori e i loro dati connessi al file, ogni giocatore avrà i suoi dati su una riga
	 */

	/**
	 * Sovrascrive il file con i nuovi record aggiornati.
	 * <p> I record presenti nel file rimangono tali se non sono stati aggiornati giocando.
	 */
	public static void writeFile() {
		// Mi creo un txt temporaneo dove salvare i dati attuali
        File tempFile = new File("res/data/temp.txt");
        // Leggo il txt vero
        try (Scanner scan = new Scanner(new File("res/data/data.txt"));
        	// Scrivo sul txt temporaneo
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
        	// Finché il txt vero ha una prossima riga
            while (scan.hasNextLine()) {
            	// Lo leggo
                String line = scan.nextLine();
                // Se è vuoto skippo
                if (line.isEmpty()) {
                    continue;
                }
                // Splitto per spazi vuoti
        		String[] data = line.split(" ");
        		// Considero solo il nickname del txt vero
                String nicknameInFile = data[0].substring(2);
                // Booleano per controllare se ho trovato questo nickname del txt vero
                boolean found = false;
                // Ora comincio a iterare sui nickname locali presenti nella lista del programma
                for (Map<String, String> mapPlayerData : dataList) {
                	// Mi prendo il nickname locale dalla mappa(record) del giocatore presente nella lista dei record
                    String nicknameLocal = mapPlayerData.get("NN");
                    // Se questo nickname locale è uguale a quello del txt vero
                    if (nicknameLocal.equals(nicknameInFile)) {
                    	// l'ho trovato
                        found = true;
                        // Comincio a creare il nuovo string che sostituirà quello vecchio presente nel txt vero
                        String dataOnALine = "";
                        for (Map.Entry<String, String> entry : mapPlayerData.entrySet()) {
                            dataOnALine += entry.getKey() + entry.getValue() + " ";
                        }
                        // Scrivo questo record convertito in stringa nel txt temporaneo
                        writer.write(dataOnALine);
                        writer.newLine();
                        // Vai alla prossima riga nel txt vero
                        break;
                    }
                }
                // Se il nickname del txt vero non è stato trovato (NON POSSIBILE), allora lo riscrivo e non lo sovrascrivo
                // NON DOVREBBE ESSERE POSSIBILE QUESTA COSA COMUNQUE
                if (!found) {
                	System.out.println("DEBUG: È stato raggiunto il corpo di una condizione non possibile, controllare writeFile()");
                    writer.write(line);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Error processing data");
            e.printStackTrace();
        }
        // Sostituisco il txt originale con quello temporaneo che è aggiornato
        File originalFile = new File("res/data/data.txt");
        if (originalFile.delete() && tempFile.renameTo(originalFile)) {
            System.out.println("DEBUG: Data file aggiornato correttamente.");
        } else {
            System.out.println("DEBUG: Errore durante il cambio dei Data file.");
        }
    }

	/**
	 * Restituisce la lista dei record dei giocatori.
	 * @return
	 */
	public static Set<Map<String,String>> getDataList(){
		return dataList;
	}


	/**
	 * Chiamato quando si cambia il nickname e si preme il tasto enter per richiedere i dati
	 * legati al nickname inserito.
	 * @param nick
	 */
	public static void setNickName(String nick) {
		nickname = nick;
	}

	/**
	 * Chiamato quando si cambia sprite e si preme il tasto enter.
	 * @param index
	 */
	public static void setAvatarSpriteIndex(int index) {
		avatarSpriteIndex = index;
	}

	/**
	 * Restituisce il index del avatarSprite del giocatore attuale.
	 * @return
	 */
	public static int getAvatarSpriteIndex() {
		return avatarSpriteIndex;
	}

	/**
	 * Restituisce il nickname del giocatore attuale.
	 * @return
	 */
	public static String getNickname() {
		return nickname;
	}
}

package model;

/**
 * Questa classe rappresenta il powerUp caramella.
 */
public class Candy extends PowerUp{


	/**
	 * Costruttore della classe.
	 * @param x
	 * @param y
	 * @param identifier
	 */
	public Candy(int x, int y, String identifier) {
		super(x, y);
		this.identifier = identifier;
	}

	/**
	 * Metodo che aggiorna la logica della caramella.
	 * <p> Notifica in seguito i suoi osservatori.
	 */
	@Override
	public void update() {
		// Se è eligibleToDelete, che è vero solo se questo powerUp viene preso dal player, allora lo aggiungo
		// alla lista dei powerUp da cancellare
		// Lo stato eligibleToDelete viene settato nella classe del gameModel, quando viene iterata la lista dei powerUp
		if (isEligibleToDelete()) {
			// Aggiungo 100 punti di default se il player prende un qualsiasi candy
			ScoreSystem.addScore(100);
			powerUpsToDelete.add(this);
		}
		// Prima aggiorno lo stato del powerUp e poi notifico tutti gli osservatori così gli aggiornamenti vengono disegnati subito
		setChanged();
		notifyObservers();
		// Cancello tutte le bolle designate "da cancellare"
		deletePowerUpsToDelete();
	}

	/**
	 * Metodo che applica gli effetti della caramella.
	 */
	@Override
	public void applyEffect() {
		if (this.identifier.equals("PinkCandy")) {
			Bubble.setMaxDistance(Bubble.getOgMaxDistance()*2); // Raddoppio la distanza massima come effetto speciale
			Bubble.startPowerUpTimeEffect(); // Comincio il periodo di tempo dell'effetto speciale
		}
		else if (this.identifier.equals("BlueCandy")) {
			Bubble.setSpeed(Bubble.getOgBubbleSpeed()*3); // Triplico la velocità delle bolle sparate come effetto speciale
			Bubble.startPowerUpTimeEffect(); // Comincio il periodo di tempo dell'effetto speciale
		}
		else if (this.identifier.equals("YellowCandy")) {
			Player.setBurst(true); // Setto lo stato burst a true così per le prossime 10 bubble il tempo di ricarica è 0 invece di 50
		}
	}

	/**
	 * Metodo che restituisce l'identificatore del powerUp.
	 */
	@Override
	public String getIdentifier() {
		return identifier;
	}

}

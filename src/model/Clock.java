package model;

/**
 * Questa classe rappresenta il powerUp orologio.
 */
public class Clock extends PowerUp{

	/**
	 * Costruttore della classe.
	 * @param x
	 * @param y
	 * @param identifier
	 */
	public Clock(int x, int y, String identifier) {
		super(x, y);
		this.identifier = identifier;
	}

	/**
	 * Metodo che aggiorna la logica dell'orologio.
	 * <p> Notifica in seguito i suoi osservatori.
	 */
	@Override
	public void update() {
		// Se è eligibleToDelete, che è vero solo se questo powerUp viene preso dal player, allora lo aggiungo
		// alla lista dei powerUp da cancellare
		// Lo stato eligibleToDelete viene settato nella classe del gameModel, quando viene iterata la lista dei powerUp
		if (isEligibleToDelete()) {
			// Aggiungo 200 punti di default se il player prende questo powerUp
			ScoreSystem.addScore(200);
			powerUpsToDelete.add(this);
		}
		// Prima aggiorno lo stato del powerUp e poi notifico tutti gli osservatori così gli aggiornamenti vengono disegnati subito
		setChanged();
		notifyObservers();
		// Cancello tutte le bolle designate "da cancellare"
		deletePowerUpsToDelete();
	}

	/**
	 * Metodo che restituisce l'identificatore del powerUp.
	 */
	@Override
	public String getIdentifier() {
		return identifier;
	}

	/**
	 * Metodo che applica l'effetto dell'orologio.
	 */
	@Override
	public void applyEffect() {
		Enemy.setFrozen(true);
		Enemy.startPowerUpTimeEffect();
	}

}

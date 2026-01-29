package model;

/**
 * Questa classe rappresenta il powerUp anello.
 */
public class Ring extends PowerUp{

	/**
	 * Costruttore della classe.
	 * @param x
	 * @param y
	 * @param identifier
	 */
	public Ring(int x, int y, String identifier) {
		super(x, y);
		this.identifier = identifier;
	}

	/**
	 * Metodo che aggiorna la logica del powerUp anello.
	 * <p> Notifica in seguito i suoi osservatori.
	 */
	@Override
	public void update() {
		// Se è eligibleToDelete, che è vero solo se questo powerUp viene preso dal player, allora lo aggiungo
		// alla lista dei powerUp da cancellare
		// Lo stato eligibleToDelete viene settato nella classe del gameModel, quando viene iterata la lista dei powerUp
		if (isEligibleToDelete()) {
			// Aggiungo 1000 punti di default se il player prende questo powerUp
			ScoreSystem.addScore(1000);
			powerUpsToDelete.add(this);
		}
		// Prima aggiorno lo stato del powerUp e poi notifico tutti gli osservatori così gli aggiornamenti vengono disegnati subito
		setChanged();
		notifyObservers();
		// Cancello tutte le bolle designate "da cancellare"
		deletePowerUpsToDelete();
	}

	/**
	 * Metodo che restituisce l'identificatore del powerUp anello.
	 */
	@Override
	public String getIdentifier() {
		return identifier;
	}

	/**
	 * Metodo che applica l'effetto speciale di questo powerUp.
	 */
	@Override
	public void applyEffect() {
		if (this.identifier.equals("PinkRing")) {
			Player.setPinkRingEffect(true);
			Player.startPowerUpTimeEffect();
		}
		else if (this.identifier.equals("RedRing")) {
			Bubble.setRedRingEffect(true);
			Bubble.startPowerUpTimeEffect();
		}
		else if (this.identifier.equals("BlueRing")) {
			Player.setBlueRingEffect(true);
			Player.startPowerUpTimeEffect();
		}
	}

}

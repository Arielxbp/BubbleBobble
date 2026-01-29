package model;

/**
 * Questa classe rappresenta il powerUp magicCloak.
 */
public class MagicCloak extends PowerUp{

	/**
	 * Costruttore della classe.
	 * @param x
	 * @param y
	 * @param identifier
	 */
	public MagicCloak(int x, int y, String identifier) {
		super(x, y);
		this.identifier = identifier;
	}

	/**
	 * Metodo che aggiorna la logica del powerUp magicCloak.
	 * <p> Notifica in seguito i suoi osservatori.
	 */
	@Override
	public void update() {
		// Se è eligibleToDelete, che è vero solo se questo powerUp viene preso dal player, allora lo aggiungo
		// alla lista dei powerUp da cancellare
		// Lo stato eligibleToDelete viene settato nella classe del gameModel, quando viene iterata la lista dei powerUp
		if (isEligibleToDelete()) {
			// Aggiungo 5000 punti di default se il player prende questo powerUp
			ScoreSystem.addScore(5000);
			powerUpsToDelete.add(this);
		}
		// Prima aggiorno lo stato del powerUp e poi notifico tutti gli osservatori così gli aggiornamenti vengono disegnati subito
		setChanged();
		notifyObservers();
		// Cancello tutte le bolle designate "da cancellare"
		deletePowerUpsToDelete();
	}

	/**
	 * Metodo che restituisce l'identificatore del powerUp magicCloak.
	 */
	@Override
	public String getIdentifier() {
		return identifier;
	}

	/**
	 * Metodo che applica gli effetti del powerUp magicCloak.
	 */
	@Override
	public void applyEffect() {
		// Riduce il periodo di tempo dello spawn dei powerUp di 5 volte SOLO SE è quello base, non già ridotto
		if (GameModel.getSpawnTime()==GameModel.getOgSpawnTime()) {
			GameModel.setSpawntime(GameModel.getSpawnTime()/5);
			GameModel.startPowerUpTimeEffect();
		}
	}

}

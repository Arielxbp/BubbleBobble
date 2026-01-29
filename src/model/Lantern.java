package model;

/**
 * Questa classe rappresenta il powerUp lanterna.
 */
public class Lantern extends PowerUp {

	/**
	 * Costruttore della classe.
	 * @param x
	 * @param y
	 * @param identifier
	 */
	public Lantern(int x, int y, String identifier) {
		super(x, y);
		this.identifier = identifier;
	}

	/**
	 * Metodo che aggiorna la logica del powerUp.
	 * <p> Notifica in seguito i suoi osservatori.
	 */
	@Override
	public void update() {
		// Se è eligibleToDelete, che è vero solo se questo powerUp viene preso dal player, allora lo aggiungo
		// alla lista dei powerUp da cancellare
		// Lo stato eligibleToDelete viene settato nella classe del gameModel, quando viene iterata la lista dei powerUp
		if (isEligibleToDelete()) {
			// Aggiungo 2000 punti di default se il player prende questo powerUp
			ScoreSystem.addScore(2000);
			powerUpsToDelete.add(this);
		}
		// Prima aggiorno lo stato del powerUp e poi notifico tutti gli osservatori così gli aggiornamenti vengono disegnati subito
		setChanged();
		notifyObservers();
		// Cancello tutte le bolle designate "da cancellare"
		deletePowerUpsToDelete();
	}

	/**
	 * Metodo che restituisce l'identificatore del powerUp lanterna.
	 */
	@Override
	public String getIdentifier() {
		return identifier;
	}

	/**
	 * Metodo che applica gli effetti della lanterna.
	 */
	@Override
	public void applyEffect() {
		if (this.identifier.equals("BlueLantern")) {
			Player.setPinkRingEffect(true);
			Bubble.setRedRingEffect(true);
			Player.setBlueRingEffect(true);
			Bubble.startPowerUpTimeEffect();

		}
		else if (this.identifier.equals("YellowLantern")) {
			Bubble.setMaxDistance(Bubble.getOgMaxDistance()*2); // Effetto speciale del PinkCandy
			Bubble.setSpeed(Bubble.getOgBubbleSpeed()*3); // Effetto speciale del BlueCandy
			Bubble.startPowerUpTimeEffect(); // Comincio il periodo di tempo dell'effetto speciale delle bubble
			Player.setBurst(true); // Effetto speciale del YellowCandy
		}
	}

}

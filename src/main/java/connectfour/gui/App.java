package connectfour.gui;

import connectfour.logic.CfgManager;
import connectfour.model.Configuration;
import connectfour.model.Game;
import connectfour.model.SavedGame;

public class App {

	/* variabili per la gestione del frame */
	private ApplicationWindow window;

	private Game game;

	private CfgManager cfgManager;

	public App() {
		cfgManager = new CfgManager();
		Configuration cfg = cfgManager.loadCfg();

		this.game = new Game(cfg);
		window = new ApplicationWindow(this);

		/*
		 * in rete non viene considerata l'ultima partita giocata; altrimenti viene
		 * caricata - se precedentemente non era stata conclusa
		 */
		if (!game.isNetworkGame()) {
			SavedGame savedGame = cfgManager.loadMoveList();
			game.loadSavedGame(savedGame);
		}
		// networkGame = new NetworkManager(this);

	}

	public void render() {
		window.render();
	}

	public ApplicationWindow getWindow() {
		return window;
	}

	public Game getGame() {
		return game;
	}

}
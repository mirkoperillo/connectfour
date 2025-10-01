package connectfour.gui;

import java.awt.SystemColor;
import java.awt.event.ActionEvent;

import javax.swing.JMenuBar;

public class MenuBar extends JMenuBar {

	private static final long serialVersionUID = 3100829130843054789L;

	private App app;
	private ApplicationWindow window;

	private MenuGame menuGame;
	private MenuSettings menuSettings;
	private MenuMove menuMove;
	private MenuHelp menuHelp;

	public MenuBar(App app) {
		this.app = app;
		this.window = app.getWindow();
	}

	private void init() {
		setBackground(SystemColor.control);
		setFont(new java.awt.Font("Dialog", 0, 11));

		menuGame = new MenuGame(app);
		menuSettings = new MenuSettings(app);
		menuMove = new MenuMove(app);
		menuHelp = new MenuHelp(app);

		add(menuGame);
		add(menuMove);
		add(menuSettings);
		add(menuHelp);
	}

	public void menuMovePlay_actionPerformed(ActionEvent e) {
		window.play();
	}

	public void startNewLocalGame() {
		menuMove.startNewLocalGame();
	}

	public void disableMoveForward() {
		menuMove.disableMoveForward();
	}

	public void disablePlay() {
		menuMove.disablePlay();

	}

	public void disableMoveBack() {
		menuMove.disableMoveBack();
	}

	public void enableMoveForward() {
		menuMove.enableMoveForward();
	}

	public void enablePlay() {
		menuMove.enablePlay();

	}

	public void enableMoveBack() {
		menuMove.enableMoveBack();
	}

	public void setLevelHard() {
		menuSettings.setLevelHard();
	}

	public void setLevelNormal() {
		menuSettings.setLevelNormal();
	}

}

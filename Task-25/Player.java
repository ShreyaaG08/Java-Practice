package polymorphism29_12_2026_player;

import java.util.Scanner;

public class Player {
	private String playerName;
	private String fileName;
	private boolean isPlaying;

	public Player() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Player(String playerName, String fileName, boolean isPlaying) {
		super();
		this.playerName = playerName;
		this.fileName = fileName;
		this.isPlaying = isPlaying;
	}

	public String getPlayerName() {
		return playerName;
	}

	public void setPlayerName(String playerName) {
		this.playerName = playerName;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public boolean isPlaying() {
		return isPlaying;
	}

	public void setPlaying(boolean isPlaying) {
		this.isPlaying = isPlaying;
	}

	public void acceptData(Scanner sc) {
		System.out.println("Enter Player Name:");
		setPlayerName(sc.next());
		System.out.println("Enter File Name:");
		setFileName(sc.next());
		System.out.println("Is Playing (true/false):");
		setPlaying(sc.nextBoolean());

	}

	public void showData() {
		System.out.println("Player Name: " + getPlayerName());
		System.out.println("File Name: " + getFileName());
		System.out.println("Playing Status: " + isPlaying());

	}

}

package polymorphism29_12_2026_player;

import java.util.Scanner;

public class AudioPlayer extends Player {
	private String audioFormat;
	private double duration;
	private int volume;

	public AudioPlayer() {
		super();
		// TODO Auto-generated constructor stub
	}

	public AudioPlayer(String audioFormat, double duration, int volume) {
		super();
		this.audioFormat = audioFormat;
		this.duration = duration;
		this.volume = volume;
	}

	public String getAudioFormat() {
		return audioFormat;
	}

	public void setAudioFormat(String audioFormat) {
		this.audioFormat = audioFormat;
	}

	public double getDuration() {
		return duration;
	}

	public void setDuration(double duration) {
		this.duration = duration;
	}

	public int getVolume() {
		return volume;
	}

	public void setVolume(int volume) {
		this.volume = volume;
	}

	@Override
	public void acceptData(Scanner sc) {
		super.acceptData(sc);
		System.out.println("Enter Audio Format:");
		setAudioFormat(sc.next());
		System.out.println("Enter Duration:");
		setDuration(sc.nextDouble());
		System.out.println("Enter Volume:");
		setVolume(sc.nextInt());

	}

	@Override
	public void showData() {
		super.showData();
		System.out.println("Audio Format: " + getAudioFormat());
		System.out.println("Duration: " + getDuration() + " minutes");
		System.out.println("Volume: " + getVolume() + "%");

	}

}

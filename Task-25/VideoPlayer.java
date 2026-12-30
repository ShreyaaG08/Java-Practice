package polymorphism29_12_2026_player;

import java.util.Scanner;

public class VideoPlayer extends Player {
	private String videoFormat;
	private double duration;
	private String resolution;
	private int brightness;

	public VideoPlayer() {
		super();
		// TODO Auto-generated constructor stub
	}

	public VideoPlayer(String videoFormat, double duration, String resolution, int brightness) {
		super();
		this.videoFormat = videoFormat;
		this.duration = duration;
		this.resolution = resolution;
		this.brightness = brightness;
	}

	public String getVideoFormat() {
		return videoFormat;
	}

	public void setVideoFormat(String videoFormat) {
		this.videoFormat = videoFormat;
	}

	public double getDuration() {
		return duration;
	}

	public void setDuration(double duration) {
		this.duration = duration;
	}

	public String getResolution() {
		return resolution;
	}

	public void setResolution(String resolution) {
		this.resolution = resolution;
	}

	public int getBrightness() {
		return brightness;
	}

	public void setBrightness(int brightness) {
		this.brightness = brightness;
	}

	@Override
	public void acceptData(Scanner sc) {
		super.acceptData(sc);
		System.out.println("Enter Video Format:");
		setVideoFormat(sc.next());
		System.out.println("Enter Duration:");
		setDuration(sc.nextDouble());
		System.out.println("Enter Resolution:");
		setResolution(sc.next());
		System.out.println("Enter Brightness:");
		setBrightness(sc.nextInt());

	}

	@Override
	public void showData() {
		super.showData();
		System.out.println("Video Format: " + getVideoFormat());
		System.out.println("Duration: " + getDuration() + " minutes");
		System.out.println("Resolution: " + getResolution() + " pixels");
		System.out.println("Brightness: " + getBrightness() + "%");
	}
}

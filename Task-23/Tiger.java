package polymorphism29_12_2026__animal;

import java.util.Scanner;

public class Tiger extends Animal {
	private String sound;
	private int speed;
	public Tiger() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Tiger(String sound, int speed) {
		super();
		this.sound = sound;
		this.speed = speed;
	}
	public String getSound() {
		return sound;
	}
	public void setSound(String sound) {
		this.sound = sound;
	}
	public int getSpeed() {
		return speed;
	}
	public void setSpeed(int speed) {
		this.speed = speed;
	}
	public void acceptData(Scanner sc) {
		System.out.println("Enter Tiger Details- ");
		super.acceptData(sc);
		System.out.println("Enter sound- ");
		setSound(sc.next());
		System.out.println("Enter running speed- ");
		setSpeed(sc.nextInt());
	}
	public void showData() {
		System.out.println("Tiger Details- ");
		super.showData();
		System.out.println("Sound- "+getSound());
		System.out.println("Running Speed- "+getSpeed()+" km/hr");
		System.out.println();
		
		
	}

}

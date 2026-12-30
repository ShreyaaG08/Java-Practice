package polymorphism29_12_2026__animal;

import java.util.Scanner;

public class Animal {

	private String type;
	private String dietType;
	private int lifespan;

	public Animal() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Animal(String type, String dietType, int lifespan) {
		super();
		this.type = type;
		this.dietType = dietType;
		this.lifespan = lifespan;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getDietType() {
		return dietType;
	}

	public void setDietType(String dietType) {
		this.dietType = dietType;
	}

	public int getLifespan() {
		return lifespan;
	}

	public void setLifespan(int lifespan) {
		this.lifespan = lifespan;
	}

	public void acceptData(Scanner sc) {
		System.out.println();
		System.out.println("Enter Animal Type(Pet/Wild)- ");
		setType(sc.next());
		System.out.println("Enter Diet Type- ");
		setDietType(sc.next());
		System.out.println("Enter Lifespan- ");
		setLifespan(sc.nextInt());
	}

	public void showData() {
		System.out.println("Animal Type- " + getType());
		System.out.println("Diet Type- " + getDietType());
		System.out.println("Lifespan- " + getLifespan()+" Years");
	}

}

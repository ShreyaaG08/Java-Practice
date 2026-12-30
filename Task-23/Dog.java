package polymorphism29_12_2026__animal;

import java.util.Scanner;

public class Dog extends Animal {

	private String breed;

	public Dog() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Dog(String breed) {
		super();
		this.breed = breed;
	}

	public String getBreed() {
		return breed;
	}

	public void setBreed(String breed) {
		this.breed = breed;
	}

	public void acceptData(Scanner sc) {
		System.out.println("Enter Dog Details- ");
		super.acceptData(sc);
		System.out.println("Enter Breed- ");
		setBreed(sc.next());
	}

	public void showData() {
		System.out.println("Dog Details- ");
		super.showData();
		System.out.println("Breed- " + getBreed());
		System.out.println();
	}

}

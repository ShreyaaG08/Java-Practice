package polymorphism29_12_2026__animal;

import java.util.Scanner;

public class Cow extends Animal {
	private int amountOfMilk;

	public Cow() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Cow(int amountOfMilk) {
		super();
		this.amountOfMilk = amountOfMilk;
	}

	public int getAmountOfMilk() {
		return amountOfMilk;
	}

	public void setAmountOfMilk(int amountOfMilk) {
		this.amountOfMilk = amountOfMilk;
	}
	public void acceptData(Scanner sc) {
		System.out.println("Enter Cow Details- ");
		super.acceptData(sc);
		System.out.println("Enter amount of milk produced(in Lit)- ");
		setAmountOfMilk(sc.nextInt());
	}
	public void showData() {
		System.out.println();
		System.out.println("Cow Details- ");
		super.showData();
		System.out.println("Amount of Milk Produced- "+getAmountOfMilk()+" Liters");
		System.out.println();
	}
	

}

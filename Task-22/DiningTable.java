package polymorphism29_12_2026__table;

import java.util.Scanner;

public class DiningTable extends Table {
	private int numberOfChairs;

	public DiningTable() {
		super();
		// TODO Auto-generated constructor stub
	}

	public DiningTable(int numberOfChairs) {
		super();
		this.numberOfChairs = numberOfChairs;
	}

	public int getNumberOfChairs() {
		return numberOfChairs;
	}

	public void setNumberOfChairs(int numberOfChairs) {
		this.numberOfChairs = numberOfChairs;
	}

	public void acceptData(Scanner sc) {
		System.out.println("Enter Dining Table Data- ");
		super.acceptTable(sc);
		System.out.println("Enter Number of Chairs- ");
		setNumberOfChairs(sc.nextInt());
	}

	public void showData() {
		System.out.println();
		System.out.println("---Dining Table Details---");
		super.showTable();
		System.out.println("Number Of Chairs- " + getNumberOfChairs());
		System.out.println();
	}

}

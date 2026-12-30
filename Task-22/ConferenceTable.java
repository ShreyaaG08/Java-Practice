package polymorphism29_12_2026__table;

import java.util.Scanner;

public class ConferenceTable extends Table {
	private int seatingCapacity;
	private String tableShape;

	public ConferenceTable() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ConferenceTable(int seatingCapacity, String tableShape) {
		super();
		this.seatingCapacity = seatingCapacity;
		this.tableShape = tableShape;
	}

	public int getSeatingCapacity() {
		return seatingCapacity;
	}

	public void setSeatingCapacity(int seatingCapacity) {
		this.seatingCapacity = seatingCapacity;
	}

	public String getTableShape() {
		return tableShape;
	}

	public void setTableShape(String tableShape) {
		this.tableShape = tableShape;
	}

	public void acceptData(Scanner sc) {
		System.out.println("Enter Conference Table Data- ");
		super.acceptTable(sc);
		System.out.println("Enter seating capacity- ");
		setSeatingCapacity(sc.nextInt());
		System.out.println("Enter table shape- ");
		setTableShape(sc.next());
	}

	public void showData() {
		System.out.println();
		System.out.println("---Conference Table Details---");
		super.showTable();
		System.out.println("Seating Capacity- " + getSeatingCapacity());
		System.out.println("Table Shape- " + getTableShape());
		System.out.println();
	}

}

package polymorphism29_12_2026__table;

import java.util.Scanner;

public class StudyTable extends Table {
	private String color;
	boolean isFoldable;

	public StudyTable() {
		super();
		// TODO Auto-generated constructor stub
	}

	public StudyTable(String color, boolean isFoldable) {
		super();
		this.color = color;
		this.isFoldable = isFoldable;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public boolean isFoldable() {
		return isFoldable;
	}

	public void setFoldable(boolean isFoldable) {
		this.isFoldable = isFoldable;
	}

	public void acceptData(Scanner sc) {
		System.out.println("Enter Study Table Data- ");
		super.acceptTable(sc);
		System.out.println("Enter Color- ");
		setColor(sc.next());
		System.out.println("Is Foldable or not- ");
		setFoldable(sc.nextBoolean());
	}

	public void showData() {
		System.out.println();
		System.out.println("---Study Table Details---");
		super.showTable();
		System.out.println("Color- " + getColor());
		System.out.println("Foldable- " + isFoldable());
		System.out.println();
	}

}

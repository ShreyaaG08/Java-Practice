package polymorphism29_12_2026__table;

import java.util.Scanner;

public class OfficeTable extends Table {
	private int numberOfDrawers;
	boolean hasKeyboardTray;

	public OfficeTable() {
		super();
		// TODO Auto-generated constructor stub
	}

	public OfficeTable(int numberOfDrawers, boolean hasKeyboardTray) {
		super();
		this.numberOfDrawers = numberOfDrawers;
		this.hasKeyboardTray = hasKeyboardTray;
	}

	public int getNumberOfDrawers() {
		return numberOfDrawers;
	}

	public void setNumberOfDrawers(int numberOfDrawers) {
		this.numberOfDrawers = numberOfDrawers;
	}

	public boolean isHasKeyboardTray() {
		return hasKeyboardTray;
	}

	public void setHasKeyboardTray(boolean hasKeyboardTray) {
		this.hasKeyboardTray = hasKeyboardTray;
	}

	public void acceptData(Scanner sc) {
		System.out.println("Enter Office Table Data- ");
		super.acceptTable(sc);
		System.out.println("Enter number of drawers:- ");
		setNumberOfDrawers(sc.nextInt());
		System.out.println("Has Keyboard Tray or not:- ");
		setHasKeyboardTray(sc.nextBoolean());
	}

	public void showData() {
		System.out.println();
		System.out.println("Office Table Details:- ");
		super.showTable();
		System.out.println("Number of Drawers:- " + getNumberOfDrawers());
		System.out.println("Has Keyboard Tray:- " + isHasKeyboardTray());
		System.out.println();
	}
}

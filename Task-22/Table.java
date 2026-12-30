package polymorphism29_12_2026__table;

import java.util.Scanner;

public class Table {

	private String material;
	private double price;

	public Table() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Table(String material, double price) {
		super();
		this.material = material;
		this.price = price;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public void acceptTable(Scanner sc) {
		System.out.println("Enter Material- ");
		setMaterial(sc.next());
		System.out.println("Enter Price- ");
		setPrice(sc.nextDouble());
	}

	public void showTable() {
		System.out.println();
		System.out.println("Material- " + getMaterial());
		System.err.println("Price- " + getPrice());
	}

}

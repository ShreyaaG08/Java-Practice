package inheritance21_12_2026;

import java.util.Scanner;

public class Vehicle {

	Scanner sc = new Scanner(System.in);
	private String brand;
	private double price;
	private String model;

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public Vehicle(String brand, double price, String model) {
		super();
		this.brand = brand;
		this.price = price;
		this.model = model;
	}

	public Vehicle() {
		super();
		// TODO Auto-generated constructor stub
	}

	public void acceptVehicleData() {
		System.out.println("Enter Brand Name- ");
		setBrand(sc.next());
		System.out.println("Enter Model- ");
		setModel(sc.next());
		System.out.println("Enter Price- ");
		setPrice(sc.nextDouble());
	}

	public void displayVehicleData() {
		System.out.println("Vehicle Brand- " + getBrand());
		System.out.println("Vehicle Model- " + getModel());
		System.out.println("Vehicle Price- " + getPrice());
	}
}

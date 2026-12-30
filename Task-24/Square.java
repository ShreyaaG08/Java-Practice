package polymorphism29_12_2026_geoshape;

import java.util.Scanner;

public class Square extends GeoShape {

	private double side;

	public Square() {
		super();
	}

	public Square(String shapeName, String color, double side) {
		super(shapeName, color);
		this.side = side;
	}

	public double getSide() {
		return side;
	}

	public void setSide(double side) {
		this.side = side;
	}

	@Override
	public void accept(Scanner sc) {

		super.accept(sc);

		System.out.println("Enter Side:");
		side = sc.nextDouble();
	}

	@Override
	public void display() {

		super.display();

		System.out.println("Side: " + side);
		System.out.println("Area: " + (side * side));
		System.out.println("Perimeter: " + (4 * side));
	}
}
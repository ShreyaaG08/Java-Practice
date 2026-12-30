package polymorphism29_12_2026_geoshape;

import java.util.Scanner;

public class Rectangle extends GeoShape {

	private double length;
	private double width;

	public Rectangle() {
		super();
	}

	public Rectangle(String shapeName, String color, double length, double width) {
		super(shapeName, color);
		this.length = length;
		this.width = width;
	}

	public double getLength() {
		return length;
	}

	public void setLength(double length) {
		this.length = length;
	}

	public double getWidth() {
		return width;
	}

	public void setWidth(double width) {
		this.width = width;
	}

	@Override
	public void accept(Scanner sc) {
		super.accept(sc);
		System.out.println("Enter Length:");
		length = sc.nextDouble();
		System.out.println("Enter Width:");
		width = sc.nextDouble();
	}

	@Override
	public void display() {
		super.display();
		System.out.println("Length: " + length);
		System.out.println("Width: " + width);
		System.out.println("Area: " + (length * width));
		System.out.println("Perimeter: " + (2 * (length + width)));
	}
}
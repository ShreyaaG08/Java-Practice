package polymorphism29_12_2026_geoshape;

import java.util.Scanner;

public class Circle extends GeoShape {

	private double radius;

	public Circle() {
		super();
	}

	public Circle(String shapeName, String color, double radius) {
		super(shapeName, color);
		this.radius = radius;
	}

	public double getRadius() {
		return radius;
	}

	public void setRadius(double radius) {
		this.radius = radius;
	}

	@Override
	public void accept(Scanner sc) {

		super.accept(sc);

		System.out.println("Enter Radius:");
		radius = sc.nextDouble();
	}

	@Override
	public void display() {

		super.display();

		System.out.println("Radius: " + radius);
		System.out.println("Area: " + (Math.PI * radius * radius));
		System.out.println("Circumference: " + (2 * Math.PI * radius));
	}
}
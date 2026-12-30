package polymorphism29_12_2026_geoshape;

import java.util.Scanner;

public class Triangle extends GeoShape {

	private double side1;
	private double side2;
	private double side3;
	private double base;
	private double height;

	public Triangle() {
		super();
	}

	public Triangle(String shapeName, String color, double side1, double side2, double side3, double base,
			double height) {

		super(shapeName, color);

		this.side1 = side1;
		this.side2 = side2;
		this.side3 = side3;
		this.base = base;
		this.height = height;
	}

	public double getSide1() {
		return side1;
	}

	public void setSide1(double side1) {
		this.side1 = side1;
	}

	public double getSide2() {
		return side2;
	}

	public void setSide2(double side2) {
		this.side2 = side2;
	}

	public double getSide3() {
		return side3;
	}

	public void setSide3(double side3) {
		this.side3 = side3;
	}

	public double getBase() {
		return base;
	}

	public void setBase(double base) {
		this.base = base;
	}

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}

	@Override
	public void accept(Scanner sc) {
		super.accept(sc);
		System.out.println("Enter Side 1:");
		side1 = sc.nextDouble();
		System.out.println("Enter Side 2:");
		side2 = sc.nextDouble();
		System.out.println("Enter Side 3:");
		side3 = sc.nextDouble();
		System.out.println("Enter Base:");
		base = sc.nextDouble();
		System.out.println("Enter Height:");
		height = sc.nextDouble();
	}

	@Override
	public void display() {
		super.display();
		System.out.println("Side 1: " + side1);
		System.out.println("Side 2: " + side2);
		System.out.println("Side 3: " + side3);
		System.out.println("Base: " + base);
		System.out.println("Height: " + height);
		System.out.println("Area: " + (0.5 * base * height));
		System.out.println("Perimeter: " + (side1 + side2 + side3));
	}
}
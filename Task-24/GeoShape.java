package polymorphism29_12_2026_geoshape;

import java.util.Scanner;

public class GeoShape {

	private String shapeName;
	private String color;

	public GeoShape() {
		super();
	}

	public GeoShape(String shapeName, String color) {
		super();
		this.shapeName = shapeName;
		this.color = color;
	}

	public String getShapeName() {
		return shapeName;
	}

	public void setShapeName(String shapeName) {
		this.shapeName = shapeName;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public void accept(Scanner sc) {
		System.out.println("Enter Shape Name:");
		shapeName = sc.next();
		System.out.println("Enter Color:");
		color = sc.next();
	}

	public void display() {
		System.out.println("Shape Name: " + shapeName);
		System.out.println("Color: " + color);
	}
}
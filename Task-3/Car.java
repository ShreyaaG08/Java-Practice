package constructor08_11_2026;

import java.util.Scanner;

public class Car {
	private int milage;
	private String model;
	private double price;
	private String color;
	
	public Car() {
		acceptCarData();
		displaycarData();
	}
	
	public Car(String model,int milage,String color,double price) {
		setModel(model);
		setMilage(milage);
		setColor(color);
		setPrice(price);
		displaycarData();
	}
	
	public void setModel(String m) {
		model=m;
	}
	public String getModel() {
		return model;
	}
	public void setMilage(int mi) {
		milage=mi;
	}
	public int getMilage() {
		return milage;
	}
	public void setPrice(double p) {
		price=p;
	}
	public double getPrice() {
		return price;
	}
	public void setColor(String c) {
		color=c;
	}
	public String getColor() {
		return color;
	}
	
	public void acceptCarData() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter car model- ");
		setModel(sc.next());
		System.out.println("Enter milage- ");
		setMilage(sc.nextInt());
		System.out.println("Enter color- ");
		setColor(sc.next());
		System.out.println("Enter price- ");
		setPrice(sc.nextDouble());
	}
	
	public void displaycarData() {
		System.out.println("Car Model- "+getModel());
		System.out.println("Car Milage- "+getMilage());
		System.out.println("Car Color- "+getColor());
		System.out.println("Car Price- "+getPrice());
	}
	

}

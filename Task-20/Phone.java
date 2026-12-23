package inheritance22_12_2026;

import java.util.Scanner;

public class Phone {

	public static Scanner sc = new Scanner(System.in);
	private String modelName;
	private int seriesNumber;

	public Phone() {
		super();
	}

	public Phone(String modelName, int seriesNumber) {
		super();
		this.modelName = modelName;
		this.seriesNumber = seriesNumber;
	}

	public String getModelName() {
		return modelName;
	}

	public void setModelName(String modelName) {
		this.modelName = modelName;
	}

	public int getSeriesNumber() {
		return seriesNumber;
	}

	public void setSeriesNumber(int seriesNumber) {
		this.seriesNumber = seriesNumber;
	}

	public void accept() {

		System.out.print("Enter Model Name: ");
		setModelName(sc.next());
		System.out.print("Enter Series Number: ");
		setSeriesNumber(sc.nextInt());
	}

	public void display() {
		System.out.println("Model Name: " + getModelName());
		System.out.println("Series Number: " + getSeriesNumber());
	}

}

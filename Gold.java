package inheritance18_12_2026;

import java.util.Scanner;

public class Gold extends Metal {

	private static Scanner sc = new Scanner(System.in);
	private int karat;
	private double pricePerGram;

	public Gold() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Gold(String name, double atomicWeight, int karat, double pricePerGram) {
		super(name, atomicWeight);
		this.karat = karat;
		this.pricePerGram = pricePerGram;
	}

	public int getKarat() {
		return karat;
	}

	public void setKarat(int karat) {
		this.karat = karat;
	}

	public double getPricePerGram() {
		return pricePerGram;
	}

	public void setPricePerGram(double pricePerGram) {
		this.pricePerGram = pricePerGram;
	}

	public void acceptGoldData() {
		acceptData();
		System.out.print("Enter Purity (in Karats): ");
		setKarat(sc.nextInt());
		System.out.print("Enter Price per Gram: ");
		setPricePerGram(sc.nextDouble());
		sc.nextLine();
	}

	public void showGoldData() {
		showData();
		System.out.println("Purity: " + getKarat() + "K");
		System.out.println("Price per Gram: Rs." + getPricePerGram());
	}

}

package inheritance18_12_2026;

import java.util.Scanner;

public class Metal {

	private static Scanner sc = new Scanner(System.in);
	private String name;
	private double atomicWeight;

	public Metal() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Metal(String name, double atomicWeight) {
		this.name = name;
		this.atomicWeight = atomicWeight;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getAtomicWeight() {
		return atomicWeight;
	}

	public void setAtomicWeight(double atomicWeight) {
		this.atomicWeight = atomicWeight;
	}

	public void acceptData() {
		System.out.print("Enter Metal Name: ");
		setName(sc.next());
		System.out.print("Enter Atomic Weight: ");
		setAtomicWeight(sc.nextDouble());
		sc.nextLine();
	}

	public void showData() {
		System.out.println("Metal Name: " + getName());
		System.out.println("Atomic Weight: " + getAtomicWeight());
	}

}

package constructor09_12_2026;

import java.util.Scanner;

public class Account {
	private long accountNumber;
	private double balance;
    
	private static Scanner sc = new Scanner(System.in);
	
	public Account() {
		acceptData();
		validateData();
		// displayData();
	}

	public Account(long accountNumber, double balance) {
		setNumber(accountNumber);
		setBalance(balance);
		validateData();
		// displayData();
	}

	public void setNumber(long n) {
		accountNumber = n;
	}

	public long getNumber() {
		return accountNumber;
	}

	public void setBalance(double b) {
		balance = b;
	}

	public double getBalance() {
		return balance;
	}

	public void acceptData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter accout number- ");
		setNumber(sc.nextInt());
		System.out.println("Enter balance- ");
		setBalance(sc.nextDouble());
	}

	public void displayData() {
		System.out.println("Account Number- " + getNumber());
		System.out.println("Account Balance- " + getBalance());
	}

	public void validateData() {
		if (getNumber() <= 0 || getBalance() <= 0) {
			System.out.println("Enter Valid Data!!!");
		} else {
			displayData();
		}
	}

}

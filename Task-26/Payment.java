package polymorphism29_12_2026_payment;

import java.util.Scanner;

public class Payment {
	private int transactionId;
	private double amount;
	private String paymentStatus;

	public Payment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Payment(int transactionId, double amount, String paymentStatus) {
		super();
		this.transactionId = transactionId;
		this.amount = amount;
		this.paymentStatus = paymentStatus;
	}

	public int getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public void acceptData(Scanner sc) {
		System.out.println("Enter Transaction ID:");
		setTransactionId(sc.nextInt());
		System.out.println("Enter Amount:");
		setAmount(sc.nextDouble());
		sc.nextLine();
		System.out.println("Enter Payment Status:");
		setPaymentStatus(sc.nextLine());

	}

	public void showData() {
		System.out.println("Transaction ID: " + getTransactionId());
		System.out.println("Amount: ₹" + getAmount());
		System.out.println("Payment Status: " + getPaymentStatus());
	}

}

package polymorphism29_12_2026_payment;

import java.util.Scanner;

public class DebitCard extends Payment {
	private String cardHolderName;
	private String bankName;
	private String cardType;

	public DebitCard() {
		super();
		// TODO Auto-generated constructor stub
	}

	public DebitCard(String cardHolderName, String bankName, String cardType) {
		super();
		this.cardHolderName = cardHolderName;
		this.bankName = bankName;
		this.cardType = cardType;
	}

	public String getCardHolderName() {
		return cardHolderName;
	}

	public void setCardHolderName(String cardHolderName) {
		this.cardHolderName = cardHolderName;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getCardType() {
		return cardType;
	}

	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

	@Override
	public void acceptData(Scanner sc) {
		System.out.println("Enter Debit Card Details-");
		super.acceptData(sc);
		System.out.println("Enter Card Holder Name:");
		setCardHolderName(sc.nextLine());
		System.out.println("Enter Bank Name:");
		setBankName(sc.nextLine());
		System.out.println("Enter Card Type (Visa/Mastercard/RuPay):");
		setCardType(sc.nextLine());

	}

	@Override
	public void showData() {
        System.out.println("Debit Card Details-");
		super.showData();
		System.out.println("Card Holder Name: " + getCardHolderName());
		System.out.println("Bank Name: " + getBankName());
		System.out.println("Card Type: " + getCardType());

	}

}

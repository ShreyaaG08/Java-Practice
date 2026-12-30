package polymorphism29_12_2026_payment;

import java.util.Scanner;

public class NetBankingPayment extends Payment {
	private String accountHolderName;
	private String bankName;
	private String accountType;
	private String referenceNumber;

	public NetBankingPayment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public NetBankingPayment(String accountHolderName, String bankName, String accountType, String referenceNumber) {
		super();
		this.accountHolderName = accountHolderName;
		this.bankName = bankName;
		this.accountType = accountType;
		this.referenceNumber = referenceNumber;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getReferenceNumber() {
		return referenceNumber;
	}

	public void setReferenceNumber(String referenceNumber) {
		this.referenceNumber = referenceNumber;
	}

	@Override
	public void acceptData(Scanner sc) {
		System.out.println("Enter NetBanking Details-");
		super.acceptData(sc);
		System.out.println("Enter Account Holder Name:");
		setAccountHolderName(sc.nextLine());
		System.out.println("Enter Bank Name:");
		setBankName(sc.nextLine());
		System.out.println("Enter Account Type (Savings/Current):");
		setAccountType(sc.nextLine());
		System.out.println("Enter Reference Number:");
		setReferenceNumber(sc.nextLine());

	}

	@Override
	public void showData() {
		System.out.println("NetBankingDetails- ");
		super.showData();
		System.out.println("Account Holder Name: " + getAccountHolderName());
		System.out.println("Bank Name: " + getBankName());
		System.out.println("Account Type: " + getAccountType());
		System.out.println("Reference Number: " + getReferenceNumber());

	}

}

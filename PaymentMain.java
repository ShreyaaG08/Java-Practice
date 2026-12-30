package polymorphism29_12_2026_payment;

import java.util.Scanner;

public class PaymentMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// debitcard
		DebitCard dc = new DebitCard();
		dc.acceptData(sc);
		System.out.println();
		dc.showData();
		// netbanking
		NetBankingPayment nbp = new NetBankingPayment();
		System.out.println();
		nbp.acceptData(sc);
		System.out.println();
		nbp.showData();

		sc.close();
	}
}

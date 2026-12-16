package array14_12_2026;

import java.util.Scanner;

public class ReverseElement {
	private static Scanner sc = new Scanner(System.in);

	public void acceptData(int y[]) {
		System.out.println("Enter array elements:");
		for (int i = 0; i < y.length; i++) {
			y[i] = sc.nextInt();
		}
	}

	public void showData(int y[]) {
		for (int i = 0; i < y.length; i++) {
			System.out.print(y[i] + " ");
		}
		System.out.println();
	}

	public void reverseArray(int y[]) {
		int temp;
		for (int i = 0; i < y.length / 2; i++) {
			temp = y[i];
			y[i] = y[y.length - 1 - i];
			y[y.length - 1 - i] = temp;

		}
	}

	public static void main(String[] args) {
		  int y[] = new int[8];

		  ReverseElement ra = new ReverseElement();

	        ra.acceptData(y);

	        System.out.println("Original Array:");
	        ra.showData(y);

	        ra.reverseArray(y);

	        System.out.println("Reversed Array:");
	        ra.showData(y);


	}

}

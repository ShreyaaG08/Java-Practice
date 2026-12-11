package array10_12_2026;

import java.util.Scanner;

public class SumOfElements {

	private static Scanner sc = new Scanner(System.in);

	public void acceptElement(int[] a) {
		System.out.println("Enter array elements- ");
		for (int k = 0; k < a.length; k++) {
			a[k] = sc.nextInt();
		}
	}

	public void sumOfElements(int[] b) {
		int sum = 0;
		for (int k = 0; k < b.length; k++) {
			sum = sum + b[k];
		}
		System.out.println("Sum of array elements is " + sum);
	}

}

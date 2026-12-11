package array10_12_2026;

import java.util.Scanner;

public class Divisible {

	private static Scanner sc = new Scanner(System.in);

	public void acceptElements(int[] a) {
		System.out.println("Enter elements of array- ");
		for (int k = 0; k < a.length; k++) {
			int num = sc.nextInt();
			if (num % 3 == 0 && num % 5 == 0) {
				a[k] = num;
			} else {
				System.out.println("Enter number divisible by 3 and 5!");
			}
		}
	}

	public void displayElements(int[] b) {
		System.out.println("The elements of array - ");
		for (int k = 0; k < b.length; k++) {
			System.out.print(b[k] + " ");
		}
	}

}

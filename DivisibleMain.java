package array10_12_2026;

import java.util.Scanner;

public class DivisibleMain {
	private static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		Divisible d = new Divisible();
		int n;
		System.out.println("Enter size of array- ");
		n = sc.nextInt();
		int arr[] = new int[n];
		d.acceptElements(arr);
		d.displayElements(arr);
	}

}

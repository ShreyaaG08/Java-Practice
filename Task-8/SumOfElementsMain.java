package array10_12_2026;

import java.util.Scanner;

public class SumOfElementsMain {

	private static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		SumOfElements e = new SumOfElements();
		int n;
		System.out.println("Enter size of array- ");
		n = sc.nextInt();
		int arr[] = new int[n];
		e.acceptElement(arr);
		int sum=e.sumOfElements(arr);
		System.out.println("Sum of array elements- "+sum);
	}

}

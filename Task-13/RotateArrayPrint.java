package array14_12_2026;

import java.util.Scanner;

public class RotateArrayPrint {

    int arr[];
    int position;
    int result[];

    private static Scanner sc = new Scanner(System.in);

    
    public void accept() {

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
    }

    
    public void RotateArray() {
      	System.out.println();
        System.out.print("Enter position to start printing from: ");
        position = sc.nextInt();

        if (position < 1 || position > arr.length) {
            System.out.println("Invalid position!");
            return;
        }

        result = new int[arr.length];
        int startIndex = position - 1;
        for (int i = 0; i < arr.length; i++) {
            result[i] = arr[(startIndex + i) % arr.length];
        }
    }

    public void display() {

        System.out.println("Original Array:");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        if (result != null) {
            System.out.println("\nArray from given position:");
            for (int i = 0; i < result.length; i++) {
                System.out.print(result[i] + " ");
            }
        }
    }
}


package array14_12_2026;

import java.util.Scanner;

public class NetflixMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("----- NETFLIX CUSTOMER MANAGEMENT -----");
            System.out.println("1. Add Customer");
            System.out.println("2. Search Customer");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("5. Show All Customers");
            System.out.println("6. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();

            switch(choice) {

            case 1:
                Netflix.addNetflix();
                break;

            case 2:
                Netflix.searchNetflix();
                break;

            case 3:
                Netflix.updateNetflix();
                break;

            case 4:
                Netflix.deleteNetflix();
                break;

            case 5:
                Netflix.showData();
                break;

            case 6:
                System.out.println("Thank you!");
                break;

            default:
                System.out.println("Invalid choice!");
            }

        } while(choice != 6);

        sc.close();
    }
}

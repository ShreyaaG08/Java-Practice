package array14_12_2026;

import java.util.Scanner;

public class Netflix {
	
	private int userID;
	private String userName;
	private String userPlan;
	private double planPrice;
	private String email;

	private static Netflix[] net = new Netflix[10];

	private static Scanner sc = new Scanner(System.in);

	private static int index = 0;

	public static void addNetflix(Netflix netflix) {
		net[index++] = netflix;
	}

	public Netflix() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Netflix(int userID, String userName, String userPlan, double planPrice, String email) {
		super();
		this.userID = userID;
		this.userName = userName;
		this.userPlan = userPlan;
		this.planPrice = planPrice;
		this.email = email;
	}

	public int getUserID() {
		return userID;
	}

	public void setUserID(int userID) {
		this.userID = userID;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserPlan() {
		return userPlan;
	}

	public void setUserPlan(String userPlan) {
		this.userPlan = userPlan;
	}

	public double getPlanPrice() {
		return planPrice;
	}

	public void setPlanPrice(double planPrice) {
		this.planPrice = planPrice;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void acceptData() {
		System.out.print("Enter User ID: ");
		setUserID(sc.nextInt());
		sc.nextLine();
		System.out.print("Enter User Name: ");
		setUserName(sc.nextLine());
		System.out.print("Enter Email: ");
		setEmail(sc.nextLine());
		System.out.print("Enter User Plan (Basic / Standard / Premium): ");
		setUserPlan(sc.nextLine());
		System.out.print("Enter Plan Price(299/599/999): ");
		setPlanPrice(sc.nextDouble());
		sc.nextLine();
	}

	public void displayData() {
		System.out.println("--- Netflix User Details ---");
		System.out.println("User ID    : " + getUserID());
		System.out.println("User Name  : " + getUserName());
		System.out.println("Email      : " + getEmail());
		System.out.println("User Plan  : " + getUserPlan());
		System.out.println("Plan Price : " + getPlanPrice());
		System.out.println("----------------------------");
	}

	public static void enterData() {
		for (int k = 0; k < net.length; k++) {
			net[k] = new Netflix();
			net[k].acceptData();
		}
	}

	public static void showData() {
	    for(int k = 0; k < net.length; k++) {
	        if(net[k] != null) {
	            net[k].displayData();
	        }
	    }
	}

	public static void sortPlan() {
	    for(int k = 0; k < net.length; k++) {
	        for(int j = k+1; j < net.length; j++) {
	            if(net[k] != null && net[j] != null) {
	                if(net[k].planPrice > net[j].planPrice) {
	                    Netflix netflix = net[k];
	                    net[k] = net[j];
	                    net[j] = netflix;
	                }
	            }
	        }
	    }
	}

	public static void addNetflix() {
		Netflix netflix = new Netflix();
		netflix.acceptData();
		for (int k = 0; k < net.length; k++) {
			if (net[k] == null) {
				net[k] = netflix;
				System.out.println("Customer added successfully!");
				return;
			}
		}
		System.out.println("Customer list is full!");
	}

	public static void searchNetflix() {
		System.out.println("Enter User ID to search:");
		int id = sc.nextInt();
		boolean found = false;
		for (int k = 0; k < net.length; k++) {
			if (net[k] != null && net[k].getUserID() == id) {
				net[k].displayData();
				found = true;
				break;
			}
		}
		if (found == false) {
			System.out.println("Customer not found!");
		}
	}

	public static void updateNetflix() {
		System.out.println("Enter User ID to update:");
		int id = sc.nextInt();
		sc.nextLine();
		boolean found = false;
		for (int k = 0; k < net.length; k++) {
			if (net[k] != null && net[k].getUserID() == id) {
				System.out.println("Enter New User Name:");
				net[k].setUserName(sc.nextLine());
				System.out.println("Enter New Email:");
				net[k].setEmail(sc.nextLine());
				System.out.println("Enter New User Plan:");
				net[k].setUserPlan(sc.nextLine());
				System.out.println("Enter New Plan Price:");
				net[k].setPlanPrice(sc.nextDouble());
				System.out.println("Customer updated successfully!");
				found = true;
				break;
			}
		}
		if (found == false) {
			System.out.println("Customer not found!");
		}
	}
	public static void deleteNetflix() {
	    System.out.println("Enter User ID to delete:");
	    int id = sc.nextInt();
	    boolean found = false;
	    for(int k = 0; k < net.length; k++) {
	        if(net[k] != null && net[k].getUserID() == id) {
	            for(int j = k; j < net.length-1; j++) {
	                net[j] = net[j+1];
	            }
	            net[net.length-1] = null;
	            System.out.println("Customer deleted successfully!");
	            found = true;
	            break;
	        }
	    }
	    if(found == false) {
	        System.out.println("Customer not found!");
	    }
	}

}

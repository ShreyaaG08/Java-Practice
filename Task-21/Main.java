package polymorphism29_12_2026__person;

import java.util.Scanner;

public class Main {
	 public static void main(String[] args) {
		 Scanner sc =new Scanner(System.in);
		 Employee emp=new Employee();
		 emp.acceptData(sc);
		 emp.showData();
		 sc.close();
		
	}

}

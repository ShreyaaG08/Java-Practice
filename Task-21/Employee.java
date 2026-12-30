package polymorphism29_12_2026__person;

import java.util.Scanner;

public class Employee extends Person {
	private int id;
	private String department;
	private String emailId;

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee(String name, int age, long phone, int id, String department, String emailId) {
		super(name, age, phone);
		this.id = id;
		this.department = department;
		this.emailId = emailId;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	@Override
	public void acceptData(Scanner sc) {
		super.acceptData(sc);
		System.out.println("Enter Employee ID:- ");
		setId(sc.nextInt());
		System.out.println("Enter Department:- ");
		setDepartment(sc.next());
		System.out.println("Enter Email ID:- ");
		setEmailId(sc.next());
	}

	@Override
	public void showData() {
		System.out.println("---Employee Details---");
		super.showData();
		System.out.println("Employee ID:- " + getId());
		System.out.println("Department:- " + getDepartment());
		System.out.println("Email ID:- " + getEmailId());
	}

}

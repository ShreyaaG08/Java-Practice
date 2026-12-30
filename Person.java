package polymorphism29_12_2026__person;

import java.util.Scanner;

public class Person {

	private String name;
	private int age;
	private long phone;

	public Person() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Person(String name, int age, long phone) {
		super();
		this.name = name;
		this.age = age;
		this.phone = phone;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public long getPhone() {
		return phone;
	}

	public void setPhone(long phone) {
		this.phone = phone;
	}

	public void acceptData(Scanner sc) {
		System.out.println("Enter Name:- ");
		setName(sc.next());
		System.out.println("Enter Age:- ");
		setAge(sc.nextInt());
		System.out.println("Enter Phone Number:- ");
		setPhone(sc.nextLong());
	}

	public void showData() {
		System.out.println("Name:- " + getName());
		System.out.println("Age:- " + getAge());
		System.out.println("Phone:- " + getPhone());
	}

}

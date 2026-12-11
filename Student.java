package array10_12_2026;

import java.util.Scanner;

public class Student {
	private static Scanner sc = new Scanner(System.in);

	private int id;
	private String name;
	private int age;
	private int marks;
	
	public Student() {
		acceptStudentData();
		displayStudentData();
	}
	
	public Student(int id,String name,int age,int marks) {
		setId(id);
		setName(name);
		setAge(age);
		setMarks(marks);
		displayStudentData();
	}
	
	public void setId(int i) {
		id=i;
	}
	public int getId() {
		return id;
	}
	public  void setName(String n) {
		name=n;
	}
	public String getName() {
		return name;
	}
	public void setAge(int a) {
		age=a;
	}
	public int getAge() {
		return age;
	}
	public void setMarks(int m) {
		marks=m;
	}
	public int getMarks() {
		return marks;
	}
	
	public void acceptStudentData() {
		System.out.println("Enter Student ID- ");
		setId(sc.nextInt());
		System.out.println("Enter Student Name- ");
		setName(sc.next());
		System.out.println("Enter Student Age- ");
		setAge(sc.nextInt());
		System.out.println("Enter Student Marks- ");
		setMarks(sc.nextInt());
	}
	
	public void displayStudentData() {
		System.out.println("-----Student Data-----");
		System.out.println("Student Name- "+getName());
		System.out.println("Student ID- "+getId());
		System.out.println("Student Age- "+getAge());
		System.out.println("Student Marks- "+getMarks());
		System.out.println(" ");
	}
	

}

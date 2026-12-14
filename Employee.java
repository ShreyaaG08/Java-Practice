package array11_12_2026;

import java.util.Scanner;

public class Employee {
	private String name;
	private int age;
	private double salary;

	private static Employee emp[] = new Employee[5];

	private static Scanner sc = new Scanner(System.in);

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee(String name, int age, double salary) {
		this.name = name;
		this.age = age;
		this.salary = salary;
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

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public void acceptEmployeeData() {
		System.out.println("Enter Employee Name- ");
		setName(sc.next());
		System.out.println("Enter Employee Age- ");
		setAge(sc.nextInt());
		System.out.println("Enter Employee Salary- ");
		setSalary(sc.nextDouble());
	}

	public void displayEmployeeData() {
		System.out.println("Employee Name- " + getName());
		System.out.println("Employee Age- " + getAge());
		System.out.println("Employee Salary- " + getSalary());
		System.out.println("----------");
	}

	public static void enterData() {
		for (int k = 0; k < emp.length; k++) {
			emp[k] = new Employee();
			emp[k].acceptEmployeeData();
		}
	}

	public static void showData() {
		for (int k = 0; k < emp.length; k++) {
			emp[k].displayEmployeeData();
		}
	}

	public static void sortEmployeeAge() {
		for (int k = 0; k < emp.length; k++) {
			for (int j = k + 1; j < emp.length; j++) {
				if (emp[k].age < emp[j].age) {
					Employee employee = emp[k];
					emp[k] = emp[j];
					emp[j] = employee;
				}
			}
		}
	}

	public static void sortEmployeeSalary() {
		for (int k = 0; k < emp.length; k++) {
			for (int j = k + 1; j < emp.length; j++) {
				if (emp[k].salary > emp[j].salary) {
					Employee employee = emp[k];
					emp[k] = emp[j];
					emp[j] = employee;
				}
			}
		}
	}

}

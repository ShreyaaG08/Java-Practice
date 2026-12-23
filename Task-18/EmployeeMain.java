package inheritance22_12_2026;

public class EmployeeMain {
	public static void main(String[] args) {

		Laptop laptop = new Laptop(10, "Acer", 90000);
		Login login = new Login(11, "Pass123");
		Employee emp = new Employee("Shreya", 123456790, "shreya@gmail.com");
		emp.setLogin(login);
		emp.setLaptop(laptop);
		System.out.println(emp);

		Laptop laptop2 = new Laptop(20, "HP", 80000);
		Login login2 = new Login(22, "Pass789");
		Employee employee = new Employee("Priya", 987654321, "priya@gmail.com");
		employee.setLogin(login2);
		employee.setLaptop(laptop2);
		System.out.println(employee);
	}
}

package inheritance22_12_2026;

public class Employee {

	private String employeeName;
	private long phoneNumber;
	private String emailID;
	private Login login;
	private Laptop laptop;

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee(String employeeName, long phoneNumber, String emailID) {
		super();
		this.employeeName = employeeName;
		this.phoneNumber = phoneNumber;
		this.emailID = emailID;
	}

	public Employee(Login login) {
		super();
		this.login = login;
	}

	public Employee(Laptop laptop) {
		super();
		this.laptop = laptop;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public long getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getEmailID() {
		return emailID;
	}

	public void setEmailID(String emailID) {
		this.emailID = emailID;
	}

	public Login getLogin() {
		return login;
	}

	public void setLogin(Login login) {
		this.login = login;
	}

	public Laptop getLaptop() {
		return laptop;
	}

	public void setLaptop(Laptop laptop) {
		this.laptop = laptop;
	}

	@Override
	public String toString() {
		return "Employee [employeeName=" + employeeName + ", phoneNumber=" + phoneNumber + ", emailID=" + emailID
				+ ", login=" + login + ", laptop=" + laptop + "]";
	}
}

package inheritance22_12_2026;

public class Login {
	private int LoginID;
	private String password;

	// private Login login;
	public Login() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Login(int loginID, String password) {
		super();
		LoginID = loginID;
		this.password = password;
	}

	public int getLoginID() {
		return LoginID;
	}

	public void setLoginID(int loginID) {
		LoginID = loginID;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "Login [LoginID=" + getLoginID() + ", password=" + getPassword() + "]";
	}

}

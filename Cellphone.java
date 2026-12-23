package inheritance22_12_2026;

public class Cellphone extends Phone {
	private int code;

	public Cellphone() {
		super();
	}

	public Cellphone(String modelName, int seriesNumber, int code) {
		super(modelName, seriesNumber);
		this.code = code;
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public void acceptCellphone() {
		accept();
		System.out.print("Enter Code: ");
		setCode(sc.nextInt()); 
	}

	public void displayCellphone() {
		System.out.println();
		display();
		System.out.println("Code: " + getCode());
	}

}

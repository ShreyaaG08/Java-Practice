package inheritance22_12_2026;

public class LandLinePhone extends Phone {
	private int areaCode;

	public LandLinePhone() {
		super();
	}

	public LandLinePhone(String modelName, int seriesNumber, int areaCode) {
		super(modelName, seriesNumber);
		this.areaCode = areaCode;
	}

	public int getAreaCode() {
		return areaCode;
	}

	public void setAreaCode(int areaCode) {
		this.areaCode = areaCode;
	}

	public void acceptLandline() {
		accept();
		System.out.print("Enter Area Code: ");
		setAreaCode(sc.nextInt());
	}

	public void displayLandline() {
		System.out.println();
		display();
		System.out.println("Area Code: " + getAreaCode());
	}

}

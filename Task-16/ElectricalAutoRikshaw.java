package inheritance21_12_2026;

public class ElectricalAutoRikshaw extends AutoRikshaw {
	private String swappableBattery;

	public ElectricalAutoRikshaw() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ElectricalAutoRikshaw(String swappableBattery) {
		super();

		this.swappableBattery = swappableBattery;
	}

	public String getSwappableBattery() {
		return swappableBattery;
	}

	public void setSwappableBattery(String swappableBattery) {
		this.swappableBattery = swappableBattery;
	}

	public void acceptElectricalAutoRikshawData() {
		acceptRikshawData();
		System.out.println("Has Swappable Battery (Yes/No)- ");
		setSwappableBattery(sc.next());
	}

	public void displayElectricalAutoRikshawData() {
		displayRikshawData();
		System.out.println("Swappable Battery- " + getSwappableBattery());
	}
}

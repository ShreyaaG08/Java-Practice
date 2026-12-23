package inheritance21_12_2026;

public class ElectricBike extends Bike {
	private double chargingTime;
	private int topSpeed;

	public ElectricBike() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ElectricBike(String brand, double price, String model, String bikeType, String KickStart,
			double chargingTime, int topSpeed) {
		super(brand, price, model, bikeType, KickStart);
		this.chargingTime = chargingTime;
		this.topSpeed = topSpeed;
	}

	public double getChargingTime() {
		return chargingTime;
	}

	public void setChargingTime(double chargingTime) {
		this.chargingTime = chargingTime;
	}

	public int getTopSpeed() {
		return topSpeed;
	}

	public void setTopSpeed(int topSpeed) {
		this.topSpeed = topSpeed;
	}

	public void acceptElectricBikeData() {
		acceptBikeData();
		System.out.println("Enter Charging Time (in hours)- ");
		setChargingTime(sc.nextDouble());
		System.out.println("Enter Top Speed (in km/h)- ");
		setTopSpeed(sc.nextInt());
	}

	public void displayElectricBikeData() {
		displayBikeData();
		System.out.println("Charging Time- " + getChargingTime() + " hrs");
		System.out.println("Top Speed- " + getTopSpeed() + " km/h");
	}
}

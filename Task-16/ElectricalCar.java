package inheritance21_12_2026;

public class ElectricalCar extends Car {
	private double batteryCapacity;
	private int rangePerCharge;

	public ElectricalCar() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ElectricalCar(String brand, double price, String model, int numberOfDoors, String fuelType,
			double batteryCapacity, int rangePerCharge) {
		super(brand, price, model, numberOfDoors, fuelType);
		this.batteryCapacity = batteryCapacity;
		this.rangePerCharge = rangePerCharge;
	}

	public double getBatteryCapacity() {
		return batteryCapacity;
	}

	public void setBatteryCapacity(double batteryCapacity) {
		this.batteryCapacity = batteryCapacity;
	}

	public int getRangePerCharge() {
		return rangePerCharge;
	}

	public void setRangePerCharge(int rangePerCharge) {
		this.rangePerCharge = rangePerCharge;
	}

	public void acceptElectricalCarData() {
		acceptCarData();
		System.out.println("Enter Battery Capacity (in kWh)- ");
		setBatteryCapacity(sc.nextDouble());
		System.out.println("Enter Range Per Charge (in km)- ");
		setRangePerCharge(sc.nextInt());
	}

	public void displayElectricalCarData() {
		displayCarData();
		System.out.println("Battery Capacity- " + getBatteryCapacity() + " kWh");
		System.out.println("Range Per Charge- " + getRangePerCharge() + " km");
	}
}

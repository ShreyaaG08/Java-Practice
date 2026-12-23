package inheritance21_12_2026;

public class AutoRikshaw extends Vehicle {
	private int passengerCapacity;
	private String meterType;

	public AutoRikshaw() {
		super();
		// TODO Auto-generated constructor stub
	}

	public AutoRikshaw(String brand, double price, String model, int passengerCapacity, String meterType) {
		super(brand, price, model);
		this.passengerCapacity = passengerCapacity;
		this.meterType = meterType;
	}

	public int getPassengerCapacity() {
		return passengerCapacity;
	}

	public void setPassengerCapacity(int passengerCapacity) {
		this.passengerCapacity = passengerCapacity;
	}

	public String getMeterType() {
		return meterType;
	}

	public void setMeterType(String meterType) {
		this.meterType = meterType;
	}

	public void acceptRikshawData() {
		acceptVehicleData();
		System.out.println("Enter Passanger Capacity- ");
		setPassengerCapacity(sc.nextInt());
		System.out.println("Enter Meter Type(Digital/Regular)- ");
		setMeterType(sc.next());
	}

	public void displayRikshawData() {
		displayVehicleData();
		System.out.println("Passanger Capacity- " + getPassengerCapacity());
		System.out.println("Meter Type- " + getMeterType());
	}

}

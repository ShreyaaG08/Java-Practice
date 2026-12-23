package inheritance21_12_2026;

public class Car extends Vehicle {
	private int numberOfSeats;
	private String transmissionType;

	public Car() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Car(String brand, double price, String model, int numberOfSeats, String transmissionType) {
		super(brand, price, model);
		this.numberOfSeats = numberOfSeats;
		this.transmissionType = transmissionType;
	}

	public int getNumberOfSeats() {
		return numberOfSeats;
	}

	public void setNumberOfSeats(int numberOfSeats) {
		this.numberOfSeats = numberOfSeats;
	}

	public String getTransmissionType() {
		return transmissionType;
	}

	public void setTransmissionType(String transmissionType) {
		this.transmissionType = transmissionType;
	}

	public void acceptCarData() {
		acceptVehicleData();
		System.out.println("Enter Number of Seats- ");
		setNumberOfSeats(sc.nextInt());
		System.out.println("Enter Transmission Type- ");
		setTransmissionType(sc.next());
	}

	public void displayCarData() {
		displayVehicleData();
		System.out.println("Number of Seats- " + getNumberOfSeats());
		System.out.println("Transmission Type- " + getTransmissionType());
	}

}

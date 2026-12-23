package inheritance21_12_2026;

public class Bike extends Vehicle {
	private String bikeType;
	private String KickStart;

	public Bike() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Bike(String brand, double price, String model, String bikeType, String KickStart) {
		super(brand, price, model);
		this.bikeType = bikeType;
		this.KickStart = KickStart;
	}

	public String getBikeType() {
		return bikeType;
	}

	public void setBikeType(String bikeType) {
		this.bikeType = bikeType;
	}

	public String getKickStart() {
		return KickStart;
	}

	public void setHasKickStart(String KickStart) {
		this.KickStart = KickStart;
	}

	public void acceptBikeData() {
		acceptVehicleData();
		System.out.println("Enter Bike Type( Cruiser, Sports, Scooter)- ");
		setBikeType(sc.next());
		System.out.println("Has Kick Start(Yes/No)- ");
		setHasKickStart(sc.next());
	}

	public void displayBikeData() {
		displayVehicleData();
		System.out.println("Bike Type- " + getBikeType());
		System.out.println("Bike KickStart- " + getKickStart());
	}

}

package inheritance21_12_2026;

public class VehicleMain {

	public static void main(String[] args) {

		// 1. Car
		System.out.println("=== Car ===");
		Car car = new Car();
		car.acceptCarData();
		car.displayCarData();

		// 2. ElectricalCar
		System.out.println();
		System.out.println("=== Electrical Car ===");
		ElectricalCar eCar = new ElectricalCar();
		eCar.acceptElectricalCarData();
		eCar.displayElectricalCarData();

		// 3. Bike
		System.out.println();
		System.out.println("=== Bike ===");
		Bike bike = new Bike();
		bike.acceptBikeData();
		bike.displayBikeData();

		// 4. ElectricBike
		System.out.println();
		System.out.println("=== Electric Bike ===");
		ElectricBike eBike = new ElectricBike();
		eBike.acceptElectricBikeData();
		eBike.displayElectricBikeData();

		// 5. AutoRikshaw
		System.out.println();
		System.out.println("=== AutoRikshaw ===");
		AutoRikshaw auto = new AutoRikshaw();
		auto.acceptRikshawData();;
		auto.displayRikshawData();;

		// 6. ElectricalAutoRikshaw
		System.out.println();
		System.out.println("=== Electrical AutoRikshaw ===");
		ElectricalAutoRikshaw eAuto = new ElectricalAutoRikshaw();
		eAuto.acceptElectricalAutoRikshawData();
		eAuto.displayElectricalAutoRikshawData();
	}
}

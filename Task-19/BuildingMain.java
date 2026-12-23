package inheritance22_12_2026;

public class BuildingMain {
	public static void main(String[] args) {
		Lift lift=new Lift(1, 10);
		Building building=new Building("Darshana", 11, lift);
		System.out.println(building);
		System.out.println();
		Lift lift2=new Lift(2, 20);
		Building building2=new Building("Shital", 22, lift2);
		System.out.println(building2);
	}

}

package inheritance18_12_2026;

public class MetalMain {
	public static void main(String[] args) {

		Gold gold1 = new Gold();
		gold1.acceptGoldData();
		System.out.println();
		System.out.println("Gold Details");
		gold1.showGoldData();
        System.out.println();
		System.out.println("Gold Details");
		Gold gold2 = new Gold("Pure Gold", 196.97, 24, 7500.00);
		gold2.showGoldData();

	}

}

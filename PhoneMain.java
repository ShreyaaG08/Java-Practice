package inheritance22_12_2026;

public class PhoneMain {
	public static void main(String[] args) {
		
		//1.Smartphone
		SmartPhone smart=new SmartPhone();
		smart.acceptSmartPhone();
		smart.displaySmartPhone();
		System.out.println();
		
		//2.Cellphone
		Cellphone cell=new Cellphone();
		cell.acceptCellphone();
		cell.displayCellphone();
		System.out.println();
		
		//3.Landline
		LandLinePhone line =new LandLinePhone();
		line.acceptLandline();
		line.displayLandline();
	}
}

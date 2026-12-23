package inheritance22_12_2026;

public class Laptop {
	private int laptopID;
	private String laptopModel;
	private double laptopPrice;

	public Laptop() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Laptop(int laptopID, String laptopModel, double laptopPrice) {
		super();
		this.laptopID = laptopID;
		this.laptopModel = laptopModel;
		this.laptopPrice = laptopPrice;
	}

	public int getLaptopID() {
		return laptopID;
	}

	public void setLaptopID(int laptopID) {
		this.laptopID = laptopID;
	}

	public String getLaptopModel() {
		return laptopModel;
	}

	public void setLaptopModel(String laptopModel) {
		this.laptopModel = laptopModel;
	}

	public double getLaptopPrice() {
		return laptopPrice;
	}

	public void setLaptopPrice(double laptopPrice) {
		this.laptopPrice = laptopPrice;
	}

	@Override
	public String toString() {
		return "Laptop [laptopID=" + getLaptopID() + ", laptopModel=" + getLaptopModel() + ", laptopPrice="
				+ getLaptopPrice() + "]";
	}

}

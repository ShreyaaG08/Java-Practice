package inheritance22_12_2026;

public class Lift {
	private int liftNumber;
	private int floorNumber;
	public Lift(int liftName, int floorNumber) {
		super();
		this.liftNumber = liftName;
		this.floorNumber = floorNumber;
	}
	public Lift() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getliftNumber() {
		return liftNumber;
	}
	public void setliftNumber(int liftNumber) {
		this.liftNumber = liftNumber;
	}
	public int getFloorNumber() {
		return floorNumber;
	}
	public void setFloorNumber(int floorNumber) {
		this.floorNumber = floorNumber;
	}
	@Override
	public String toString() {
		return "Lift [liftName=" + getliftNumber()+ ", floorNumber=" + getFloorNumber() + "]";
	}
	

}

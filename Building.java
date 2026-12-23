package inheritance22_12_2026;

public class Building {
	private String buildingName;
	private int buildingID;
	private Lift lift;
	
	public Building() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Building(String buildingName, int buildingID, Lift lift) {
		super();
		this.buildingName = buildingName;
		this.buildingID = buildingID;
		this.lift = lift;
	}

	public String getBuildingName() {
		return buildingName;
	}
	public void setBuildingName(String buildingName) {
		this.buildingName = buildingName;
	}
	public int getBuildingID() {
		return buildingID;
	}
	public void setBuildingID(int buildingID) {
		this.buildingID = buildingID;
	}
	public Lift getLift() {
		return lift;
	}
	public void setLift(Lift lift) {
		this.lift = lift;
	}

	@Override
	public String toString() {
		return "Building [buildingName=" + getBuildingName()+ ", buildingID=" + getBuildingID() + ", lift=" + getLift() + "]";
	}
	
	

}

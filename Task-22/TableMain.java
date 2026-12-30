package polymorphism29_12_2026__table;

import java.util.Scanner;

public class TableMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// dining
		DiningTable dt = new DiningTable();
		dt.acceptData(sc);
		dt.showData();
		// study
		StudyTable st = new StudyTable();
		st.acceptData(sc);
		st.showData();
		// office
		OfficeTable ot = new OfficeTable();
		ot.acceptData(sc);
		ot.showData();
		// conference
		ConferenceTable ct = new ConferenceTable();
		ct.acceptData(sc);
		ct.showData();

		sc.close();
	}

}

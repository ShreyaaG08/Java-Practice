package array11_12_2026;

public class SortArrayMain {
	public static void main(String[] args) {
		int array[]= new int[5];
		SortArray s=new SortArray();
		s.acceptElement(array);
//		s.displayElements(array);
//		s.sortAscending(array);
//		s.sortDescending(array);
		s.largestElement(array);
		s.secondLargestElement(array);
		s.smallest(array);
		s.secondSmallest(array);
	}

}

package array11_12_2026;

import java.util.Scanner;

public class SortArray {
	private static Scanner sc = new Scanner(System.in);

	public void acceptElement(int y[]) {
		System.out.println("Enter array elements- ");
		for (int k = 0; k < y.length; k++) {
			y[k] = sc.nextInt();
		}
	}

	public void displayElements(int y[]) {
		System.out.println("Elements of array- ");
		for (int k = 0; k < y.length; k++) {
			System.out.print(y[k] + " ");
		}
	}
	
	public void sortAscending(int y[]) {
		for(int k=0;k<y.length;k++) {
			for(int j=k+1;j<y.length;j++) {
				if(y[k]>y[j]) {
					int temp=y[k];
					y[k]=y[j];
					y[j]=temp;
				}
			}
		}
		System.out.println("Ascending order of elements - ");
		 displayElements(y); 
	}
	
	public void sortDescending(int y[]) {
		for(int k=0;k<y.length;k++) {
			for(int j=k+1;j<y.length;j++) {
				if(y[k]<y[j]) {
					int temp=y[k];
					y[k]=y[j];
					y[j]=temp;
				}
			}
		}
		System.out.println("Descending order of elements - ");
		 displayElements(y); 
		
	}
	
	public void largestElement(int y[]) {
		int max=y[0];
		for(int k=0;k<y.length;k++) {
			if(y[k]>max) {
				max=y[k];
			}
		}
		System.out.println("Largest element- "+max);
	}
	
	public void secondLargestElement(int y[]) {
	    int max = y[0];
	    int secondMax = y[0];

	    for (int k = 0; k < y.length; k++) {
	        if (y[k] > max) {
	            secondMax = max;
	            max = y[k];
	        } else if (y[k] > secondMax || secondMax==max && y[k] != max) {
	            secondMax = y[k];
	        }
	    }
	    System.out.println("Second largest element- " + secondMax);
	}
	
	public void smallest(int y[]){
		int min=y[0];
		for(int k=0;k<y.length;k++) {
			if(y[k]<min) {
				min=y[k];	
			}
		}
		System.out.println("Smallest Element- "+min);
	}
	
	public void secondSmallest(int y[]) {
		int min=y[0];
		int secondMin=y[0];
		
		for(int k=0;k<y.length;k++) {
			if(y[k]<min) {
				secondMin=min;
				min=y[k];
			}
			else if(y[k]<secondMin || secondMin == min && y[k]!=min) {
				secondMin=y[k];
			}
		}
		System.out.println("Second Smallest Element- "+secondMin);
	}


}

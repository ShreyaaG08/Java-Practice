package array14_12_2026;

import java.util.Scanner;

public class Operations2DArray {
	
	private static Scanner sc=new Scanner(System.in);
	
	public void acceptData(int y[][]) {
		for(int k=0;k<y.length;k++) {
			for(int j=0;j<y.length;j++) {
				y[k][j]=sc.nextInt();
			}
		}
	}
	public void showData(int y[][]) {
		for(int k=0;k<y.length;k++) {
			for(int j=0;j<y[k].length;j++) {
				System.out.print(y[k][j]+" ");
			}
			System.out.println(" ");
		}
		System.out.println("------");
	}
	
	public void searchElement(int x[][],int y[][],int n) {
		for(int k=0;k<3;k++) {
			for(int j=0;j<3;j++) {
				if(x[k][j]==n) {
					System.out.println("Element found!");
				}
			}
		}
	}
	
	public void addData(int x[][],int y[][],int z[][]) {
		for(int k=0;k<3;k++) {
			for(int j=0;j<3;j++) {
				z[k][j]=x[k][j]+y[k][j];
			}
		}
	}
	public void substractData(int x[][],int y[][],int z[][]) {
		for(int k=0;k<3;k++) {
			for(int j=0;j<3;j++) {
				z[k][j]=x[k][j]-y[k][j];
			}
		}
	}
	
	public void multiplyData(int x[][], int y[][], int z[][]) {

	    for(int k=0; k<3; k++) {
	        for(int j=0; j<3; j++) {
	            z[k][j] = 0;
	            for(int m=0; m<3; m++) {
	                z[k][j] = z[k][j] + x[k][m] * y[m][j];
	            }
	        }
	    }
	}
	
    public static void main(String[] args) {
        int[][] a = new int[3][3];
        int [][] b=new int[3][3];
        int [][] c=new int[3][3];
        Operations2DArray ta = new Operations2DArray();

        System.out.println("Enter elements:");
        ta.acceptData(a);
        System.out.println("2D Array:");
        ta.showData(a);
        System.out.println("Enter elements:");
        ta.acceptData(b);
        System.out.println("2D Array:");
        ta.showData(b);
      
        System.out.println("Addition of array- ");
        ta.addData(a, b, c);
        ta.showData(c);
        
        System.out.println("Substraction of array- ");
        ta.substractData(a, b, c);
        ta.showData(c);
        
        System.out.println("Multiplication of array- ");
        ta.multiplyData(a, b, c);
        ta.showData(c);
        
    }

}

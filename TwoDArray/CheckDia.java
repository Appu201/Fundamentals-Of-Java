package TwoDArray;
import java.util.Scanner;
public class CheckDia {
	boolean diagonalCheck(int arr[][]) {
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr[i].length;j++) {
				if((i==j&&arr[i][j]!=1)||(i!=j)&&arr[i][j]!=0) {
					return false;
				}
			}
		}
		return true;
}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[][]= {{1,0,0,0},{0,1,0,0},{0,0,1,0},{0,0,0,1}};
		CheckDia r=new CheckDia();
		if(r.diagonalCheck(arr)) {
			System.out.println("Diagonal Elements");
			}
		else {
			System.out.println("Non Diagonal Elements");
		}
	}
 }
//max element in every row and min
//transpose of a 2d array


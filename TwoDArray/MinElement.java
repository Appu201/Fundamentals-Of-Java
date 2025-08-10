package TwoDArray;
import java.util.Scanner;
public class MinElement {
	public static void main(String[] args) {
		int arr[][]={ {5,7,15,2},{9,7,5,9}};
				for(int k=0;k<arr.length;k++) {
					int min=arr[k][0];
						for(int i=1;i<arr[k].length;i++) {
							if(arr[k][i]<min) {
								min=arr[k][i];
					}
		}
				System.out.println("Minimum element in row "+k+" is: "+min);
					
        }
	}
}
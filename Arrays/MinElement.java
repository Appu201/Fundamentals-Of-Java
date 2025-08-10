package Arrays;
import java.util.Scanner;
public class MinElement {
	public static void main(String[] args) {
		int arr[]= {5,7,15,2,9,7,5};
				int min=arr[0];
				for(int i=1;i<arr.length;i++) {
					if(arr[i]<min) {
						min=arr[i];
					}
		}
				System.out.println("Minimum element is: "+min);
	}

}

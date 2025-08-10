package Arrays;
import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
    	int arr[]=new int[5];
    	for(int i=0;i<n;i++) {
        	System.out.println("Enter the element:"+(i+1));
        	arr[i]=sc.nextInt();
        }
    	int i=0,j=n-1;
    	while(i<=j) {
    	    int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
    		i++;
    		j--;
    	}
    	for(int k:arr) {
    		System.out.print(k+" ");
    	}
	}
}
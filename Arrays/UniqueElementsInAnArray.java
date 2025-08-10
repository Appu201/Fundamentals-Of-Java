package Arrays;
import java.util.Arrays;
import java.util.Scanner;
public class UniqueElementsInAnArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
    	int arr[]=new int[5];
        for(int i=0;i<n;i++) {
        	System.out.println("Enter the element:"+(i+1));
        	arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        for(int i:arr) {
    		System.out.println(i+" ");
        	}
        System.out.println("The unique element(s) is/are:");
        	if(arr[0]!=arr[1]) { // 1st element unique
        		System.out.print(arr[0]+" ");
        	}
        	
        	for(int i=1;i<n-1;i++) {
        		if(arr[i-1]!=arr[i] && arr[i+1]!=arr[i]) {
        			System.out.print(arr[i]+" ");
        		}
        	}
        	if(arr[n-1]!=arr[n-2]) {
        		System.out.println(arr[n-1]);
        	}
	}
}

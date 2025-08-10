package Arrays;
import java.util.Arrays;
import java.util.Scanner;
public class PrintDuplicateElements {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
	        System.out.println("Enter the size of array:");
	        int n = sc.nextInt();
	    	int arr[]=new int[7];
	        for(int i=0;i<n;i++) {
	        	System.out.println("Enter the element:"+(i+1));
	        	arr[i]=sc.nextInt();
	        }
	        Arrays.sort(arr);
	        for(int i:arr) {
	    		System.out.print(i+" ");
	        	}
	            int i=1;
	            System.out.println();
	            System.out.println("The duplicate element(s) is/are:");
	        	while(i<n) {
	        		if(arr[i]==arr[i-1]) {
	        		if(i==1||arr[i]!=arr[i-2]) {
	        			System.out.print(arr[i]+" ");
	        		}
	        	}
	        		i++;
	        }
	        	sc.close();
		}
	}
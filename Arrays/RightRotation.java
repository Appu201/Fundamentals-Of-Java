package Arrays;

import java.util.Scanner;

public class RightRotation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
    	int arr[]=new int[5];
    	for(int i=0;i<n;i++) {
        	System.out.print("Enter the element:"+(i+1)+" ");
        	arr[i]=sc.nextInt();
    	}
    	System.out.println("Enter the no rotations: ");
    	int rotate=sc.nextInt();
    	while(rotate>0) {
    		int temp=arr[n-1];
    		for(int i=n-1;i>0;i--) {
    			arr[i]=arr[i-1];
    		}
    		arr[0]=temp;
    		rotate--;
    		}
    	System.out.println("The rotated array is: ");
    	for(int i:arr) {
    		System.out.print(i+" ");
    	}
    	}
}

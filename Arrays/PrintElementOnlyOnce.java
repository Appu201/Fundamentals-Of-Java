package Arrays;
import java.util.Arrays;
import java.util.Scanner;
public class PrintElementOnlyOnce {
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
        int i=0;
        System.out.println();
    	while(i<n) {
    			System.out.print(arr[i]+" ");
    	        while(i+1<arr.length&&arr[i]==arr[i+1]) {
    	        	i++;
    	        }
    	        i++;
    	}
    	sc.close();
    	}
    }
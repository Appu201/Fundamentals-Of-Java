package Arrays;
import java.util.Scanner;
import java.util.Arrays;
public class Sort {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
    	int arr[]=new int[5];
        for(int i=0;i<n;i++) {
        	System.out.println("Enter the element:"+(i+1));
        	arr[i]=sc.nextInt();
        }
        System.out.println("Before sorting:");
        for(int i:arr) {
        System.out.println(i+"");
        }
        System.out.println("\nAfter Sorting:");
        Arrays.sort(arr);
        for (int i : arr) {
        System.out.println(i+"");
    }
    System.out.println("Largest Element in the array:"+arr[arr.length-1]);
    System.out.println("Second Largest Element in the array:"+arr[arr.length-2]);   
  }
}

package Arrays;
import java.util.Scanner;
public class Even {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int sum=0;
        float avg=0;
    	int arr[]=new int[5];
        for(int i=0;i<n;i++) {
        	System.out.println("Enter the element:"+(i+1));
        	arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++)
        {
        	if(arr[i]%2==0) {
        		System.out.println(arr[i]+"");
        	}
        }
    }
}
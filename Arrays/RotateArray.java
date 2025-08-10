package Arrays;
import java.util.Arrays;
public class RotateArray {
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int n=arr.length;
		int rotate=3;
		while(rotate>0) {
	    int temp=arr[0];
	    for(int i=1;i<n;i++) {
	    	arr[i-1]=arr[i];
	    }
	    arr[n-1]=temp;
	    rotate--;
		}
	    for(int i:arr) {
	    	System.out.print(i+"");
	    }
	    }

}

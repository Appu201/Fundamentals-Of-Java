package ForLoop;
import java.util.*;
public class Factors {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the Number:");
	int count=1;
	int n = sc.nextInt();
	System.out.println("Factors of the given number is:");
	for(int i=1;i<=n/2;i++) {
		if(n%i==0) {
		count++;
		System.out.println(i+"");
		           }
	    }

	System.out.println(n);
	System.out.println("Count:"+count);
	}
}

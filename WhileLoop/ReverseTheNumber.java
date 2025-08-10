package WhileLoop;
import java.util.Scanner;
public class ReverseTheNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int n = sc.nextInt();
        int num=n;
        int rev=0;
        while(n>0) {
        	int temp=n%10;
        	rev=rev*10+temp;
        	n=n/10;
        }		
        System.out.println("Reversed number: "+rev);
         sc.close();

    	}
}

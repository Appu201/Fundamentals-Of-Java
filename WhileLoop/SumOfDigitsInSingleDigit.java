package WhileLoop;
import java.util.Scanner;
public class SumOfDigitsInSingleDigit {
	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
	        System.out.println("Enter the Number:");
	        int n = sc.nextInt();
	        int sum=0;
	        while(n>0) {
	        	int temp=n%10;
	        	sum=sum+temp;
	        	n=n/10;
	        	if(n==0 && sum>9) {
	        		n=sum;
	        		sum=0;
	        }
	        }
	        	System.out.println("Sum of digits are : "+sum);
	        	sc.close();        	
 }
}

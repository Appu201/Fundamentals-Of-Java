package WhileLoop;

import java.util.Scanner;

public class ProductOfDigits {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int n = sc.nextInt();
        int prod=1;
        while(n>0) {
        	int temp=n%10;
        	prod=prod*temp;
        	n=n/10;
        }
        sc.close();
        System.out.println("Product of digits are : "+prod);
        

	}
}
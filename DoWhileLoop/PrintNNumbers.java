package DoWhileLoop;

import java.util.Scanner;

public class PrintNNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int n = sc.nextInt();
        do { 
        	System.out.println("hello");
        	n--;
        	}
        while(n>0);
        sc.close();

	}

}

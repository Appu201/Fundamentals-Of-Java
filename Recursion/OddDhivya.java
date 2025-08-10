package Recursion;

import java.util.Scanner;
public class OddDhivya {
	static void meth(int n) {
        if (n<1) {
            return;
        }
        meth(n-1);
        
		if(n%2!=0) {
			System.out.println(n);
				}
			}
	public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n:");
        int n=sc.nextInt();
        System.out.println("Odd numbers");
        meth(n);
        sc.close();
}
}


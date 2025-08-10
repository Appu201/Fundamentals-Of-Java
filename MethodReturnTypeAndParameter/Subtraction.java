package MethodReturnTypeAndParameter;
import java.util.Scanner;

public class Subtraction {
	
	void addition() { // without return type without parameter
		Scanner sc = new Scanner(System.in);
	    System.out.println("Enter the two inputs:");
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		System.out.println("The Sum: " + (n1 + n2));
		sc.close(); // close scanner
	}
	
	void multiplication(float n1, float n2) { // without return type with parameter
		float res = n1 * n2;
		System.out.println("The Product: " + res);
	}
	
	float subtraction(int n1, int n2, int n3) { // with return type with parameter
		float res = n1 - n2 - n3; // use float explicitly
		return res;
	}
		
	public static void main(String[] args) {
		Subtraction ob = new Subtraction();
		ob.addition(); // method calling
		ob.multiplication(2f, 5f); // pass float literals explicitly
		float f = ob.subtraction(24, 4, 4);
		System.out.println("The Difference: " + f);
	}

}


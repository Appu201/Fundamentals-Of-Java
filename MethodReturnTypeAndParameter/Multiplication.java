package MethodReturnTypeAndParameter;

import java.util.Scanner;

public class Multiplication { //without return type without parameter
	void addition() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the two inputs:");
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		System.out.println("The Sum:"+(n1+n2));
	}
	
	void multiplication(float n1, float n2) {//without return type with parameter
		float res=n1*n2;
		System.out.println("The Product: "+res);
	}
	public static void main(String[] args) {
		Multiplication ob=new Multiplication();
		ob.addition();//method calling
		ob.multiplication(2,5);
	}

}

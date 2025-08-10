package MethodReturnTypeAndParameter;
import java.util.Scanner;
public class AddingStrings{
	
	void addition() {//without return type without parameter
		Scanner sc=new Scanner(System.in);
	    System.out.println("Enter the two inputs:");
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		System.out.println("The Sum:"+(n1+n2));
		sc.close();
	}
	
	void multiplication(float n1, float n2) {//without return type with parameter
		float res=n1*n2;
		System.out.println("The Product: "+res);
	}
	
	float subtraction(int n1, int n2,int n3) { //with return type with parameter
		int res=n1-n2-n3;
		return res;
	}
	
	String addingstrings() { //with return type without parameter
		String s1="Java ";
		String s2="Programming";
		return s1+s2;
		
	}
		
	public static void main(String[] args) {
		AddingStrings ob=new AddingStrings();
		ob.addition();//method calling
		ob.multiplication(2,5);
		float f=ob.subtraction(24,4,4);
		System.out.println("The Difference: "+f);
		String st=ob.addingstrings();
		System.out.println(st);
	}

}

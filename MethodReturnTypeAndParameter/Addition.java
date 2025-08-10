package MethodReturnTypeAndParameter;
import java.util.Scanner;
public class Addition { //without return type without parameter
	void addition() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the two inputs:");
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		System.out.println("The Sum:"+(n1+n2));
	}
public static void main(String[] args)
{
	Addition ob=new Addition();
	ob.addition();//method calling
	System.out.println("Method Executed");
	ob.addition();
	ob.addition();
	ob.addition();
}
}

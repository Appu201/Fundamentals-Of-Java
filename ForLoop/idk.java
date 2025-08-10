package ForLoop;

import java.util.Scanner;

public class idk {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a number:");
	int count=0;
	int n= sc.nextInt();
	System.out.println("Factors of given number is:");
	for(int i=1;i<=n;i++) {
		if(n%i==0) {
			System.out.println(i+" ");
			count++;
			}
		}
	System.out.println("Count="+count);
	if(count==2) {
		System.out.println(n+" is a prime number");
	}
	else {
		System.out.println(n+" is not a prime number");
	}
  } 
}


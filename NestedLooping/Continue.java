package NestedLooping;

import java.util.Scanner;

public class Continue {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number to Break : ");
        int n = sc.nextInt();
	    for(int i=1;i<10;i++) {
		if(i==n) {
	        System.out.println("Skiping the element: "+i+" Move to the next");
	        
			continue;
		}
        System.out.println(i+"");
	    }
  
	}
}


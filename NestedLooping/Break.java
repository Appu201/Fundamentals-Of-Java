package NestedLooping;

import java.util.Scanner;

public class Break {

		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
	        System.out.println("Enter the Number to Break : ");
	        int n = sc.nextInt();
		    for(int i=1;i<50;i++) {
			if(i==n) {
				break;
			}
			System.out.println(i+"");
		}
		

	}

				Scanner sc=new Scanner(System.in);

}

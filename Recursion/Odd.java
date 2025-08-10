package Recursion;

public class Odd {
		static void meth(int n) {
			if(n==1002||n==1003) {
				return;
			}
			if(n%2!=0)
			System.out.println(n);
			meth(n+1);
		}
		public static void main(String[] args) {
			int n=0;
			System.out.println("By using recursion method");
			meth(n);
			}
	}

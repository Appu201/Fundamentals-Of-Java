package NestedRecursion;

public class Subtraction {
	int fun(int n) {
		if(n>100) {
			return n-10;
		}
		return fun(fun(n+11));
		}
	public static void main(String[] args) {
		Subtraction n=new Subtraction();
		int num=95;
		int res=n.fun(num);
		System.out.println("res:"+res);
	}

}

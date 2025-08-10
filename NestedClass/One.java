package NestedClass;
class Outer{
	void outMeth() {
		System.out.println("Outer class method");
	}
	class Inner{
		void inMeth() {
			System.out.println("Inner class method");
		}
	}
}
public class One {
	public static void main(String[] args) {
		Outer out=new Outer();
		out.outMeth();
		Outer.Inner in=new Outer().new Inner();
		in.inMeth();
	}
}
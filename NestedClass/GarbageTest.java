package NestedClass;
import NestedClass.Outside.Inside;
class Outside{
	void outMeth() {
		System.out.println("Outside class method");
	}
	class Inside{
		void inMeth() {
			System.out.println("Inside class method");
		}
		static void staticMeth() {
			System.out.println("Inside class Static method");
		}
	}
}
public class GarbageTest {
	public static void main(String[] args) {
		Outside out=new Outside();
		out.outMeth();
		Outside.Inside in=new Outside().new Inside();
		in.inMeth();
		Outside.Inside.staticMeth();
		}
}
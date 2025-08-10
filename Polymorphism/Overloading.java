package Polymorphism;
public class Overloading {
	void meth(float a, float b) {
		System.out.println(a*b);
	}
    void meth(int a,int b) {
		System.out.println(a+b);
	}

    void meth(double a,double b) {
		System.out.println(a-b);
	}

	public static void main(String[] args) {
		Overloading es=new Overloading();
		es.meth(2.5f,2.5f); //compile-time polymorphism
	}
}


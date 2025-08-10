package Polymorphism;
class OldNgp{
	void rules() {
		System.out.println("ID mandatory and Timing upto 4");
	}
}
class NewNgp extends OldNgp{
	void rules() {
		System.out.println("ID mandatory and Timing upto 5");
	}
}
public class Overriding {
	public static void main(String[] args) {
		NewNgp es=new NewNgp();
		es.rules();
		OldNgp on=new NewNgp();
		on.rules();//runtime polymorphism
	}
}

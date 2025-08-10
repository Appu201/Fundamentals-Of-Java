package This;
public class Basic{
	int roll;
	String name;
	 Basic(){
		System.out.println("Default constructor");
	}
	 Basic(int roll,String name){
		this(); //invoke current class constructor
		this.roll=roll; //invoke instance variable
		this.name=name;
	}
	void meth() {
		System.out.println(this); //used to refer current class instance
		this.disp(this); //invoke instance method and passing this as a parameter
	}
	void disp( Basic i) {
		System.out.println(i);
	}
	public static void main(String[] args) {
		Basic s1=new  Basic(26,"Dhivya");
		System.out.println(s1);
		s1.meth();
	}}
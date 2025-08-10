package PrintStatements;

public class Methods {
	int num=25;
	void meth() {
		System.out.println("Methods of print statement");
	}
	public static void main(String[] args) {
		Methods ob=new Methods();
		Methods ob1=new Methods();
		System.out.println(ob.num);
		ob.meth();
		ob1.meth();		
	}

}

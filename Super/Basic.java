package Super;
class OldNgp{
	int num=25; 
     OldNgp(){
		super();
		System.out.println("Parent class constructor");
	}
	void rules() {
		System.out.println("ID mandatory and Timing upto 4");
	}
}

class NewNgp extends OldNgp{
	int num=super.num;
	NewNgp(){
		super();
		System.out.println("Child Class Constructor");
	}
	void rules() {
		super.rules();
		System.out.println("ID mandatory and Timing upto 5");
	}
		
	
}
public class Basic {
	public static void main(String[] args) {
	NewNgp es=new NewNgp();
	es.rules();
    System.out.println(es.num);
	}

}

package Methods;
import java.util.Scanner;
public class Sir {
	static Scanner sc=new Scanner(System.in);
	//Without return Type without parameter
	void aravindh() {
		System.out.println("Enter the two Inputs:");
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		System.out.println("The sum: "+(n1+n2));
	}
	//Without Return Type With Parameter
	void guruShith(float n1,float n2) {
		float res=n1*n2;
		System.out.println("The Product: "+res);
	}
	
	//With return type With Parameter
	float abdhul(int n1,int n2,int n3) {
		int res=n1-n2-n3;
		return res;
	}
	
	//with Return Type Without parameter
	String eswar() {
		String s1="Java";
		String s2="Programming";
		return s1+s2;
	}
	public static void main(String[] args) {
		Sir ob=new Sir();
		ob.aravindh();  //method Calling
		float fl=5.5f;
		ob.guruShith(2, fl);
		float res=ob.abdhul(25,5, 10);
		System.out.println("The Difference: "+res);
		String st=ob.eswar();
		System.out.println(st);
	}
}

package Constructor;                               
		public class Two{

	int roll;
	String name;
	Two(){
		System.out.println("Default Constructor");
	}
	Two(int r,String n){
		roll=r;
		name=n;
	}
	Two(String n,int r){
		roll=r;
		name=n;
	}
	void disp() {
		System.out.println("Name: "+name+"  Roll: "+roll);
	}
public static void main(String[] args) {
	Two s1=new Two(26, "Dhivya");
	Two s2=new Two();
	Two s3=new Two(9, "Appu");
	Two s4=new Two("Madhu",56);
	s4.disp();
}}


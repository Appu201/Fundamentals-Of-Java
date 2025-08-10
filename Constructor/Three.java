package Constructor;
public class Three {
	int roll;
	String name;
	Three(){
		System.out.println("Default Constructor");
	}
	Three(int r,String n){
		roll=r;
		name=n;
	}
	Three(String n,int r){
		roll=r;
		name=n;
	}
	void disp() {
		System.out.println("Name: "+name+"  Roll: "+roll);
	}
public static void main(String[] args) {
	Three[] s= new Three[60];
	s[0]=new Three(26, "Dhivya");
    s[1]=new Three();
    s[2]=null;
	for(Three i:s) {
		System.out.println(i);}
}}


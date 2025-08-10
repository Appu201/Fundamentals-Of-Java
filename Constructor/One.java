package Constructor;

public class One {
	int roll;
	String name;
	One(int r, String n){
		roll=r;
		name=n;
	}
	void disp() {
		System.out.println("Name:"+name+" Roll:"+roll);
	}
	public static void main(String[] args) {
		One s1=new One(9,"Aparajithaa");	
	    One s2=new One(25,"Dhasari");	
        One s3=new One(26,"Dhivya");		
        One s4=new One(116,"Thilak");	
        s1.disp();
	}
}


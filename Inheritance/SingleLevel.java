package Inheritance;
class AparajithaaMom{
	void MomPhone() {
	System.out.println("it's mom's phone");	
	}
	}
class Aparajithaa extends AparajithaaMom{
	long Momph=999999991;
	void phone() {
     	System.out.println("it's Aparajithaa's phone");
	}
}
public class SingleLevel {
	public static void main(String[] args) {
		Aparajithaa ap=new Aparajithaa();
		ap.MomPhone();
		ap.phone();
		AparajithaaMom am=new AparajithaaMom();
		ap.MomPhone();
	}

}

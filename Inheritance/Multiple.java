package Inheritance;
interface Wifey{
	void chutney();
}
interface Mother{
	void chutney();
}
class Mee implements Mother,Wifey{
	public void chutney() {
		System.out.println("Chutney preparred by me");
	}
}
public class Multiple{
	public static void main(String[] args) {
		Mee food=new Mee();
		food.chutney();
	}
}
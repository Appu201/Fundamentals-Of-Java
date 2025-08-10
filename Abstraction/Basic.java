package Abstraction;
abstract class Hotel{
	abstract  void sambar();
	void dosa() {
		System.out.println("Dosa in front of visitors");
		
	}
}
abstract class Kitchen extends Hotel{
	abstract void sambarPodi();
	void sambar(){
		System.out.println("Secret recipe of sambar cooked inside the kitchen");
	}
}
class Home extends Kitchen{
	void sambarPodi(){
		System.out.println("Sambar podi made secreatly in home");
	}
}
public class Basic {
    public static void main(String[]args) {
    	Hotel h=new Home();
    	h.dosa();
    	h.sambar();
    }
}

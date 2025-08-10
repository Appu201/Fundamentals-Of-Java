package Abstraction;
abstract class Restaurant{
	Restaurant(){
		System.out.println("Restaurant Constructor");
	}
	abstract void sambar();
	void dosa() {
		System.out.println("Dosa in front of visitors");
	}
}
abstract class CoookingArea extends Restaurant{
	CoookingArea(){
		System.out.println("CoookingArea Constructor");
	}
	abstract void sambarPodi();
	void sambar() {
		System.out.println("Cooking sambar using special sambar podi");
	}
}
class House extends CoookingArea{         
	House(){
	System.out.println("House Constructor");
}
void sambarPodi() {
	System.out.println("Sambar podi made secretly in House");
	}
}
public class BasicTwo {
	    public static void main(String[] args) {
	        House House = new House();  // Creating an object of House class
	    }
	}
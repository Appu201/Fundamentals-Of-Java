package Interface;
interface Hotel{
	int idly=10; //public static final
	//all the methods inside interface are abstract by default
	public void sambar();
	//to make the method inside interface are abstract by default
	default void dosa() {
		System.out.println("Making Dosa in front of others");
	}
	static void parcel() {
		System.out.println("Get the parcel here");
}
class Kitchen implements Hotel{
	public void sambar() {
		System.out.println("Cooking sambar secretely in Kitchen");
	}
}
public class Basic{
	public static void main(String[] args) {
		Hotel h=new Kitchen();
		h.sambar();
		h.dosa();
		Hotel.parcel();
	}
  } 
}
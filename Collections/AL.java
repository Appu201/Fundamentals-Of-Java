package Collections;
import java.util.ArrayList;
import java.util.Iterator;

public class AL {

	public static void main(String[] args) {
		ArrayList<Integer> al=new ArrayList<>();
	    al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(3,50);
		al.add(60);
		al.add(70);
		al.add(80);
		System.out.println(al);
		al.remove(5);
		System.out.println(al);
		al.addFirst(90);
		System.out.println(al);
		al.set(3,-10);
	    System.out.println(al);
	    
	    //Iterating list
	    System.out.println(al.get(3));
	    //By Enhanced Loop
	    System.out.println("For Each Loop");
	    for(int i:al) {
	    	System.out.println(i);
	    }
	    
	    //Classical for loop
	    System.out.println("Iterating by index");
	    for(int i=0;i<al.size();i++) {
	    	System.out.println(al.get(i));
	    }
	    
	    //Iterator Class
	    System.out.println("By Iterator class");
	    Iterator<Integer> it=al.iterator();
	    while(it.hasNext()) {
	    	System.out.println(it.next());
	    }
	    
	    //Lambda
	    System.out.println("For each Loop");
	    al.forEach(num->{System.out.println(num);});
	    
	}

}

package Collections;
import java.util.HashMap;

public class HM {
	public static void main(String[] args) {
		HashMap<Integer,String> s=new HashMap<>();
		s.put(9,"Aparajithaa");
		s.put(26,"Dhivya");
		s.put(8,"Anoshika");
		s.put(27,"Divya");
		s.put(23,"Dhivya");
		System.out.println(s);
		System.out.println(s.get(8));
		System.out.println(s.get(28));
		System.out.println(s.getOrDefault(9, "Not Available"));
		System.out.println(s.getOrDefault(9, "Not Available"));
		System.out.println(s.keySet());
		System.out.println(s.values());
	}

}

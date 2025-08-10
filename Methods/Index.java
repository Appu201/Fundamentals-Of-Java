package Methods;

public class Index {

	public static void main(String[] args) {
		String st1="I like Pizza.";
		System.out.println(st1.indexOf('i'));
		System.out.println(st1.lastIndexOf('i'));
		System.out.println(st1.lastIndexOf("Pizza"));//returns starting index
		System.out.println(st1.indexOf('i',3)); //after 3
		System.out.println(st1.indexOf('q',3)); //doesn't exist
	}
}


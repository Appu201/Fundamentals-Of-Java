package String;

public class StringBuilderEx {
	public static void main(String[] args) {
		String st="I love Pizza";
		StringBuilder sb=new StringBuilder();
		System.out.println(sb.capacity());
		sb.append(st);
		System.out.println(sb.capacity());
		System.out.println(sb.length());
		sb.insert(12," and noodles");
		System.out.println(sb);
		sb.delete(12,24);
		System.out.println(sb);
		sb.replace(7,12,"Poori");
		System.out.println(sb);
	}

}

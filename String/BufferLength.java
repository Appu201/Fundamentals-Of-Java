package String;

public class BufferLength {
	public static void main(String[] args) {
		String st="I like Pizza";
		StringBuffer sb=new StringBuffer();
		System.out.println(sb.capacity());
		System.out.println(sb.length());
		sb.append(st);
		System.out.println(sb.capacity());
		System.out.println(sb.length());
	}
}

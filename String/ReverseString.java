package String;

public class ReverseString {
	public static void main(String[] args) {
		String st1="Iris";
		int n=st1.length();
		for(int i=n-1;i>=0;i--) {
			System.out.print(st1.charAt(i));
		}
	}
}
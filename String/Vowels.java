package String;

public class Vowels {
	public static void main(String[] args) {
		String st1="Iris";
		int n=st1.length();
		for(int i=0;i<n;i++) {
			if(st1.charAt(i)=='a'||st1.charAt(i)=='e'||st1.charAt(i)=='i'||st1.charAt(i)=='o'||st1.charAt(i)=='u'||st1.charAt(i)=='A'||st1.charAt(i)=='E'||st1.charAt(i)=='I'||st1.charAt(i)=='O'||st1.charAt(i)=='U') {
			System.out.print(st1.charAt(i));
		}
	}
  }
} 
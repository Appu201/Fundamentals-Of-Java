package String;

public class FrequencyOfaChar {
	public static void main(String[] args) {
		String st1="I love Pizza.";
		int n=st1.length();
		int count=0;
		for(int i=0;i<n-1;i++) {
			if(st1.charAt(i)=='z') {
				count++;
			}
		}
		System.out.println(count);
	}
}
          




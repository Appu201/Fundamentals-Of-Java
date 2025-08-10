package String;

public class Reverse2 {
	public static void main(String[] args) {
		String st="Iris";
		String res="";
		for(int i=0;i<st.length();i++) {
			char ch=st.charAt(i);
			res=ch+res;
		}
		System.out.println(res);
	}
}
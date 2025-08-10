package Methods;

public class Equals {
	public static void main(String[] args) {
		String st1="Iris";
		String st2=new String ("Iris");
		char ch[]=new char[] {'I','r','i','s'};
		String st3=new String(ch);
		String st4="Iris";
		String st5=new String("Iris");
		System.out.println(st1.equals(st2));
		
	}

}

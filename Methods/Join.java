package Methods;

public class Join {
	public static void main(String[] args) {
		String st="I like Pizza.";
		String atArr[]=st.split(" ");
		String st1=String.join(" ",atArr);
		System.out.println(st1);
	}
}

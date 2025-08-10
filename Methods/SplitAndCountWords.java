package Methods;

public class SplitAndCountWords {
	public static void main(String[] args) {
		String st1="I like Pizza.";
		char arr[]=st1.toCharArray();
		String stArr[]=st1.split("Pizza");
		String stArr1[]=st1.split(" ");
		System.out.println(stArr.length);
		System.out.println(stArr1[0]);
		System.out.println(stArr[0]);
		System.out.println(arr[0]);
	}
}

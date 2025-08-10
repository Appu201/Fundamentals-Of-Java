package String;
public class FreqOfAllCharWithCap {
public static void main(String[] args) {
		String st="Pizza is THE best! ";
		int arr[]=new int[128];
		for(char ch:st.toCharArray()) {
			arr[ch]++;
		}
		//capital
		for(int i='A';i<'Z';i++) {
			if(arr[i]!=0)
				System.out.println((char)(i)+" : "+arr[i]);
		}
		//Small
		for(int i='a';i<'z';i++) {
			if(arr[i]!=0)
				System.out.println((char)(i)+" : "+arr[i]);
		}
		// Numeric
		for(int i='0';i<'9';i++) {
			if(arr[i]!=0)
				System.out.println((char)(i)+" : "+arr[i]);
		}
		
}
}
package String;
public class Binary {
	String bin(int num) {
		 String res=" ";
		while(num>0) {
			res=(num%2)+res;
		num=num/2;
	}
	return res;
  }
public static void main(String[] args) {
	Binary n=new Binary();
	String res=n.bin(21);
	System.out.println(res);
}	
}
package WhileLoop;
import java.util.*;
public class Ascending {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number:");
		int n=sc.nextInt();
		int i=1;
		while(i<=n) {
			System.out.println(++i +"");
		}
		sc.close();
		}

	}

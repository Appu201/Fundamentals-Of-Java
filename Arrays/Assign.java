package Arrays;
import java.util.Arrays;
import java.util.Scanner;
public class Assign {
    public static void main(String[]args) {
    	String row0[]= {"Aparajithaa","Dhivya","Anoshika"};
    	System.out.println(Arrays.toString(row0));
    	//user input array
    	String row1[]=new String[3];
    	Scanner sc=new Scanner(System.in);
    	System.out.println("Enter person name: ");
    	for(int i=0;i<row1.length;i++) {
    		row1[i]=sc.nextLine();
    	}
    	System.out.println(row1[2]);
    }
}

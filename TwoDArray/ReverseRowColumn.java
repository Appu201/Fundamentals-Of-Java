package TwoDArray;

import java.util.Scanner;

public class ReverseRowColumn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String arr[][]= {{"Aparajithaa","Lakshana"},
        		{"Hemalakshmi","Priyadharshini"},
        		{"Gopica","Sivapriya"}};
        for(int col=0;col<arr[col].length;col++) {
        	for(int row=0;row<arr.length;row++){
        		System.out.println(arr[row][col]+" ");
        	}
        }
     }
}
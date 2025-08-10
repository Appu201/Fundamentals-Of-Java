package NestedLooping;
import java.util.Scanner;

public class Label {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        labelBreak:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if(i == 2 && j == 3) {
                    break labelBreak; 
                }
                System.out.println(i+""+j+"");
            }
            System.out.println();
        }
        System.out.println("hello");
    }
}

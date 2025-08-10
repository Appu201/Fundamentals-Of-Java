package NestedLooping;
import java.util.Scanner;
public class ContinueTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number to Break : ");
        int n = sc.nextInt();
        int i = 1, sum = 0;
        while (i < 10) {
            if (i == n) {
                break;
            }
            if (i % 2 != 0) {
                i++; 
                continue;
            }
            System.out.println(i + "");
            i++;
        }
    }
}

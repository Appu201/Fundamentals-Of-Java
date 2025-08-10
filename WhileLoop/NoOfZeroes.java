package WhileLoop;
import java.util.Scanner;
public class NoOfZeroes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int n = sc.nextInt();
        int product = 1;
        int zeroCount = 0;
        if (n == 0) {
            zeroCount = 1;
        } else {
            while (n > 0) {
                int temp = n % 10;
                if (temp != 0) {
                    product *= temp;
                } else {
                    zeroCount++;
                }
                n /= 10;
            }
        }
        System.out.println("Product of non-zero digits: " + product);
        System.out.println("Number of occurrences of zero: " + zeroCount);
        sc.close();
    }
}

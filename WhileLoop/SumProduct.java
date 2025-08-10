package WhileLoop;
import java.util.*;
public class SumProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int n = sc.nextInt();
        long product = 1, sum = 0; // Changed product to long
        int i = 1;
        while (i <= n) {
            if (i % 2 == 0) {
                sum += i;
                product *= i;
            }
            i++;
        }
        System.out.println("Sum of even numbers: " + sum);
        System.out.println("Product of even numbers: " + product);
        sc.close();
    }
}

package WhileLoop;
import java.util.*;
public class SumOfEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int n = sc.nextInt();
        int i = 2, sum = 0;
        while(i<=n){
            if(i%2==0){
                System.out.println(i);
                sum+=i;
            }
            i++;
        }
        System.out.println("Sum of even numbers: "+sum);
        sc.close();
    }
}

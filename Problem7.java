//7.Sum of first N natural numbers
package Solution;
import java.util.Scanner;
public class Problem7 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = sc.nextInt();
        int sum = 0;
        int sub = 0;
        BigInteger mul = BigInteger.ONE;
    
        for(int i = n; i <= 100; i++){
            sum += i;
            sub -= i;
            mul *= i;
           
        }
        System.out.println("Sum of first " + n + " natural numbers: " + sum);
        System.out.println("Sub of first " + n + " natural numbers: " + sub);
        System.out.println("Mul of first " + n + " natural numbers: " + mul);

    sc.close();
    }
}

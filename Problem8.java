//8.Calculate factorial of a number.
package Solution;

import java.math.BigInteger;
import java.util.Scanner;
public class Problem8 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = sc.nextInt();
        
        BigInteger mul = BigInteger.ONE;
        for(int i = n; i >=1; i--){
            mul = mul.multiply(BigInteger.valueOf(i));
        }
        System.out.println("Display the factorial value " + n + " is :  " + mul);
        sc.close();
    }}

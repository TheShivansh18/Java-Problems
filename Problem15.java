//Fibonnaci Series up to N Number
package Solution;

import java.util.Scanner;

public class Problem15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number upto You Want Fibonacci series: ");
        int n = sc.nextInt();
 
   
    long a = 0;
    long b = 1;
    System.out.print("The Fibonacci Series = " + a + ", " + b);

    for(int i = 2; i < n; i++){
    long c = a + b;
    a = b;
    b = c;
    
    System.out.println(  ", " + c); }
    sc.close();
}
}
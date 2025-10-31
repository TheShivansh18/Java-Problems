//14.Find sum of digits of a number.
package Solution;


import java.util.Scanner;

public class Problem13 {
    public static void main(String [] args){
        Scanner sc = new Scanner( System.in);
        System.out.println("Enter the digits : ");
        int n = sc.nextInt();
        int sum = 0;
        while(n > 0){
             int digit = n % 10;
            sum = sum + digit;
            n = n / 10;

        }
        System.out.println("THe Sum of Entered Digits :" + sum);
        sc.close();

        }
    }
    


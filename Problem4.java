//4.Check if a number is even or odd.
package Solution;

import java.util.Scanner;

public class Problem4 {
    public static void main (String [] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the Number");
        int n1 = sc.nextInt();
        if(n1 % 2 == 0){
            System.out.println("Number is even " + n1);
        }
            else{
                  System.out.println("Number is odd " + n1);
            }
        
        sc.close();
    }
}

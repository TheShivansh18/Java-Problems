// Check Armstrong Number
package Solution;

import java.util.Scanner;


public class Problem14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number : ");
        int n = sc.nextInt();
        int tempCount = n;
        int count = 0;
        int value = 0;
        int temp = n;
        while(tempCount > 0){
            count++;
            tempCount /= 10;
        }
        while( n > 0){
            int digit = n % 10;
          
            value = value + (int)Math.pow(digit, count);
            n = n / 10;


        }
        if ( value == temp)
            System.out.println("Entered Number is Armstrong: ");
            
        else
        System.out.println("Error !" +"Entered Number is Not Armstrong :");
        sc.close();

    }
    
}

//Sum of all even number up to N.
package Solution;

import java.util.Scanner;

public class Problem19 {
     
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many numbers : ");
        int n = sc.nextInt();
        int sum = 0;
      
        for (int i = 1; i <= n; i++) {
           
        if(i % 2 == 0){
            sum += i;
      
            }}
            System.out.println("Sum of all even numbers entered : " + sum);
        
        sc.close();
    }}

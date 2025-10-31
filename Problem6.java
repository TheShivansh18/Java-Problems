 //6.Print the first N natural numbers in reverse.
package Solution;

import java.util.Scanner;
public class Problem6 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = sc.nextInt();
        for(int i = n; i >= 0; i--){
            System.out.println(i);
        }
    sc.close();
    }
}


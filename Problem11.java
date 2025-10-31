//12.Check if a number is a palindrome.
package Solution;
import java.util.Scanner;
public class Problem11 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number: ");
        int n = sc.nextInt();
        int n1 = n;
        int rev = 0;
        while(n > 0){
            int digit = n % 10;
            rev = rev*10 + digit;
            n = n/10;
        }
        if(rev == n1){

        System.out.println("Entered Number is Pallindrome: " + n1);}
        else
        System.out.println("Entered Number is not Pallindrome");
        sc.close();
    }
    
}

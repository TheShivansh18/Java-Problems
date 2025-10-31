// Check Whether the Character is a vowel or consonant.
package Solution;

import java.util.Scanner;

public class Problem20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Character: ");
        char ch = sc.next().charAt(0);
        ch = Character.toLowerCase(ch);
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
            System.out.println("Entered Character is vowel");
            

        }
        else{
            System.out.println("Entered Character is consonant");
        }
        sc.close();

    }
    
}

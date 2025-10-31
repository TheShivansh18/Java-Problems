package Solution;
//2.Swap two numbers without a temporary variable.
import java.util.Scanner;
public class Problem2 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first Number");
        int n1 = sc.nextInt();
        System.out.println("Enter the second Number");
        int n2 = sc.nextInt();
       
n1 = n1 + n2;
n2 = n1 - n2;
n1 = n1 - n2;

System.out.println("After Swapping");
System.out.println("First number :"  +  n1);
        System.out.println("Second number :"  +  n2);
        sc.close();
    }
    
}

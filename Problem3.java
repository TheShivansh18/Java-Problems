//3.Find the largest of three numbers.
package Solution;
import java.util.Scanner;
public class Problem3 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first Number");
        int n1 = sc.nextInt();
        System.out.println("Enter the second Number");
        int n2 = sc.nextInt();
        System.out.println("Enter the third Number");
        int n3 = sc.nextInt();
        int max = Math.max(n1, Math.max ( n2 ,n3));
       

        System.out.println("The maximum number :"  +  max);
          int min = Math.min(n1, Math.min ( n2 ,n3));
        System.out.println("The minmum number :"  +  min);
        sc.close();
    }}
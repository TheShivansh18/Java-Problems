//5.Print numbers from 1 to N.
package Solution;
import java.util.Scanner;
public class Problem5 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = sc.nextInt();
        for(int i = n; i <= 100; i++){
            System.out.println("The increasing order of number" + i);
        }
    sc.close();
    }
}

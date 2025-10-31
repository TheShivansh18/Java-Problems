//9.Check if a number is prime.

package Solution;
import java.util.Scanner;
public class Problem9 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();
         boolean isPrime = true;
        if(n <= 1){
            System.out.println("Error" +" Entered number is not Prime Number");
        } else{
           for(int i = 2; i*i <=n; i++){
            if (n %i == 0){
                 isPrime= false;
                break;
            }
        }


        
        if(isPrime)   
        System.out.println("Entered Number is Prime Number");



        else
             System.out.println("Error" +"Entered number is not Prime Number");
          
        }

        sc.close();

    
    
}}

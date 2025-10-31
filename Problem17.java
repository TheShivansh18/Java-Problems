//LCM of the Given Number
package Solution;

import java.util.Scanner;

public class Problem17 {
        public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many numbers : ");
        int n = sc.nextInt(); 
        int [] arr = new int[n];
         int r = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("Enter the Number " + ( i + 1) + ": ");
        arr[i] = sc.nextInt();}
        int lcm = arr[0];
        for (int i = 1; i < n; i++) {
            lcm = (lcm * arr[i]) / gcd(lcm, arr[i]);
  
   
}
System.out.println("The LCM of Number is : " + lcm);
sc.close();



    }
}

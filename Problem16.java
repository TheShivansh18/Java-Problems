//Find the GCD of Two Number;
package Solution;

import java.util.Scanner;

public class Problem16 {
    public static int findGCD(int a, int b) {
    while (b != 0) {
        int temp = b;
        b = a % b;
        a = temp;
    }
    return a;
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
System.out.print("Enter how many numbers: ");
int n = sc.nextInt();

int[] arr = new int[n];
for (int i = 0; i < n; i++) {
    System.out.print("Enter number " + (i + 1) + ": ");
    arr[i] = sc.nextInt();
}


int gcd = arr[0];
for (int i = 1; i < n; i++) {
    gcd = findGCD(gcd, arr[i]);
}


        System.out.println("The GCD OF Numbers are : " + gcd);
        sc.close();
    }
    
}

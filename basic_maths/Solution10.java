package basic_maths;

import java.util.Scanner;

/**
 * Factorial of a given number
 * Solution10
 */
public class Solution10 {
    
    public int factorial(int n) {
        if (n == 0)
            return 1;
        int lFactorial = 1;
        for (int i = 1; i <= n; i++) {
            lFactorial *= i;
        }
        return lFactorial;
    }

    public static void main(String[] args) {
        Solution10 lSolution10 = new Solution10();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
            System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            System.out.println(lSolution10.factorial(n));
        }
    }
}

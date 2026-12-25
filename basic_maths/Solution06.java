package basic_maths;

import java.util.Scanner;

/**
 * Check for Prime Number
 * Solution06
 */
public class Solution06 {
    public boolean isPrime(int n) {
        if (n == 1)
            return true;
        int lCount = 0;
        for (int i = 1; i*i <= n; i++) {
            if (n % i == 0) {
                lCount++;
                if (n / i != i) {
                    lCount++;
                }
            }
        }
        return (lCount == 2);
    }

    public static void main(String[] args) {
        Solution06 lSolution06 = new Solution06();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
             System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            System.out.println(lSolution06.isPrime(n));
        }
    }
}

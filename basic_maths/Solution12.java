package basic_maths;

import java.util.Scanner;

/**
 * Count of Prime Numbers till N
 * Solution12
 */
public class Solution12 {

    public int primeUptoN(int n) {
        int lTotalCount = 0;
        for (int i = 1; i <= n; i++) {
            if (isPrime(i))
                lTotalCount++;
        }
        return lTotalCount;
    }

    public boolean isPrime(int i) {
        int lCount = 0;
        for (int j = 1; j*j <= i; j++) {
            if (i % j == 0) {
                lCount++;
                if (i / j != j) {
                    lCount++;
                }
            }
        }
        return (lCount == 2);
    }

    public static void main(String[] args) {
        Solution12 lSolution12 = new Solution12();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
            System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            System.out.println(lSolution12.primeUptoN(n));
        }
    }
}

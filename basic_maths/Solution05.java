package basic_maths;

import java.util.Scanner;

/**
 * Divisors of a Number
 * Solution05
 */
public class Solution05 {
    public int[] divisors(int n) {
        int lDivisorCount = 0;
        for (int i = 1; i <= n ; i++) {
            if (n % i == 0)
                lDivisorCount++;
        }
        int[] lDivisors = new int[lDivisorCount];
        int lIndex = 0;
        for (int i = 1; i <= n ; i++) {
            if (n % i == 0) {
                lDivisors[lIndex] = i;
                lIndex++;
            } 
        }
        return lDivisors;
    }

    public static void main(String[] args) {
        Solution05 lSolution05 = new Solution05();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
             System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            for (int divisors : lSolution05.divisors(n)) {
                System.out.print(divisors+ " ");
            };
        }
    }
}

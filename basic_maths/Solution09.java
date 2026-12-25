package basic_maths;

import java.util.Scanner;

/**
 * Return the Largest Digit in a Number
 * Solution09
 */
public class Solution09 {
    
    public int largestDigit(int n) {
        int lLargest = 0;
        while (n > 0) {
            int lDigit = n % 10;
            if (lLargest < lDigit)
                lLargest = lDigit;
            n = n / 10;
        }
        return lLargest;
    }

    public static void main(String[] args) {
        Solution09 lSolution09 = new Solution09();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
            System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            System.out.println(lSolution09.largestDigit(n));
        }
    }
}

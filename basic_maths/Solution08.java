package basic_maths;

import java.util.Scanner;

/**
 * Count number of odd digits in a number
 * Solution08
 */
public class Solution08 {

    public int countOddDigit(int n) {
        int lCount = 0;
        while (n > 0) {
            int lDigit = n % 10;
            n = n / 10;
            //System.out.println("lDigit:: "+lDigit);
            if (lDigit % 2 != 0)
                lCount++;
        }
        return lCount;
    }

    public static void main(String[] args) {
        Solution08 lSolution08 = new Solution08();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
            System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            System.out.println(lSolution08.countOddDigit(n));
        }
    }
}

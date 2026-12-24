package basic_maths;

import java.util.Scanner;

/**
 * Count all Digits of a Number
 * Solution01
 */
public class Solution01 {
    public int countDigit(int n) {
        if (n == 0)
            return 1;
        int lDigit = 0;
        while(n > 0) {
            //System.out.println("n :: "+n);
            n = n / 10;
            lDigit++;
        }
        return  lDigit;
    }

    public int countDigit1(int n) {
        int lDigit = (int) Math.log10(n) + 1;
        return  lDigit;
    }

    public static void main(String[] args) {
        Solution01 lSolution01 = new Solution01();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
             System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            System.out.println(String.format("There is only %s digit in %s.", 
            lSolution01.countDigit1(n), n));
        }
    }

}

package basic_maths;

import java.util.Scanner;

/**
 * Palindrome Number
 * Solution03
 */
public class Solution03 {
    public boolean isPalindrome(int x) {
        if (x == 0)
            return true;
        int lRevDigit = 0;
        int lOrgn = x;
        while(x != 0) { //(x > 0) for positive values 
            int lDigit = x % 10;
            if (lRevDigit > Integer.MAX_VALUE / 10 || (lRevDigit == Integer.MAX_VALUE / 10 && lDigit > 7))
                return  false;
            if (lRevDigit < Integer.MIN_VALUE / 10 || (lRevDigit == Integer.MIN_VALUE / 10 && lDigit < -8))
                return  false;
            lRevDigit = lRevDigit * 10 + lDigit;
            x = x / 10;
        }
        return (lOrgn == lRevDigit);
    }

    public static void main(String[] args) {
        Solution03 lSolution03 = new Solution03();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
             System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            System.out.println(lSolution03.isPalindrome(n));
        }
    }
}

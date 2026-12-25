package basic_maths;

import java.util.Scanner;

/**
 * Reverse a number
 * Solution02
 */
public class Solution02 {

    public int reverse(int x) {
        if (x == 0)
            return 0;
        int lRevDigit = 0;
        while(x != 0) { //(x > 0) for positive values 
            int lDigit = x % 10;

            if (lRevDigit > Integer.MAX_VALUE / 10 || (lRevDigit == Integer.MAX_VALUE / 10 && lDigit > 7))
                return  0;
            if (lRevDigit < Integer.MIN_VALUE / 10 || (lRevDigit == Integer.MIN_VALUE / 10 && lDigit < -8))
                return  0;
            //System.out.println("lDigit :: "+lDigit);
            lRevDigit = lRevDigit * 10 + lDigit;
            x = x / 10; 
        }
        return lRevDigit;
    }

    public static void main(String[] args) {
        Solution02 lSolution02 = new Solution02();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
             System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            System.out.println(lSolution02.reverse(n));
        }
    }
}

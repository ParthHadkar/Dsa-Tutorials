package basic_maths;

import java.util.Scanner;

/**
 * Check if the Number is Armstrong
 * Solution04
 */
public class Solution04 {
    public boolean isArmstrong(int n) {
        if (n == 0)
            return true;
        int lSum = 0;
        int lOrgn = n;
        int lDigit = 0;
        while(n > 0) {  
            n = n / 10;
            lDigit++;
        }
        n = lOrgn;
        while(n > 0) {  
            int lLastDigit = n % 10;
            lSum += (int) Math.pow(lLastDigit, lDigit);
            n = n / 10;
        }
        return (lOrgn == lSum);
    }

    public static void main(String[] args) {
        Solution04 lSolution04 = new Solution04();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
             System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            System.out.println(lSolution04.isArmstrong(n));
        }
    }
}

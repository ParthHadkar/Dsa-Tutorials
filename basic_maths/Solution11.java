package basic_maths;

import java.util.Scanner;

/**
 * Check for Perfect Number
 * Solution11
 */
public class Solution11 {
    
    public boolean isPerfect(int n) {
        if (n == 1)
            return false;
        int lSum = 0;
        int lOrgN = n;
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                lSum += i;
                //System.out.println("i:: "+i);
                if (n / i != i && n != n / i) {
                    //System.out.println("(n / i):: "+ (n / i));
                    lSum += (n / i);
                }
            }
        }
        return (lSum == lOrgN);
    }

    public static void main(String[] args) {
        Solution11 lSolution11 = new Solution11();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
            System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            System.out.println(lSolution11.isPerfect(n));
        }
    }

}

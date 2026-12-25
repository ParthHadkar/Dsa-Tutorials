package basic_maths;

import java.util.Scanner;
/**
 * LCM of two numbers
 * Solution13
 */
public class Solution13 {
    
    public int LCM(int n1, int n2) {
        int lHighest = Math.max(n1, n2);
        int lLowest = Math.min(n1, n2);
        
        int lCandidate = lHighest;

        while (lCandidate % lLowest != 0) {
            lCandidate += lHighest;
        }
        return lCandidate;
    }

    public int LCM1(int n1, int n2) {
        int GCD = GCD(n1, n2);
        return (n1 / GCD) * n2;
    }

    public int GCD(int n1, int n2) {
        while( n1 > 0 && n2 > 0) { //Euclidean Algorithm
            if (n1 > n2)
                n1 = n1 % n2;
            else
                n2 = n2 % n1;
        }
        if (n1 == 0)
            return n2;
        return n1;
    }

    public static void main(String[] args) {
        Solution13 lSolution13 = new Solution13();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
            System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            System.out.println("Enter the n1:");
            int n1 = lScanner.nextInt();
            System.out.println(lSolution13.LCM1(n, n1));
        }
    }

}

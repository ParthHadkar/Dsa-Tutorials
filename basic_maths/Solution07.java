package basic_maths;

import java.util.Scanner;

/**
 *  GCD /HCF of Two Numbers
 * Solution07
 */
public class Solution07 {
    
    public int GCD(int n1, int n2) {
        int lGCD = 0;
        int lLowest = Math.min(n1, n2);
        for (int i = lLowest; i > 0; i--) {
            if (n1 % i == 0 && n2 % i == 0){
                lGCD = i;
                break;
            }
        }
        return lGCD;
    }

    public int GCD1(int n1, int n2) {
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
        Solution07 lSolution07 = new Solution07();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
            System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            System.out.println("Enter the n1:");
            int n1 = lScanner.nextInt();
            System.out.println(lSolution07.GCD1(n, n1));
        }
    }
}

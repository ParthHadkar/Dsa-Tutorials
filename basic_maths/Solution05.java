package basic_maths;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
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

    public int[] divisors1(int n) {
        int lDivisorCount = 0;
        for (int i = 1; i <= Math.sqrt(n) ; i++) {
            if (n % i == 0) {
                lDivisorCount++;
                if ((n / i) != i)
                    lDivisorCount++;
            }
        }
        int[] lDivisors = new int[lDivisorCount];
        int lIndex = 0;
        for (int i = 1; i <= Math.sqrt(n) ; i++) {
            if (n % i == 0) {
                lDivisors[lIndex] = i;
                lIndex++;
                if (n / i != i) {
                    lDivisors[lIndex] = n / i;
                    lIndex++;
                }
            }
             
        }
        return lDivisors;
    }

    public int[] divisors2(int n) {
        List<Integer> lDivisors = new ArrayList<>();
        for (int i = 1; i*i <= n ; i++) { //Math.sqrt(n)
            if (n % i == 0) {
                lDivisors.add(i);
                if (n / i != i) {
                    lDivisors.add(n / i);
                }
            }             
        }
        lDivisors.sort(Comparator.naturalOrder());
        return lDivisors.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        Solution05 lSolution05 = new Solution05();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
             System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            for (int divisors : lSolution05.divisors2(n)) {
                System.out.print(divisors+ " ");
            };
        }
    }
}

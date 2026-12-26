import java.util.Arrays;
import java.util.Scanner;

/**
 * Count of odd numbers in Array
 * Solution02
 */
public class Solution02 {
    
    public int countOdd(int[] arr, int n) {
      int lCount = 0; 
      for (int i = 0; i < n; i++) {
        if (arr[i] % 2 != 0) {
          lCount++;
        }
      }
      return lCount;
    }

    public static void main(String[] args) {
        Solution02 lSolution02 = new Solution02();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
            System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            System.out.println("Enter the array elements:");
            String e = lScanner.next();
            int[] a = Arrays.stream(e.split(",")).mapToInt(Integer::parseInt).toArray();
            System.out.println(lSolution02.countOdd(a, n));
        }
    }
}

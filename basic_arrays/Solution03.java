import java.util.Arrays;
import java.util.Scanner;

/**
 * Check if the Array is Sorted I
 * Solution03
 */
public class Solution03 {
    
    boolean arraySortedOrNot(int[] arr, int n) {
      for (int i = 0; i < n - 1; i++) {
        for (int j = i+1; j < n; j++) {
            if (arr[i] > arr[j])
                return false;
        }
      } 
      return true;
    }

    public static void main(String[] args) {
        Solution03 lSolution03 = new Solution03();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
            System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            System.out.println("Enter the array elements:");
            String e = lScanner.next();
            int[] a = Arrays.stream(e.split(",")).mapToInt(Integer::parseInt).toArray();
            System.out.println(lSolution03.arraySortedOrNot(a, n));
        }
    }
}

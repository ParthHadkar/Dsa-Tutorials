import java.util.Arrays;
import java.util.Scanner;

/**
 * Sum of Array Elements
 * Solution01
 */
public class Solution01 {
    
    public  int sum(int arr[], int n) {
      int lSum = 0;
      for (int i = 0; i < n; i++) {
        lSum += arr[i];
      }
      return lSum;
    }

    public  int sum1(int arr[], int n) {
      int lSum = 0;
      for (int val : arr) {
        lSum += val;
      }
      return lSum;
    }

    public static void main(String[] args) {
        Solution01 lSolution01 = new Solution01();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
            System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            System.out.println("Enter the array elements:");
            String e = lScanner.next();
            int[] a = Arrays.stream(e.split(",")).mapToInt(Integer::parseInt).toArray();
            System.out.println(lSolution01.sum1(a, n));
        }
    }
}

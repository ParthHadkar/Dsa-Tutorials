import java.util.Arrays;
import java.util.Scanner;

/**
 * Reverse an array
 * Solution03
 */
public class Solution04 {
    
    public void reverse(int[] arr, int n) {
      for (int i = 0; i < n / 2; i++) {
        int lTemp = arr[i];
        arr[i] = arr[n - i - 1];
        arr[n - i - 1] = lTemp;
      } 
    }

    public void reverse1(int[] arr, int n) {
      int lFirst = 0, lLast = n - 1;
      while (lFirst < lLast) {
        int lTemp = arr[lFirst];
        arr[lFirst] = arr[lLast];
        arr[lLast] = lTemp;
        lFirst++;
        lLast--;
      }
    }

    public static void main(String[] args) {
        Solution04 lSolution04 = new Solution04();
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
            System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            System.out.println("Enter the array elements:");
            String e = lScanner.next();
            int[] a = Arrays.stream(e.split(",")).mapToInt(Integer::parseInt).toArray();
            lSolution04.reverse1(a, n);
            for (int data : a) {
                System.out.print(data+ " ");
            };
        }
    }
}

package basic_hashing;

import java.io.File;
import java.util.Scanner;


/**
 * Basic Hashing
 * Hashing
 */
public class Hashing {
    
    public void hashing(int n, Scanner pScanner) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = pScanner.nextInt();
        }

        // create a hash of array
        int[] hash = new int[13];
        for (int i = 0; i < n; i++) {
            hash[arr[i]] += 1;
        }

        int q = pScanner.nextInt();
        while (q-- > 0) {
            int lNum = pScanner.nextInt();
            System.out.println(lNum +" :: "+ hash[lNum]);
        }
    }

    public static void main(String[] args) throws Exception {
        Hashing lHashing = new Hashing();
        File lFile = new File("basic_hashing/input01.txt");
        Scanner lScanner = new Scanner(lFile);
        int n = lScanner.nextInt();
        lHashing.hashing(n, lScanner);
    }

}

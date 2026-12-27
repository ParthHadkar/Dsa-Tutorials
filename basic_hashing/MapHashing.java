package basic_hashing;

import java.io.File;
import java.security.KeyStore.Entry;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Map Hashing
 * MapHashing
 */
public class MapHashing {

    public void hashing(int n, Scanner pScanner) {
        int[] arr = new int[n];
        Map<Integer, Integer> lHashMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            arr[i] = pScanner.nextInt();
            lHashMap.put(arr[i], lHashMap.getOrDefault(arr[i], 0) + 1);
        }
        // pre compute (hash)
        /*Map<Integer, Integer> lHashMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            lHashMap.put(arr[i], lHashMap.getOrDefault(arr[i], 0) + 1);
        }*/

        /*for (Map.Entry<Integer, Integer> lEntry :lHashMap.entrySet()) {
            System.out.println(lEntry.getKey() + " :: " + lEntry.getValue());
        }*/
        int q = pScanner.nextInt();
        while (q-- > 0) {
            int lNum = pScanner.nextInt();
            System.out.println(lNum+" :: "+lHashMap.getOrDefault(lNum, 0));
        }
    }
    public static void main(String[] args) throws Exception {
        MapHashing lMapHashing = new MapHashing();
        File lFile = new File("basic_hashing/input03.txt");
        Scanner lScanner = new Scanner(lFile);
        int n = lScanner.nextInt();
        lMapHashing.hashing(n, lScanner);
    }
}

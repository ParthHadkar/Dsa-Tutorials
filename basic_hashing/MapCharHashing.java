package basic_hashing;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


/**
 * MapCharacter Hashing
 * MapCharHashing
 */
public class MapCharHashing {
    
    public void hashing(String pStr, Scanner pScanner) {
        Map<Character,Integer> lHashMap = new HashMap<>();
        for (int i = 0; i < pStr.length(); i++) {
             lHashMap.put(pStr.charAt(i), lHashMap.getOrDefault(pStr.charAt(i), 0) + 1);
        }

        int n = pScanner.nextInt();
        while (n-- > 0) {
            char lChar = pScanner.next().charAt(0);
            System.out.println(lChar +" :: "+ lHashMap.getOrDefault(lChar, 0));
        }
        
    }

    public static void main(String[] args) throws Exception {
        MapCharHashing lMapCharHashing = new MapCharHashing();
        File lFile = new File("basic_hashing/input04.txt");
        Scanner lScanner = new Scanner(lFile);
        String lStr = lScanner.next();
        lMapCharHashing.hashing(lStr, lScanner);
    }

}

package basic_hashing;

import java.io.File;
import java.util.Scanner;


/**
 * Character Hashing
 * CharHashing
 */
public class CharHashing {
    
    public void hashing(String pStr, Scanner pScanner) {
        int[] hash = new int[26];// for upper chase 256 char
        for (int i = 0; i < pStr.length(); i++) {
            hash[pStr.charAt(i) - 'a']++;// for upper case pStr.charAt(i)
        }

        int n = pScanner.nextInt();
        while (n-- > 0) {
            char lChar = pScanner.next().charAt(0);
            System.out.println(lChar +" :: "+ hash[lChar - 'a']);// for upper case pStr.charAt(i)
        }
        
    }

    public static void main(String[] args) throws Exception {
        CharHashing lCharHashing = new CharHashing();
        File lFile = new File("basic_hashing/input02.txt");
        Scanner lScanner = new Scanner(lFile);
        String lStr = lScanner.next();
        lCharHashing.hashing(lStr, lScanner);
    }

}

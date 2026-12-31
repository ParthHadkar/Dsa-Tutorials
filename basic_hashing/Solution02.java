package basic_hashing;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Second Highest Occurring Element
 * Solution02
 */
public class Solution02 {

    public int secondMostFrequentElement(int[] nums) {
        if (nums == null || nums.length == 0)
            return -1;
        Map<Integer, Integer> lFrequencyMap =  new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int lFrequency =  lFrequencyMap.getOrDefault(nums[i], 0) + 1;
            lFrequencyMap.put(nums[i], lFrequency);
        }
        int lHighestFrequency = 0;
        int lSecondHighestFrequency = 0;
        int lHighestNum = -1;
        int lSecondHighestNum = -1;
        for (Map.Entry<Integer, Integer> lEntry : lFrequencyMap.entrySet()) {
            int lNum = lEntry.getKey();
            int lFrequency = lEntry.getValue();
            if (lFrequency > lHighestFrequency) {
                lSecondHighestFrequency = lHighestFrequency;
                lSecondHighestNum = lHighestNum;
                lHighestFrequency = lFrequency;
                lHighestNum = lNum;
            }
            else if (lFrequency == lHighestFrequency) {
                lHighestNum = Math.min(lNum, lHighestNum);
            }
            else if (lFrequency > lSecondHighestFrequency) {
                lSecondHighestFrequency = lFrequency;
                lSecondHighestNum = lNum;
            }
            else if (lFrequency == lSecondHighestFrequency) {
                lSecondHighestNum = Math.min(lNum, lSecondHighestNum);
            }
        }
        return lSecondHighestNum;
    }

    public static void main(String[] args) throws Exception {
        Solution02 lSolution02 = new Solution02();
        File lFile = new File("basic_hashing/input06.txt");
        Scanner lScanner = new Scanner(lFile);
        String n = lScanner.next();
        int[] arr = Arrays.stream(n.split(",")).mapToInt(Integer::parseInt).toArray();
        System.out.println(lSolution02.secondMostFrequentElement(arr));
    }
}

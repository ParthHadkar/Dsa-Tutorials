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
        int lHighestFrequency = 0;
        int lHighestNum = nums[0];
        int lSecondHighestFrequency = 0;
        int lSecondHighestNum = 0;
        Map<Integer, Integer> lFrequencyMap =  new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int lFrequency =  lFrequencyMap.getOrDefault(nums[i], 0) + 1;
            System.out.println(lFrequency +" "+nums[i]);
            lFrequencyMap.put(nums[i], lFrequency);
            if (lFrequency > lHighestFrequency) {
                lHighestFrequency = lFrequency;
                lHighestNum = nums[i];
            }
            else if (lFrequency == lHighestFrequency) {
                lHighestNum = Math.min(nums[i], lHighestNum);
            }
            else if (lFrequency > lSecondHighestFrequency) {
                lSecondHighestFrequency = lFrequency;
                lSecondHighestNum = nums[i];

            }
             else if (lFrequency == lSecondHighestFrequency) {
                lSecondHighestNum = Math.min(nums[i], lSecondHighestNum);
            }
        }
        return lSecondHighestNum;
    }

    public int secondMostFrequentElement1(int[] nums) {
        if (nums == null || nums.length == 0)
            return -1;
        Map<Integer, Integer> lFrequencyMap =  new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int lFrequency =  lFrequencyMap.getOrDefault(nums[i], 0) + 1;
            lFrequencyMap.put(nums[i], lFrequency);
        }
        int lHighestFrequency = 0;
        int lHighestNum = nums[0];
        int lSecondHighestFrequency = 0;
        int lSecondHighestNum = nums[0];
        for (Map.Entry<Integer, Integer> lEntry : lFrequencyMap.entrySet()) {
            int lFrequency = lEntry.getValue();
            if (lFrequency > lHighestFrequency || (lFrequency == lHighestFrequency && lEntry.getKey() < lHighestNum)) {
                lHighestFrequency = lFrequency;
                lHighestNum = lEntry.getKey();
            }
            else if (lFrequency == lHighestFrequency) {
                lHighestNum = Math.min(lEntry.getKey(), lHighestNum);
            }
            else if (lFrequency > lSecondHighestFrequency) {
                lSecondHighestFrequency = lFrequency;
                lSecondHighestNum = lEntry.getKey();
            }
            else if (lFrequency == lSecondHighestFrequency) {
                lSecondHighestNum = Math.min(lEntry.getKey(), lSecondHighestNum);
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

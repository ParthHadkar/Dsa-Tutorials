package basic_hashing;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Highest Occurring Element in an Array
 * Solution01
 */
public class Solution01 {
    
    public int mostFrequentElement(int[] nums) {
        if (nums == null || nums.length == 0)
            return -1;
        int lHighestFrequency = 0;
        int lHighestNum = nums[0];
        Map<Integer, Integer> lFrequencyMap =  new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int lFrequency =  lFrequencyMap.getOrDefault(nums[i], 0) + 1;
            lFrequencyMap.put(nums[i], lFrequency);
            if (lFrequency > lHighestFrequency || (lFrequency == lHighestFrequency && nums[i] < lHighestNum)) {
                lHighestFrequency = lFrequency;
                lHighestNum = nums[i];
            }
        }
        return lHighestNum;
    }
    public int mostFrequentElement1(int[] nums) {
        if (nums == null || nums.length == 0)
            return -1;
        Map<Integer, Integer> lFrequencyMap =  new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int lFrequency =  lFrequencyMap.getOrDefault(nums[i], 0) + 1;
            lFrequencyMap.put(nums[i], lFrequency);
        }
        int lHighestFrequency = 0;
        int lHighestNum = nums[0];
        for (Map.Entry<Integer, Integer> lEntry : lFrequencyMap.entrySet()) {
            int lFrequency = lEntry.getValue();
            if (lFrequency > lHighestFrequency || (lFrequency == lHighestFrequency && lEntry.getKey() < lHighestNum)) {
                lHighestFrequency = lFrequency;
                lHighestNum = lEntry.getKey();
            }
        }
        return lHighestNum;
    }

    public int maxFrequency(int[] nums, int k) {
        if (nums == null || nums.length == 0)
            return -1;
        int lHighestFrequency = 0;
        Arrays.sort(nums);
        for (int i = 0; i < nums.length; i++) {
            int lFrequency = 0;
            int lNum = nums[i];
            int lTotalOperation = 0;
            for (int j = i; j >= 0; j--) {
                int z = nums[j];
                int operation = lNum - z;
                lTotalOperation += operation;
                if (lTotalOperation > k) {
                    break;
                }
                lFrequency++;
                if (lFrequency > lHighestFrequency) {
                    lHighestFrequency = lFrequency;
                }
            }
        }
        return lHighestFrequency;
    }

    public static void main(String[] args) throws Exception {
        Solution01 lSolution01 = new Solution01();
        File lFile = new File("basic_hashing/input05.txt");
        Scanner lScanner = new Scanner(lFile);
        String n = lScanner.next();
        int[] arr = Arrays.stream(n.split(",")).mapToInt(Integer::parseInt).toArray();
        System.out.println(lSolution01.mostFrequentElement(arr));
    }
}

package basic_hashing;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Sum of Highest and Lowest Frequency
 * Solution01
 */
public class Solution03 {
    
    public int sumHighestAndLowestFrequency(int[] nums) {
        if (nums == null || nums.length == 0)
            return -1;
        int lHighestFrequency = 0;
        int lLowerFrequency = 0;
        Map<Integer, Integer> lFrequencyMap =  new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int lFrequency =  lFrequencyMap.getOrDefault(nums[i], 0) + 1;
            lFrequencyMap.put(nums[i], lFrequency);
            if (lFrequency > lHighestFrequency) {
                lHighestFrequency = lFrequency;
            }
            if (lLowerFrequency == 0 || lFrequency < lLowerFrequency) {
                lLowerFrequency = lFrequency;
            }
        }
        return (lHighestFrequency + lLowerFrequency);
    }
    public int sumHighestAndLowestFrequency1(int[] nums) {
        if (nums == null || nums.length == 0)
            return -1;
        Map<Integer, Integer> lFrequencyMap =  new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int lFrequency =  lFrequencyMap.getOrDefault(nums[i], 0) + 1;
            lFrequencyMap.put(nums[i], lFrequency);
        }
        int lHighestFrequency = 0;
        int lLowerFrequency = 0;
        for (Map.Entry<Integer, Integer> lEntry : lFrequencyMap.entrySet()) {
            int lFrequency = lEntry.getValue();
            if (lFrequency > lHighestFrequency) {
                lHighestFrequency = lFrequency;           
            }
            if (lLowerFrequency == 0 || lFrequency < lLowerFrequency) {
                lLowerFrequency = lFrequency;
            }
        }
        System.out.println(lHighestFrequency + " " + lLowerFrequency);
        return (lHighestFrequency + lLowerFrequency);
    }

    public static void main(String[] args) throws Exception {
        Solution03 lSolution03 = new Solution03();
        File lFile = new File("basic_hashing/input07.txt");
        Scanner lScanner = new Scanner(lFile);
        String n = lScanner.next();
        int[] arr = Arrays.stream(n.split(",")).mapToInt(Integer::parseInt).toArray();
        System.out.println(lSolution03.sumHighestAndLowestFrequency1(arr));
    }
}

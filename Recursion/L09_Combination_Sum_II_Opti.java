import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * L09_Combination_Sum_II
 * 
 * Given a collection of candidate numbers (candidates) and a target number (target), 
 * find all unique combinations in candidates where the candidate numbers sum to target.
 * Each number in candidates may only be used once in the combination.
 * Note: The solution set must not contain duplicate combinations.
 * Input: candidates = [10,1,2,7,6,1,5], target = 8
 * Output: [ [1,1,6], [1,2,5], [1,7], [2,6] ]
 */

public class L09_Combination_Sum_II_Opti {
    public static void findCombinations(int idx, int[] nums, int t, List<List<Integer>> ans, List<Integer> ds) 
        {
        if (t == 0) {
            ans.add(new ArrayList<>(ds));
            return;
        }

        for (int i = idx; i < nums.length; i++) {

            if (i > idx && nums[i] == nums[i-1]) continue;
            if (nums[i] > t) break;

            ds.add(nums[i]);
            findCombinations(i+1, nums, t-nums[i], ans, ds);
            ds.remove(ds.size()-1);
        }
    }
    public static void main(String[] args) {
        int[] nums = {10,1,2,7,6,1,5};
        Arrays.sort(nums);
        int target = 8;
        List<List<Integer>> ans = new ArrayList<>();
        findCombinations(0, nums, target, ans, new ArrayList<>());
        System.out.println(ans);
        System.out.println(1 + '1');
        System.out.println('1' + 1);
        System.out.println(1 + '1' + 1);
        System.out.println('1' + 1 + '1');

    }

}

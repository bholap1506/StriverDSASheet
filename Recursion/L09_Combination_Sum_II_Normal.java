import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
public class L09_Combination_Sum_II_Normal {

    public static void findCombinations(int idx, int[] nums, int t, List<List<Integer>> ans, List<Integer> ds, Set<List<Integer>> set) {

        if (t == 0) {
            if (set.add(new ArrayList<>(ds))) {
                ans.add(new ArrayList<>(ds));
            }
            return;
        }
        if (idx == nums.length) {
            return;
        }

        if (nums[idx] <= t) {
            ds.add(nums[idx]);
            findCombinations(idx+1, nums, t-nums[idx], ans, ds, set);
            ds.remove(ds.size()-1);
        }

        findCombinations(idx+1, nums, t, ans, ds, set);
    }
    public static void main(String[] args) {
        int[] nums = {10,1,2,7,6,1,5};
        Arrays.sort(nums);
        int target = 8;
        List<List<Integer>> ans = new ArrayList<>();
        Set<List<Integer>> set = new HashSet<>();
        findCombinations(0, nums, target, ans, new ArrayList<>(), set);
        System.out.println(ans);
    }
    
}
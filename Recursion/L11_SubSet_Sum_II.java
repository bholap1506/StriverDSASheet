import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * L11_SubSet_Sum_II
 * Given an integer array nums that may contain duplicates, return all 
 * possible subsets (the power set).The solution set must not contain duplicate
 *  subsets. Return the solution in any order.
 * Example 1:
 *      Input: nums = [1,2,2] 
 *      Output: [[],[1],[1,2],[1,2,2],[2],[2,2]]
 * 
 * Exmmple 2:
 *         nums = 1 2 2 2 3 3
 *         
 *      
 *                             f (0, | |)
 *     f (1, |1|)   f (2, [2])   f (3, [2])x    f (4, [2])x   f(5, [3])   f (5, [3])x
 * f (2, [1 2])  f ()
 * 
 */
public class L11_SubSet_Sum_II {
    public static List<List<Integer>> subsetsWithDup(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        solve(0, nums, ans, new ArrayList<>());
        return ans;
    }

    private static void solve(int idx, int[] nums, List<List<Integer>> ans, List<Integer> list) {

        // Add so for deep copy
        ans.add(new ArrayList<>(list));

        // Run a loop
        for (int i = idx; i < nums.length; i++) {
            // skip duplicate if it is Next one
            if (i  > idx && nums[i] == nums[i-1]) continue;

            // add curr into the list
            list.add(nums[i]);
            // recursion
            solve(i+1, nums, ans, list);
            // backtrack
            list.remove(list.size()-1);
        }

    }
    public static void main(String[] args) {
        int[] nums = {1, 2, 2, 2, 3, 3};

        List<List<Integer>> ans = subsetsWithDup(nums);
        // System.out.println(ans);
        ans.forEach(System.out::println);
        
    }

    
}

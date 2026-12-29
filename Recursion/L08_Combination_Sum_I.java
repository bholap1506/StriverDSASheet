import java.util.ArrayList;
import java.util.List;

/**
 * L09_Combination_Sum
 * nums = [2, 3, 4, 7], target = 7
 * Output => [2 2 3] [3,4] [7]
 */
public class L08_Combination_Sum_I {

    public static void printCombinations(int[] nums, int i, int target, List<List<Integer>> ans, List<Integer> list) {

/*      YOU can also use this case as base
        if (i == nums.length) {
        if (target == 0) {
        ans.add(new ArrayList<>(list));
        }
        return;
        } 
*/

        // We found our Combinations
        if (target == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }

        // We Reach the Last Index so return
        if (i == nums.length) {
            return;
        }

        if (nums[i] <= target) {
            list.add(nums[i]);
            printCombinations(nums, i, target - nums[i], ans, list);
            list.remove(list.size() - 1);
        }

        printCombinations(nums, i + 1, target, ans, list);

    }

    public static void main(String[] args) {
        int[] nums = new int[] { 2, 3, 4, 7 };
        int target = 7;

        List<List<Integer>> ans = new ArrayList<>();
        printCombinations(nums, 0, target, ans, new ArrayList<>());
        System.out.println(ans);

    }

}
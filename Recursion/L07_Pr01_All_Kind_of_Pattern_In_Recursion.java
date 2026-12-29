import java.util.ArrayList;
import java.util.List;

public class L07_Pr01_All_Kind_of_Pattern_In_Recursion {
    private static void printSum(int i, int[] nums, List<Integer> list, int sum, List<List<Integer>> ans) {

        if (i == nums.length) {
            if (sum == 8) {
                // System.out.println(list);
                ans.add(new ArrayList<>(list));
            }
            return;
        }

        /* Picked the Curr */
        list.add(nums[i]); // add curr
        sum += nums[i];    // plus curr
        printSum(i+1, nums, list, sum, ans);

        /* Not Picked the Curr */
        list.remove(list.size()-1);  // remove curr
        sum -= nums[i];              // minus curr
        printSum(i+1, nums, list, sum, ans); // BackTrack

    }

    private static List<List<Integer>> collectAllSubSequence(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        printSum(0, nums, list, 0, ans);
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = {1, 2, 1, 6, 3, 4, 2, 8, 4};

        List<List<Integer>> ans = collectAllSubSequence(nums);
        ans.forEach(System.out::println);
    }
}



/**
 * L07_Pr04_All_Kind_of_Pattern_In_Recursion
 * Count number of SubSequences
 * 1 2 1 3 2 sum = 3
 * 4 -> 12 21 3 12 21
 */
public class L07_Pr04_All_Kind_of_Pattern_In_Recursion {

    private static int countSubSeq(int idx, int[] nums, int sum, int target) {

        if (idx == nums.length) {
            if (sum == target) {
                return 1;
            }
            return 0;
        }

        // Take
        sum += nums[idx];

        int left = countSubSeq(idx+1, nums, sum, target);

        // Not Take 
        sum -= nums[idx];

        int right = countSubSeq(idx+1, nums, sum, target);

        return left + right;
    }

    public static void main(String[] args) {
        String s = "1 2 1 ";
        String[] input = s.split(" ");
        int[] nums = new int[input.length];
        for (int i = 0; i < input.length; i++) 
            nums[i] = Integer.parseInt(input[i]);

        int ans = countSubSeq(0, nums, 0, 2);
        System.out.println(ans);
    }
}
    import java.util.Arrays;
    import java.util.Scanner;

    public class L04_Problem1_On_Functional_RevArray {

        public static void swap(int[] nums, int l, int r) {
            int temp = nums[l];
            nums[l] = nums[r];
            nums[r] = temp;
        }
        private static void reverse(int[] nums, int l, int r) {
            
            if (l >= r) return;
            swap(nums, l, r);
            reverse(nums, l+1, r-1);
        }

        private static void reverse2(int[] nums, int i) {

            if (i >= nums.length/2) return;
            swap(nums, i, nums.length - i - 1);
            reverse2(nums, i+1);
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) {
                nums[i] = sc.nextInt();
            }

            System.out.println(Arrays.toString(nums));
            reverse(nums, 0, n-1);
            System.out.println(Arrays.toString(nums));

            reverse2(nums, 0);
            System.out.println(Arrays.toString(nums));
            sc.close();
        }
    }

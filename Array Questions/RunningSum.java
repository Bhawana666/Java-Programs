import java.util.*;

public class RunningSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int[] result = runningSum(nums);

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
    }

    public static int[] runningSum(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];

        res[0] = nums[0];

        for (int i = 1; i < n; i++) {
            res[i] = res[i - 1] + nums[i];
        }

        return res;
    }
}

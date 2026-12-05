import java.util.*;

public class TrappingRainWaterProblem {
     public static long trapWater(int[] arr) {
        int left = 0, right = arr.length - 1;
        int leftMax = 0, rightMax = 0;
        long water = 0;

        while (left <= right) {
            if (arr[left] <= arr[right]) {
                if (arr[left] >= leftMax) {
                    leftMax = arr[left];
                } else {
                    water += (leftMax - arr[left]);
                }
                left++;
            } else {
                if (arr[right] >= rightMax) {
                    rightMax = arr[right];
                } else {
                    water += (rightMax - arr[right]);
                }
                right--;
            }
        }

        return water;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            System.out.println(trapWater(arr));
        }
    }
}

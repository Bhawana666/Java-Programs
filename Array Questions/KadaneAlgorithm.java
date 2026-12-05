import java.util.Scanner;

public class KadaneAlgorithm {
     public static int maxCircularSum(int[] arr) {
        int totalSum = 0;

        int maxSum = arr[0];
        int currMax = arr[0];

        int minSum = arr[0];
        int currMin = arr[0];

        for (int i = 0; i < arr.length; i++) {
            int x = arr[i];

            // Kadane for max
            currMax = Math.max(x, currMax + x);
            maxSum = Math.max(maxSum, currMax);

            // Kadane for min
            currMin = Math.min(x, currMin + x);
            minSum = Math.min(minSum, currMin);

            totalSum += x;
        }

        // If all elements are negative
        if (maxSum < 0) {
            return maxSum;
        }

        return Math.max(maxSum, totalSum - minSum);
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

            System.out.println(maxCircularSum(arr));
        }
    }
}

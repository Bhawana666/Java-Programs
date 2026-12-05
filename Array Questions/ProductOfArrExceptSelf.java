import java.util.*;

public class ProductOfArrExceptSelf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        long[] output = productExceptSelf(arr);

        for (int i = 0; i < n; i++) {
            System.out.print(output[i] + " ");
        }
    }

    public static long[] productExceptSelf(int[] arr) {
        int n = arr.length;

        long[] left = new long[n];
        long[] right = new long[n];
        long[] output = new long[n];

        // Left product
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = left[i - 1] * arr[i - 1];
        }

        // Right product
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = right[i + 1] * arr[i + 1];
        }

        // Final output
        for (int i = 0; i < n; i++) {
            output[i] = left[i] * right[i];
        }

        return output;
    }
}

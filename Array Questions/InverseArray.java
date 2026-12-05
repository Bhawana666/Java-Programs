import java.util.Scanner;

public class InverseArray {

    public static void inverse(int[] arr, int[] inv, int i) {
        // Base case
        if (i == arr.length) {
            return;
        }

        // Work
        inv[arr[i]] = i;

        // Recursive call
        inverse(arr, inv, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input size
        int n = sc.nextInt();

        int[] arr = new int[n];
        int[] inv = new int[n];

        // Input array
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Call recursive function
        inverse(arr, inv, 0);

        // Print result
        for (int i = 0; i < n; i++) {
            System.out.print(inv[i] + " ");
        }
    }
}
import java.util.*;

public class BinarysortingProblem0and1 {
     public static void sortArray(int[] arr) {
        int countZero = 0;

        // Count 0s
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                countZero++;
            }
        }

        // Fill 0s
        for (int i = 0; i < countZero; i++) {
            arr[i] = 0;
        }

        // Fill 1s
        for (int i = countZero; i < arr.length; i++) {
            arr[i] = 1;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        sortArray(arr);

        for (int i = 0; i < N; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

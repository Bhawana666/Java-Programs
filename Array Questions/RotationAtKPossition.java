import java.util.*;
public class RotationAtKPossition {
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] arr = new int[n];

        // input array
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // handle large k
        k = k % n;

        // print rotated array
        for(int i = n - k; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        for(int i = 0; i < n - k; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
}

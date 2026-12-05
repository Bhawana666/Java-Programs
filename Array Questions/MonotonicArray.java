import java.util.*;
public class MonotonicArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        boolean increasing = true;
        boolean decreasing = true;

        for(int i = 0; i < n - 1; i++) {

            // check increasing
            if(arr[i] > arr[i + 1]) {
                increasing = false;
            }

            // check decreasing
            if(arr[i] < arr[i + 1]) {
                decreasing = false;
            }
        }

        if(increasing || decreasing) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }
    }
}

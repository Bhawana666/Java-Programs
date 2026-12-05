
// Deepak has a limited amount of money that he can spend on his girlfriend. So he decides to buy two roses for her. Since roses are of varying sizes, their prices are different. Deepak wishes to completely spend that fixed amount of money on buying roses for her. As he wishes to spend all the money, he should choose a pair of roses whose prices when summed up are equal to the money that he has. Help Deepak choose such a pair of roses for his girlfriend. NOTE: If there are multiple solutions print the solution that minimizes the difference between the prices i and j. After each test case, you must print a blank line.


import java.util.*;
public class Classic2Sum {
     public static void findRoses(int[] arr, int target) {
        Arrays.sort(arr);

        int left = 0;
        int right = arr.length - 1;

        int ans1 = 0, ans2 = 0;
        int minDiff = Integer.MAX_VALUE;

        while (left < right) {
            int sum = arr[left] + arr[right];

            if (sum == target) {
                int diff = arr[right] - arr[left];

                if (diff < minDiff) {
                    minDiff = diff;
                    ans1 = arr[left];
                    ans2 = arr[right];
                }

                left++;
                right--;
            }
            else if (sum < target) {
                left++;
            }
            else {
                right--;
            }
        }

        System.out.println("Deepak should buy roses whose prices are " 
                            + ans1 + " and " + ans2 + ".");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();

            int[] arr = new int[N];

            for (int i = 0; i < N; i++) {
                arr[i] = sc.nextInt();
            }

            int M = sc.nextInt();

            findRoses(arr, M);

            System.out.println(); // blank line after each test case
        }
    }
}

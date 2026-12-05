// Raj is a very smart kid who recently started learning computer programming. His coach gave him a cyclic array A having N numbers, and he has to perform Q operations on this array. In each operation the coach would provide him with a number X. After each operation, every element of the cyclic array would be replaced by the sum of itself and the element lying X positions behind it in the cyclic array. All these replacements take place simultaneously. For example, if the cyclic array was [a, b, c, d], then after the operation with X = 1, the new array would be [a+d, b+a, c+b, d+c]. He needs to output the sum of the elements of the final array modulus 10^9+7. He made a program for it but it's not very efficient. You know he is a beginner, so he wants you to make an efficient program for this task because he doesn't want to disappoint his coach. Input Format The first line of each test file contains a integer N. The next line contains N space separated integers which represent the elements of the cyclic array. The third line contains a integer Q representing the number of operations that will be applied to the array. Finally, Q lines follow, each one containing an integer X .
import java.util.*;

public class PerformOperationProblem {
     static final long MOD = 1000000007;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        long sum = 0;

        // Take array input and calculate sum
        for (int i = 0; i < N; i++) {
            sum = (sum + sc.nextLong()) % MOD;
        }

        int Q = sc.nextInt();

        // Just read X values (not needed)
        for (int i = 0; i < Q; i++) {
            sc.nextInt();
        }

        // Calculate (2^Q % MOD)
        long power = powerOfTwo(Q);

        long result = (sum * power) % MOD;

        System.out.println(result);
    }

    // Fast exponentiation
    public static long powerOfTwo(int Q) {
        long result = 1;
        long base = 2;

        while (Q > 0) {
            if (Q % 2 == 1) {
                result = (result * base) % MOD;
            }
            base = (base * base) % MOD;
            Q = Q / 2;
        }

        return result;
    }
}

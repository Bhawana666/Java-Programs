// It is Alex’s birthday and she wants to go shopping. She only has ‘A’ units of money and she wants to spend all of her money. However, she can only purchase one kind of item. She goes to a shop which has ‘n’ types items with prices A0,A1,A2,…,An-1. The shopkeeper claims that he has at least ‘k’ items she can choose from. Help her find out if the shopkeeper is correct or not. Input Format The first line contains an integer ‘n’ denoting the number of items in the shop. The second line contains ‘n’ space-separated integers describing the respective price of each item. The third line contains an integer ‘q’ denoting the number of queries. Each of the subsequent lines contains two space-separated integers ‘A’ and ‘k’
import java.util.*;

public class FrequencyDivisibleProblem {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] prices = new int[n];

        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        int q = sc.nextInt();

        while (q-- > 0) {
            int A = sc.nextInt();
            int k = sc.nextInt();

            int count = 0;

            for (int i = 0; i < n; i++) {
                if (A % prices[i] == 0) {
                    count++;
                }
            }

            if (count >= k) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
    }
}

import java.util.*;

public class FactorialNumber {
    public static int Factorial(int n) {
        int num = n;
        int fact = 1;
        for (int i = 2; i <= num; i++) {
            fact = fact * i;
        }

        return fact;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        sc.close();

        // System.out.println(Factorial(n));
        // System.out.println(n);

        // phascal triangle
        n = 4;
        for (int i = 0; i <= n; i++) {
            int ans = 1;
            for (int j = 0; j <= i; j++) {
                System.out.print(Factorial(n) / (Factorial(n - j) * Factorial(j)));
                System.out.print(ans);
            }
            System.out.println();
        }

        System.out.println();

        // int b = 3;

        // System.out.println("15.");
        // for (int i = 0; i < b; i++) {
        //     int ans = 1;

        //     for (int j = 0; j <= i; j++) {
                 
        //         System.out.print(ans + " ");
                
        //         ans = ans * (i - j) / (j + 1);
        //         System.out.print(j);
        //     }
        //     System.out.println("");
        // }

    }
}

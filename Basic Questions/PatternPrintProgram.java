import java.util.*;

public class PatternPrintProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 3;

        // 1.
        System.out.println("1.");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
        System.out.println("");

        // 2.
        System.out.println("2.");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(" * ");
            }
            System.out.println("");
        }
        System.out.println();

        // 3.
        System.out.println("3.");
        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j++) {
                System.out.print(" * ");
            }
            System.out.println("");
        }
        System.out.println();

        // 4.
        System.out.println("4.");
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();

        // 5.
        System.out.println("5.");
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <= n - i; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(" *");
            }
            System.out.println();
        }
        System.out.println();

        // 6.
        System.out.println("6.");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("* ");
            }
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print(" ");
            }
            System.out.println("");
        }
        System.out.println();

        // 7.
        System.out.println("7.");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        System.out.println();

        // 8.
        System.out.println("8.");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(" * ");
            }
            System.out.println("");
        }
        for (int i = 1; i <= 3; i++) {
            for (int j = i; j <= 3 - 1; j++) {
                System.out.print(" * ");
            }
            System.out.println("");
        }
        System.out.println();

        // 9.
        System.out.println("9.");
        for (int i = 1; i <= 9; i++) {
            if (i % 4 == 1) {
                System.out.println("BCA");
            } else if (i % 4 == 2) {
                System.out.println("BBA");
            } else if (i % 4 == 3) {
                System.out.println("MCA");
            } else if (i % 4 == 0) {
                System.out.println("MBA");
            }
        }
        System.out.println();

        // 10.
        System.out.println("10.");
        int step = 0;
        for (int i = 0; i <= 5; i++) {
            if (i % 2 == 0) {
                step += 2;
            }
            for (int j = 1; j <= step; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 11.
        System.out.println("11.");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if ((i + j) % 2 == 0) {
                    System.out.print("0");
                } else
                    System.out.print("1");
            }
            System.out.println("");
        }

        // 12
        System.out.println("12.");

        for (int i = 1; i <= 5; i++) {
            if (i <= n / 2) {
                for (int j = 1; j < i; j++)
                    System.out.print(" ");
                for (int j = 1; j <= i; j++)
                    System.out.print("*");
            } else {
                for (int j = 1; j < 5 - i + 1; j++)
                    System.out.print(" ");
                for (int j = 1; j <= 5 - i + 1; j++)
                    System.out.print("*");

            }
            System.out.println();
        }

        // 13
        System.out.println("13.");
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            int space = 2 * (n - i);
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // 14.
        System.out.println("14.");
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            int space = 2 * (n - i);
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        // 15.
        System.out.println("15.");
        for (int i = 0; i < n; i++) {
            int ans = 1;

            for (int j = 0; j <= i; j++) {

                System.out.print(ans + " ");

                ans = ans * (i - j) / (j + 1);
            }
            System.out.println("");
        }
        

    }
}

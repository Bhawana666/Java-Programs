public class Test {
    public static void main(String[] args) {
        // int a = 300; //128
        // byte b = (byte)a;
        // System.out.println(b);

        // byte a = 2;
        // int b = 27;
        // System.out.println(a+b);    

        // byte a = 2;
        // byte b = 2;
        // byte c = (byte)(a*b);
        // System.out.println(c);

        // float f = 3.24f;
        // System.out.println(f);
        // double d = 67.2d;
        // System.out.println(d);

        // System.out.println(7+2+'a');
        // System.out.println(7+2+"H");

        // float a = 3/1.0f;
        // System.out.println(a);
        // double d = 3/1.0;
        // System.out.println(d);

        // System.out.println((double)10/3);
        // System.out.println((float)10/3);

        int n = 3;
        for (int i = n; i >= 1 ; i--) {
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print(" ");
            }
            System.out.println("");
        }
        System.out.println("1");

        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n ; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            for (int j = i; j <= n ; j++) {
                System.out.print(" ");
            }
            System.out.println("");
        }

        System.out.println("2");

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i+1; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("7");
        for (int i = 1; i <= n; i++) {
            int count = i;
            for (int j = i; j <= n ; j++) {
                System.out.print(" ");
            }
            for(int j = 1; j <= 2*i-1; j++){
                System.out.print(count);
                if(j>=i)count--;
                else count++;
            }
            for (int j = i; j <= n ; j++) {
                System.out.print(" ");
            }
            System.out.println();
        }
        
        System.out.println("3");

        for (int i = n; i >= 1 ; i--) {
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print(" ");
            }
            System.out.println("");
        }
        for (int i = 2; i <= n; i++) {
            for (int j = i; j <= n ; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            for (int j = i; j <= n ; j++) {
                System.out.print(" ");
            }
            System.out.println("");
        }

        System.out.println("4");

        for (int i = n; i >= 1 ; i--) {
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print("*");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        for (int i = 2; i <= n; i++) {
            for (int j = i; j <= n ; j++) {
                System.out.print("*");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print(" ");
            }
            for (int j = i; j <= n ; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }

        System.out.println("15.");
        for (int i = 0; i < n; i++) {
            int ans = 1;

            for (int j = 0; j <= i; j++) {
                 
                System.out.print(ans + " ");
                
                ans = ans * (i - j) / (j + 1);
                System.out.print(j);
            }
            System.out.println("");
        }

        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        
    } 
}

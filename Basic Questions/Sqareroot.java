import java.util.Scanner;

public class Sqareroot {
    public static int squareRoot(int n) {
        int i = 1;
        while (i * i <= n) {
            i++;
        }
        return i - 1;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        // int ans = squareRoot(n);
        // System.out.println(ans);
        int ans = 0;
        for(int i=1; i<=n; i++){
            if(i*i > n)break;
                ans = i;
        }
        System.out.println(ans);
    }
}
   
import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int n1 = n;
        sc.close();
        int digit = 0;
        int rev = 0;

        while(n1!=0){
            digit = n1%10;
            rev = rev * 10 + digit;
            n1 = n1/10;
        }
        if(n == rev){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }

    }
}

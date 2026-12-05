import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int ans = 0;
        int place_value = 1;

        while(n != 0){
            int digit = n%2;
            ans = ans + digit * place_value;
            place_value = place_value*10;
        }
        System.out.println(ans);
        // while (n>0){
        //     int rem = n%2;
        //     ans = ans * 10 + rem;
        //     n = n/2;
        // }
        // System.out.println(ans);

        // int rev = 0; 
        // while(ans >0){
        //     int digit = ans % 2;
        //     rev = rev * 10 + digit;
        //     ans = ans/10;
        // }
        // System.out.println(rev); 


        

    }
    
}

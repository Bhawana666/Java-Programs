import java.util.Scanner;

public class FindGCD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();

        // // int n1=sc.nextInt();
        // int greater=0;
        // for(int i=1;i<=n/2;i++){
        //     if(n%i==0){
        //         if(i>greater){
        //             greater=i;
        //         }
        //     }
        // }
        // System.out.print(greater);
        

        int ans = 0;

        for(int i=1; i*i <= n; i++){
            if(n%i == 0){
                if(n/i == i){
                    ans = ans+1;
                }
                else{
                    ans = ans+2;
                }
            }
        }
        System.out.print(ans);
    }
}

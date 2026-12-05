import java.util.*;

public class PrimeNumberPrint1ToN {
    public static Boolean IsPrime(int n) {
        Boolean IsPrime = true;
        if(n<=1)return false;
        for(int i=2; i*i<=n; i++){
            if(n%i == 0){
                IsPrime = false;
                // System.out.println(n);
            }
        }
        return IsPrime;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Any Number: ");
        int num = sc.nextInt();
        sc.close();

        for(int i=2; i<=num; i++){
            if(IsPrime(i)){
                System.out.println("This IS Prime Number"+i);
            }
        }
        
    }
}

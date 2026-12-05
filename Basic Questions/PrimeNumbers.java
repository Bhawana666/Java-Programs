import java.util.*;

public class PrimeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any Number: ");
        int n = sc.nextInt();
        sc.close();

        boolean IsPrime = true;

        for(int i=2; i<=n/2; i++){
            if(n%i == 0){
                IsPrime = false;
            }
        }

        if(IsPrime){
            System.out.println("This is Prime Number: "+n);
        }
        else{
            System.out.println("This is not a Prime Number: ");
        }
    }
}

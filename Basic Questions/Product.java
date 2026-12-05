import java.util.Scanner;

public class Product {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);

        int n = sc.nextInt();
        sc.close();

        int digit = 0;
        int product = 1;

        while(n!=0){
            digit = n%10;
            product = product * digit;
            n = n/10;
        }
        System.out.println(product);

    }
}

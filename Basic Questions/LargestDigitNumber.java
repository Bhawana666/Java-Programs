import java.util.Scanner;

public class LargestDigitNumber {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int digit = 0;
        int greater = n%10;

        while(n!=0){
            n = n/10;
            digit  = n%10;
            if(digit > greater){
                greater = digit; 
            }
        }
        System.out.println(greater);
    }
}

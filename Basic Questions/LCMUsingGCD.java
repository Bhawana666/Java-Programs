import java.util.Scanner;
//GCD == HCF
public class LCMUsingGCD {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a=sc.nextInt();
        System.out.print("Enter second number: ");
        int b=sc.nextInt();

        int lcm=0;
        int hcf=0;

       for(int i=1; i<=(a<b?a:b); i++){
            if(a%i==0 && b%i==0){
                hcf=i;
            }
        }
        lcm=(a*b)/hcf;
        System.out.print("The LCM of both numbers is: "+lcm);
        
    }
}

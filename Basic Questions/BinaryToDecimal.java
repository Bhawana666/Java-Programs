
import java.util.Scanner;

   
public class BinaryToDecimal {
     public static int BinaryToDacimal(int n){
        int binary = n;
        int ans = 0;
        int temp = 0;

        while(binary>0){
            int multi = binary%10;
            ans = (int)(ans + multi * Math.pow(2, temp));
            temp++;
            binary = binary/10;
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc  = new Scanner (System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        
        int dic1 = BinaryToDacimal(num1);
        int dic2 = BinaryToDacimal(num2);

        int result = dic1 + dic2;
        BinaryToDacimal(result);
        System.out.println(result);
    }
}

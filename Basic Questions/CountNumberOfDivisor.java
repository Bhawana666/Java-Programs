import java.util.Scanner;
public class CountNumberOfDivisor {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        sc.close();

        int count=0;
        for(int i=1; i<=n/2; i++){
            if(n%i==0){
                count++;
            }
        }
        System.out.print(count);
        
        // for(int i=1; i<= Math.sqrt(n); i++){
        //     if(n%i==0){
        //         count += 2;
        //     }
        // }
        // System.out.println(count);
    }
}

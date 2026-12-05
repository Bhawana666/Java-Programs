import java.util.*;

public class MultiplicationTableOf7 {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);

        System.out.println("Enter Any Number: ");
        int num = sc.nextInt();
        sc.close();

        for (int i=1; i<=10; i++){
            int product = i * num;
            System.out.println(num+" * "+i+" = "+product);
        }
    }
}

// for (int i=n; i<=n*10; i=i+n){
// s.o.p(i)
// }
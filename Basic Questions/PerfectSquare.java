import java.util.Scanner;

public class PerfectSquare {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);

        int n = sc.nextInt();

        int square = (int) Math.sqrt(n);

        if(square * square == n){
            System.out.println("Perfect");
        }else{
            System.out.println("Not Perfect");
        }

    }
}

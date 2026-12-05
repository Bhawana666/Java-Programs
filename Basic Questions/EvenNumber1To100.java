import java.util.*;

public class EvenNumber1To100 {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);

        // System.out.println("Enter Any Number: ");
        // int num = sc.nextInt();
        // sc.close();
        for(int i=1; i<=100; i++){
            if(i % 2 == 0 ){
                System.out.println(i+" ");
            }
        }

    }
}



import java.util.Scanner;

public class InsertSort{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        
        int []arr={1,5,0,9,3};
        for(int i=0;i<arr.length;i++){
            int num=arr[i];
            int j=i-1;
            while(j>=0 && arr[j]>num){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=num;

        }

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }          
    }
}

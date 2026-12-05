public class PassbyValueAndPassbyReference {

    public static void Function(int a, int []arr){
        a = a+1;
        arr[0] = arr[0]+1;
    }
    public static void main(String []args){
        int a = 5;
        int[]arr = new int [5];
        Function(a, arr);
        System.out.println(a);
        System.out.println(arr[0]);

        
    }
}

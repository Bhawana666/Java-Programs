import java.util.Scanner;

public class NaturalNumerbMissing{
     public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // size of array
        int n = sc.nextInt();

        int[] arr = new int[n];

        // user input
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // mark present numbers
        boolean[] present = new boolean[n + 1];

        for(int i = 0; i < n; i++) {
            present[arr[i]] = true;
        }

        // print missing numbers
        for(int i = 1; i <= n; i++) {
            if(present[i] == false) {
                System.out.print(i + " ");
            }
        }
    }
}

//   public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();

//         int[] arr = new int[n];

//         // input
//         for(int i = 0; i < n; i++) {
//             arr[i] = sc.nextInt();
//         }

//         // sorting array
//         Arrays.sort(arr);

//         // checking missing numbers
//         int expected = 1;

//         for(int i = 0; i < n; i++) {

//             // skip duplicate elements
//             if(arr[i] == expected) {
//                 expected++;
//             }
//         }

//         // print missing numbers
//         while(expected <= n) {
//             System.out.print(expected + " ");
//             expected++;
//         }
//     }
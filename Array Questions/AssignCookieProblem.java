import java.util.*;
public class AssignCookieProblem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int children = sc.nextInt();
        int cookies = sc.nextInt();

        int[] greed = new int[children];
        int[] size = new int[cookies];

        // greed array input
        for(int i = 0; i < children; i++) {
            greed[i] = sc.nextInt();
        }

        // cookie sizes input
        for(int i = 0; i < cookies; i++) {
            size[i] = sc.nextInt();
        }

        Arrays.sort(greed);
        Arrays.sort(size);

        int i = 0; // children
        int j = 0; // cookies
        int satisfied = 0;

        while(i < children && j < cookies) {

            if(size[j] >= greed[i]) {
                satisfied++;
                i++;
                j++;
            } else {
                j++;
            }
        }

        int unsatisfied = children - satisfied;

        System.out.println(unsatisfied);
    }
}
}


import java.util.Scanner;

class One1 {

    public static void main(String args[]) {
        Scanner IN = new Scanner(System.in);
        int i, j, n;
        System.out.println("Enter the any number. please enter the 5");
        n = IN.nextInt();
        for (i = 1; i < n; i++) {
            for (j = 1; j < n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }

}

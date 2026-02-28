import java.util.*;

class Tspace6 {
    public static void main(String args[]) {
        Scanner IN = new Scanner(System.in);

        int x, y, n;
        System.out.println("Enter the any number");
        n = IN.nextInt();

        for (x = 1; x <= n; x++) {
            for (y = 1; y <= n - x + 1; y++) {
                System.out.print(" ");
            }
            for (y = 1; y <= 2 * x - 1; y++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
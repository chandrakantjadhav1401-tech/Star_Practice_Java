import java.util.*;

class Tspace2 {
    public static void main(String args[]) {
        Scanner IN = new Scanner(System.in);
        int n, x, y;
        System.out.println("Enter the any number");
        n = IN.nextInt();
        for (x = 1; x <= n; x++) {
            for (y = 1; y <= n - x + 1; y++) {
                System.out.print(" ");
            }
            for (y = 1; y <= x; y++) {
                if (x == n || y == 1 || x == y) {
                    System.out.print("*");
                }

                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
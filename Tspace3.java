import java.util.*;

class Tspace3 {
    public static void main(String args[]) {
        Scanner IN = new Scanner(System.in);

        int x, y, n;
        System.out.println("Enter the any number");
        n = IN.nextInt();
        for (x = 1; x <= n; x++) {
            for (y = 1; y <= x; y++) {
                if (x == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }

                if (y == 4) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
                if (y == 4) {
                    System.out.print(" ");
                }

                else {
                    System.out.print(" ");
                }
                if (x == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}

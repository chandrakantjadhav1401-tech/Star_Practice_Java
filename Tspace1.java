import java.util.*;

class Tspace1 {
    public static void main(String args[]) {
        Scanner IN = new Scanner(System.in);
        int x, y, n;
        System.out.println("Enter the any muber");
        n = IN.nextInt();
        for (x = 1; x <= n; x++) {
            for (y = 1; y <= x; y++) {
                if (x == n || y == 1 || x == y) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
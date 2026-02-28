import java.util.*;

class Tspace4 {
    public static void main(String args[]) {
        Scanner IN = new Scanner(System.in);
        int x, y, n, m;
        System.out.println("Enter the any number");
        n = IN.nextInt();

        System.out.println("Enter the any number");
        m = IN.nextInt();
        for (x = 1; x <= n; x++) {
            for (y = 1; y <= m; y++) {
                if (y == m || y == 1 || x == n || x == 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}

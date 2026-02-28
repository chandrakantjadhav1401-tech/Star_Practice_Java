import java.util.*;

class LDtriangle4 {
    public static void main(String args[]) {
        Scanner IN = new Scanner(System.in);
        int x, y, n;
        System.out.println("Enter the any number");
        n = IN.nextInt();
        for (x = 1; x <= n; x++) {
            for (y = 1; y <= x; y++) {
                System.out.print(" ");
            }
            for (y = 1; y <= n - x + 1; y++) {
                System.out.print(n - y + 1);
            }
            System.out.println();
        }
    }
}

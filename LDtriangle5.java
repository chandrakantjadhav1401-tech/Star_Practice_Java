import java.util.*;

class LDtriangle5 {
    public static void main(String args[]) {
        Scanner IN = new Scanner(System.in);
        int x, y, n;
        System.out.println("Enter the any number");
        n = IN.nextInt();
        for (x = 1; x <= n; x++) {
            for (y = 1; y <= x; y++) {
                System.out.println(" ");
            }
            for (y = 1; y <= n - x + 1; y++) {
                System.out.println(x);
            }
            System.out.println();
        }
    }
}

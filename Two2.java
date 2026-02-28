
import java.util.Scanner;

class Two2 extends Thread {

    int n;

    Two2(int n) {
        this.n = n;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i < n; i++) {
                for (int j = 1; j < n; j++) {
                    System.out.print("*");
                    Thread.sleep(1000);
                }
                System.out.println();
                Thread.sleep(1000);

            }
        } catch (InterruptedException e) {
            System.out.println(e);

        }
    }

    public static void main(String args[]) {
        Scanner IN = new Scanner(System.in);
        int N;
        System.out.println("Enter the Number ");
        N = IN.nextInt();
        Two2 tt = new Two2(N);
        tt.start();

    }
}

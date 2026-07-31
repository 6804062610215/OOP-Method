package Method;
import java.util.Scanner;

public class lab8 {
    //From point 8.
    public static double m(int i) {
        double sum = 0.0;
        for (int k = 1; k <= i; k++) {
            double term = 1.0 / (2 * k - 1);
            if (k % 2 == 1) {
                sum += term;
            } else {
                sum -= term;
            }
        }
        return 4 * sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        System.out.printf("%.4f%n", m(i));
        sc.close();
    }
}
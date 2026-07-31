package Method;
import java.util.Scanner;

public class lab9 {
    //From point 9.
    public static boolean leftOfTheLine(double x0, double y0, double x1, double y1, double x2, double y2) {
        return ((x1 - x0) * (y2 - y0) - (y1 - y0) * (x2 - x0)) > 0;
    }
    public static boolean onTheSameLine(double x0, double y0, double x1, double y1, double x2, double y2) {
        return ((x1 - x0) * (y2 - y0) - (y1 - y0) * (x2 - x0)) == 0;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x0 = sc.nextDouble();
        double y0 = sc.nextDouble();
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        if (onTheSameLine(x0, y0, x1, y1, x2, y2))
            System.out.println(0);
        else if (leftOfTheLine(x0, y0, x1, y1, x2, y2))
            System.out.println(2);
        else
            System.out.println(1);
        sc.close();
    }
}
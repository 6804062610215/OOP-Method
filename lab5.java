package Method;
import java.util.Scanner;

public class lab5 {
    //From point 5.
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int r = sc.nextInt();

        RoachPopulation rp = new RoachPopulation(n);

        for (int i = 0; i < r; i++) {
            rp.waittime();
            rp.spray();
        }

        System.out.println(rp.getRoaches());

        sc.close();
    }
}

class RoachPopulation {
    int roa;

    RoachPopulation(int roaches) {
        roa = roaches;
    }

    void waittime() {
        roa *= 2;
    }

    void spray() {
        roa = roa - (int)((0.1) * roa);
    }

    int getRoaches() {
        return roa;
    }
}

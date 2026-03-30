package random;

import java.util.Random;

public class Kubik {
    int och;
    Random ren = new Random();

    public void bras() {
        int och = ren.nextInt(1, 7);
        String rez = String.format("ваше число %s", och);
        System.out.println(rez);
    }

    public void bras(int g) {
        for (int i = 0; i < g; i++) {
            bras();

        }
    }
}

package symulator;

public class Main {

    public static void main(String[] args) {

        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(6, 8);

        p = p.przemieszcz(1, 5, cel);

        p.wypisz();
    }
}

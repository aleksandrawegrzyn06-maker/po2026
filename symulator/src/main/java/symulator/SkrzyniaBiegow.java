package symulator;
public class SkrzyniaBiegow {

    private int bieg;
    private int maxBieg;
    private boolean sprzeglo;

    public SkrzyniaBiegow(int maxBieg) {

        if (maxBieg <= 0) {
            throw new IllegalArgumentException(
                    "Nieprawidlowa liczba biegow");
        }

        this.maxBieg = maxBieg;
        this.bieg = 0;
        this.sprzeglo = false;
    }

    public void wcisnijSprzeglo() {
        sprzeglo = true;
    }

    public void puscSprzeglo() {
        sprzeglo = false;
    }

    public void zmienBieg(int nowyBieg) {

        if (!sprzeglo) {
            throw new IllegalStateException(
                    "Nie wcisnieto sprzegla");
        }

        if (nowyBieg < 0 || nowyBieg > maxBieg) {
            throw new IllegalArgumentException(
                    "Nieprawidlowy bieg");
        }

        this.bieg = nowyBieg;
    }

    public int getBieg() {
        return bieg;
    }

    public boolean czySprzegloWcisniete() {
        return sprzeglo;
    }

    public int zmienBiegO(int roznica) {
        int nowyBieg = bieg + roznica;

        if (nowyBieg < 0 || nowyBieg > maxBieg) {
            return bieg;
        }

        wcisnijSprzeglo();
        try {
            zmienBieg(nowyBieg);
        } finally {
            puscSprzeglo();
        }

        return bieg;
    }
}

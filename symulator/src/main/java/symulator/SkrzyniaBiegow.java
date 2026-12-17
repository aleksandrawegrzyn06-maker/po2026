package symulator;

import java.util.Objects;

public class SkrzyniaBiegow extends Komponent {

    private int bieg;
    private final int maxBieg;
    private final Sprzeglo sprzeglo;

    public SkrzyniaBiegow(int maxBieg) {
        this("Skrzynia biegów", 0, 0, maxBieg,
                new Sprzeglo("Sprzęgło", 0, 0));
    }

    public SkrzyniaBiegow(String nazwa, double waga, double cena,
                          int maxBieg, Sprzeglo sprzeglo) {

        super(nazwa, waga, cena);

        if (maxBieg <= 0) {
            throw new IllegalArgumentException(
                    "Nieprawidlowa liczba biegow");
        }

        this.maxBieg = maxBieg;
        this.bieg = 0;
        this.sprzeglo = Objects.requireNonNull(
                sprzeglo, "Brak sprzęgła");
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }

    public void wcisnijSprzeglo() {
        sprzeglo.wcisnij();
    }

    public void puscSprzeglo() {
        sprzeglo.zwolnij();
    }

    public boolean czySprzegloWcisniete() {
        return sprzeglo.isWcisniete();
    }

    public void zmienBieg(int nowyBieg) {

        if (!czySprzegloWcisniete()) {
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
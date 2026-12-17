package agh.po.symulatorgui;

import symulator.Pozycja;
import symulator.Samochod;
import symulator.Silnik;
import symulator.SkrzyniaBiegow;

public class SamochodNaMapie extends Samochod {

    private static final Pozycja CEL =
            new Pozycja(240, 180);

    private Pozycja pozycja = new Pozycja(0, 0);

    public SamochodNaMapie(Silnik silnik,
                           SkrzyniaBiegow skrzynia) {
        super(silnik, skrzynia);
    }

    public Pozycja getPozycja() {
        return pozycja;
    }

    public double getPredkosc() {

        int bieg = getSkrzynia().getBieg();

        if (!getSilnik().czyWlaczony()
                || bieg <= 0
                || getSkrzynia().czySprzegloWcisniete()
                || uCelu()) {
            return 0;
        }

        return getSilnik().getObroty() * bieg / 100.0;
    }

    private boolean uCelu() {
        return pozycja.getX() == CEL.getX()
                && pozycja.getY() == CEL.getY();
    }

    public void jedzDoCelu() {

        if (uCelu()) {
            throw new IllegalStateException(
                    "Samochód jest już u celu.");
        }

        if (getPredkosc() == 0) {
            throw new IllegalStateException(
                    "Włącz silnik, wrzuć bieg, zwolnij sprzęgło i dodaj gazu.");
        }

        pozycja = pozycja.przemieszcz(
                6.0,
                getPredkosc() / 3.6,
                CEL
        );
    }
}
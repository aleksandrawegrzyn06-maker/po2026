package symulator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PozycjaTest {

    @Test
    void testPrzemieszczenia() {

        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(6, 8);

        Pozycja wynik = p.przemieszcz(1, 5, cel);

        assertEquals(3.0, wynik.getX(), 0.0001);
        assertEquals(4.0, wynik.getY(), 0.0001);
    }

    @Test
    void testDotarciaDoCelu() {

        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(6, 8);

        Pozycja wynik = p.przemieszcz(2, 5, cel);

        assertEquals(6.0, wynik.getX(), 0.0001);
        assertEquals(8.0, wynik.getY(), 0.0001);
    }

    @Test
    void testNieprzekraczaniaCelu() {

        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(6, 8);

        Pozycja wynik = p.przemieszcz(3, 5, cel);

        assertEquals(6.0, wynik.getX(), 0.0001);
        assertEquals(8.0, wynik.getY(), 0.0001);
    }

    @Test
    void testZerowejPredkosci() {

        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(6, 8);

        Pozycja wynik = p.przemieszcz(1, 0, cel);

        assertEquals(0.0, wynik.getX(), 0.0001);
        assertEquals(0.0, wynik.getY(), 0.0001);
    }

    @Test
    void testZerowegoCzasu() {

        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(6, 8);

        Pozycja wynik = p.przemieszcz(0, 5, cel);

        assertEquals(0.0, wynik.getX(), 0.0001);
        assertEquals(0.0, wynik.getY(), 0.0001);
    }

    @Test
    void testUjemnejPredkosci() {

        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(6, 8);

        assertThrows(IllegalArgumentException.class,
                () -> p.przemieszcz(1, -5, cel));
    }

    @Test
    void testUjemnegoCzasu() {

        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(6, 8);

        assertThrows(IllegalArgumentException.class,
                () -> p.przemieszcz(-1, 5, cel));
    }

    @Test
    void testBrakuCelu() {

        Pozycja p = new Pozycja(0, 0);

        assertThrows(IllegalArgumentException.class,
                () -> p.przemieszcz(1, 5, null));
    }

    @Test
    void testPozycjaJestJuzCelem() {

        Pozycja p = new Pozycja(6, 8);
        Pozycja cel = new Pozycja(6, 8);

        Pozycja wynik = p.przemieszcz(1, 5, cel);

        assertEquals(6.0, wynik.getX(), 0.0001);
        assertEquals(8.0, wynik.getY(), 0.0001);
    }
}

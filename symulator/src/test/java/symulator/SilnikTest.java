package symulator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SilnikTest {

    @Test
    void testKonstruktora() {
        Silnik s = new Silnik(6000);

        assertFalse(s.czyWlaczony());
        assertEquals(0, s.getObroty());
        assertEquals(6000, s.getMaxObroty());
    }

    @Test
    void testWlaczenia() {
        Silnik s = new Silnik(6000);

        s.wlacz();

        assertTrue(s.czyWlaczony());
    }

    @Test
    void testWylaczenia() {
        Silnik s = new Silnik(6000);

        s.wlacz();
        s.zwiekszObroty(2000);
        s.wylacz();

        assertFalse(s.czyWlaczony());
        assertEquals(0, s.getObroty());
    }

    @Test
    void testZwiekszeniaObrotow() {
        Silnik s = new Silnik(6000);

        s.wlacz();
        s.zwiekszObroty(2000);

        assertEquals(2000, s.getObroty());
    }

    @Test
    void testPrzekroczeniaObrotow() {
        Silnik s = new Silnik(6000);

        s.wlacz();

        assertThrows(IllegalArgumentException.class,
                () -> s.zwiekszObroty(7000));

        assertEquals(0, s.getObroty());
    }

    @Test
    void testObrotowPonizejZera() {
        Silnik s = new Silnik(6000);

        s.wlacz();
        s.zwiekszObroty(1000);

        assertThrows(IllegalArgumentException.class,
                () -> s.zmniejszObroty(2000));

        assertEquals(1000, s.getObroty());
    }

    @Test
    void testObrotowWylaczonegoSilnika() {
        Silnik s = new Silnik(6000);

        assertThrows(IllegalStateException.class,
                () -> s.zwiekszObroty(1000));
    }

    @Test
    void testPonownegoWlaczenia() {
        Silnik s = new Silnik(6000);

        s.wlacz();

        assertThrows(IllegalStateException.class,
                () -> s.wlacz());
    }

    @Test
    void testUjemnegoArgumentu() {
        Silnik s = new Silnik(6000);

        s.wlacz();

        assertThrows(IllegalArgumentException.class,
                () -> s.zwiekszObroty(-100));

        assertThrows(IllegalArgumentException.class,
                () -> s.zmniejszObroty(-100));
    }

}

package symulator;
public class Silnik {

    private boolean wlaczony;
    private int obroty;
    private int maxObroty;

    public Silnik(int maxObroty) {

        if (maxObroty <= 0) {
            throw new IllegalArgumentException(
                    "Nieprawidlowe maksymalne obroty");
        }

        this.maxObroty = maxObroty;
        this.obroty = 0;
        this.wlaczony = false;
    }

    public void wlacz() {

        if (wlaczony) {
            throw new IllegalStateException(
                    "Silnik jest juz wlaczony");
        }

        wlaczony = true;
    }

    public void wylacz() {

        if (!wlaczony) {
            throw new IllegalStateException(
                    "Silnik jest juz wylaczony");
        }

        wlaczony = false;
        obroty = 0;
    }

    public void zwiekszObroty(int ile) {

        if (!wlaczony) {
            throw new IllegalStateException(
                    "Silnik jest wylaczony");
        }

        if (ile < 0 || ile > maxObroty - obroty) {
            throw new IllegalArgumentException(
                    "Nieprawidlowa zmiana obrotow");
        }

        obroty = obroty + ile;
    }

    public void zmniejszObroty(int ile) {

        if (!wlaczony) {
            throw new IllegalStateException(
                    "Silnik jest wylaczony");
        }

        if (ile < 0 || ile > obroty) {
            throw new IllegalArgumentException(
                    "Nieprawidlowa zmiana obrotow");
        }

        obroty = obroty - ile;
    }

    public int getObroty() {
        return obroty;
    }

    public boolean czyWlaczony() {
        return wlaczony;
    }

    public int getMaxObroty() {
        return maxObroty;
    }
}
